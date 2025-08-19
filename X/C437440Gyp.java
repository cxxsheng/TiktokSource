package X;

import android.content.Context;
import android.media.AudioManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Gyp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C437440Gyp {
    public static AudioManager LIZ;
    public static int LIZIZ = -1;
    public static boolean LIZJ;
    public static C437430Gyo LIZLLL;

    public static boolean LIZ(Context context) {
        if (LIZ == null) {
            try {
                LIZ = (AudioManager) context.getSystemService("audio");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ut.aud20", "issernu", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (LIZ == null) {
            return true;
        }
        return false;
    }
}
