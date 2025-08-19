package X;

import android.content.Context;
import android.media.AudioManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ntD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1456240ntD {
    public static AudioManager LIZ = null;
    public static int LIZIZ = -1;

    public static int LIZ(Context context) {
        if (LIZIZ(context)) {
            return -1;
        }
        if (LIZIZ < 0) {
            LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(LIZ, 3);
        }
        return LIZIZ;
    }

    public static boolean LIZIZ(Context context) {
        if (LIZ == null) {
            try {
                LIZ = (AudioManager) context.getSystemService("audio");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.r.dis.ut.aud20", "issernu", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (LIZ == null) {
            return true;
        }
        return false;
    }
}
