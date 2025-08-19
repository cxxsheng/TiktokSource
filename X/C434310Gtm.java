package X;

import android.content.Context;
import android.media.AudioManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttm.player.MediaPlayer;

/* renamed from: X.0Gtm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C434310Gtm {
    public final Context LIZ;
    public float LIZJ;
    public boolean LJ;
    public float LIZLLL = 1.0f;
    public MediaPlayer LIZIZ = null;

    public final float LIZ() {
        int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume;
        int i;
        Context context = this.LIZ;
        if (context == null) {
            return 0.0f;
        }
        if (this.LJ) {
            if (C434960Gup.LIZ(context)) {
                i = -1;
            } else {
                if (C434960Gup.LIZIZ < 0) {
                    C434960Gup.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(C434960Gup.LIZ, 3);
                }
                i = C434960Gup.LIZIZ;
            }
            return i;
        }
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        int i2 = 0;
        if (audioManager != null) {
            try {
                iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(audioManager, 3);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.pl.PlayerSetting", "gmaxvo", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume >= 0) {
                i2 = iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume;
            }
        } else {
            iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume = 0;
            i2 = iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume;
        }
        return i2;
    }

    public final float LIZIZ() {
        int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume;
        AudioManager audioManager;
        int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume2;
        double d;
        Context context = this.LIZ;
        if (context == null) {
            return 0.0f;
        }
        if (this.LJ) {
            if (!C434960Gup.LIZ(context)) {
                try {
                    if (C434960Gup.LIZJ < 0 || !C434960Gup.LIZLLL) {
                        if (!C434960Gup.LIZ(context)) {
                            try {
                                iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume2 = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(C434960Gup.LIZ, 3);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.ut.aud20", "gstr1vo", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            C434960Gup.LIZJ = iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume2;
                        } else {
                            iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume2 = -1;
                            C434960Gup.LIZJ = iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume2;
                        }
                    }
                    d = C434960Gup.LIZJ;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.vid8.liv16.ut.aud20", "getVolumeInner", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                d = 0.0d;
            }
            return (float) d;
        }
        int i = 0;
        try {
            audioManager = (AudioManager) context.getSystemService("audio");
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.vid8.liv16.pl.PlayerSetting", "gvo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
        if (audioManager != null) {
            iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3);
            if (iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume < 0) {
            }
            return i;
        }
        iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = 0;
        i = iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume;
        return i;
    }

    public C434310Gtm(Context context) {
        this.LIZ = context;
        if (this.LJ) {
            C434960Gup.LIZIZ(context);
        }
    }

    public final void LIZJ(boolean z) {
        MediaPlayer mediaPlayer = this.LIZIZ;
        if (mediaPlayer == null) {
            return;
        }
        if (mediaPlayer.isOSPlayer()) {
            float fLIZ = LIZ();
            if (fLIZ > 0.0f) {
                this.LIZJ = LIZIZ() / fLIZ;
            }
            if (z) {
                this.LIZIZ.setVolume(0.0f, 0.0f);
                return;
            }
            MediaPlayer mediaPlayer2 = this.LIZIZ;
            float f = this.LIZJ;
            mediaPlayer2.setVolume(f, f);
            return;
        }
        this.LIZIZ.setIsMute(z);
    }
}
