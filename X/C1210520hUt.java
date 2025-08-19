package X;

import android.content.Context;
import android.media.AudioManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0hUt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1210520hUt {
    public AudioManager LIZ;
    public final C1210530hUu LIZIZ = new AudioManager.OnAudioFocusChangeListener() { // from class: X.0hUu
        public AsyncContext _async_context;

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public final void onAudioFocusChange(int i) {
            CallbackContextCarrier.restore(CallbackContextCarrier.replay(this._async_context));
        }
    };

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0hUu] */
    public C1210520hUt(Context context) {
        this.LIZ = (AudioManager) context.getApplicationContext().getSystemService("audio");
    }

    public final void LIZ(Context context) {
        C1210530hUu c1210530hUu;
        try {
            if (this.LIZ == null) {
                this.LIZ = (AudioManager) context.getApplicationContext().getSystemService("audio");
            }
            AudioManager audioManager = this.LIZ;
            if (audioManager != null && (c1210530hUu = this.LIZIZ) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(audioManager, c1210530hUu);
            }
            this.LIZ = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.aud49", "abaaufoc", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LIZIZ(Context context) {
        C1210530hUu c1210530hUu;
        try {
            if (this.LIZ == null) {
                this.LIZ = (AudioManager) context.getApplicationContext().getSystemService("audio");
            }
            AudioManager audioManager = this.LIZ;
            if (audioManager != null && (c1210530hUu = this.LIZIZ) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager, c1210530hUu, 3, 2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.aud49", "reaufoc", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
