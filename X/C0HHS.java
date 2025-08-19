package X;

import android.content.Context;
import android.media.AudioManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.math.BigDecimal;

/* renamed from: X.0HHS, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HHS {
    public static AudioManager LIZ = null;
    public static int LIZIZ = -1;
    public static int LIZJ = -1;

    public static double LIZ() {
        int i;
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        double dDoubleValue = 0.0d;
        if (LIZIZ(eCAppInfoService.getApplicationContext())) {
            return 0.0d;
        }
        try {
            int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = -1;
            if (LIZIZ < 0) {
                if (LIZIZ(eCAppInfoService.getApplicationContext())) {
                    i = -1;
                } else {
                    if (LIZIZ < 0) {
                        LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(LIZ, 3);
                    }
                    i = LIZIZ;
                }
                LIZIZ = i;
            }
            if (!LIZIZ(eCAppInfoService.getApplicationContext())) {
                try {
                    iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(LIZ, 3);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.aud20", "gstr1vo", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            LIZJ = iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume;
            dDoubleValue = new BigDecimal((iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume * 1.0d) / LIZIZ).setScale(2, 4).doubleValue();
            return dDoubleValue;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.co.ut.aud20", "gvo", "java/lang/Exception", ProfileManager.VERSION);
            return dDoubleValue;
        }
    }

    public static boolean LIZIZ(Context context) {
        if (LIZ == null) {
            try {
                LIZ = (AudioManager) context.getApplicationContext().getSystemService("audio");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.aud20", "issernu", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (LIZ == null) {
            return true;
        }
        return false;
    }
}
