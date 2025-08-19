package X;

import android.media.AudioManager;
import com.bytedance.android.xr.business.audio.AvCallAudioManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0xHb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817320xHb implements AudioManager.OnAudioFocusChangeListener {
    public static final C1817320xHb a = new C1817320xHb();
    public AsyncContext _async_context;

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            if (i == -3 || i == -2 || i == -1 || i == 1 || i == 2 || i == 3) {
                AvCallAudioManager avCallAudioManager = AvCallAudioManager.LIZ;
            }
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }
}
