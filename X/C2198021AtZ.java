package X;

import android.media.AudioManager;
import android.os.Handler;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.plugin.AudioFocusControllerService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1AtZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2198021AtZ implements AudioManager.OnAudioFocusChangeListener {
    public AsyncContext _async_context;
    public final WeakReference<AudioFocusControllerService> a;

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(i);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public C2198021AtZ(WeakReference<AudioFocusControllerService> weakRef) {
        Intrinsics.checkNotNullParameter(weakRef, "weakRef");
        this.a = weakRef;
    }

    public final void LIZ(int i) throws JSONException {
        String str;
        AudioFocusControllerService audioFocusControllerService = this.a.get();
        if (audioFocusControllerService == null) {
            return;
        }
        boolean z = true;
        if (i != -2 && i != -1) {
            if (i == 1) {
                C2198431AuE.LIZ(AudioFocusControllerService.i, "AUDIOFOCUS_GAIN, and resume the play");
                InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) audioFocusControllerService.getService(InterfaceC2194661Ao9.class);
                if (interfaceC2194661Ao9 != null) {
                    if (interfaceC2194661Ao9.LIZ() != PlaybackState.PLAYBACK_STATE_PAUSED) {
                        z = false;
                    }
                    C18RH c18rh = audioFocusControllerService.h;
                    if (c18rh != null) {
                        str = c18rh.LIZ;
                    } else {
                        str = null;
                    }
                    boolean zAreEqual = Intrinsics.areEqual(str, "PAUSE_FROM_LOSS_FOCUS");
                    if (z && zAreEqual) {
                        interfaceC2194661Ao9.resume(null);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (System.currentTimeMillis() > audioFocusControllerService.g) {
            long j = audioFocusControllerService.f;
            if (j <= 0) {
                j = 0;
            }
            audioFocusControllerService.f = 0L;
            ((Handler) audioFocusControllerService.c.getValue()).sendEmptyMessageDelayed(1, j);
            return;
        }
        C2198431AuE.LIZ(AudioFocusControllerService.i, "Found a audio focus barrier, we will retrieve audio focus");
        audioFocusControllerService.LJJJLL();
    }
}
