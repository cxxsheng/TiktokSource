package X;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f9X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1120400f9X {
    public final AudioManager LIZ;
    public AudioFocusRequest LIZIZ;

    public C1120400f9X(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("audio");
        if (systemService != null) {
            this.LIZ = (AudioManager) systemService;
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.media.AudioManager");
    }

    public final int LIZ(AudioManager.OnAudioFocusChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (Build.VERSION.SDK_INT >= 26) {
            AudioFocusRequest.Builder acceptsDelayedFocusGain = new AudioFocusRequest.Builder(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).setAcceptsDelayedFocusGain(true);
            CallbackContextCarrier.captureAndSet(listener);
            AudioFocusRequest audioFocusRequestBuild = acceptsDelayedFocusGain.setOnAudioFocusChangeListener(listener).build();
            this.LIZIZ = audioFocusRequestBuild;
            AudioManager audioManager = this.LIZ;
            Intrinsics.checkNotNull(audioFocusRequestBuild);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager, audioFocusRequestBuild);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(this.LIZ, listener, 3, 1);
    }
}
