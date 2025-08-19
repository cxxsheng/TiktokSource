package X;

import android.media.AudioManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1GvP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2352041GvP {
    public static void LIZ(AudioManager audioManager, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(audioManager, onAudioFocusChangeListener);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.pl.ut.epa1", "ret1foc", "java/lang/Exception", ProfileManager.VERSION);
            C844080Wx9.LIZ("VideoAudioFocusController", "returnFocus error");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
