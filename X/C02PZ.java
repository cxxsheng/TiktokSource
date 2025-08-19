package X;

import android.os.Build;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;

/* renamed from: X.02PZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02PZ {
    public static final ArrayList<View> LIZ;
    public static final Object LIZIZ;

    static {
        Object objLIZJ;
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                Object objLIZ = C02PW.LIZ("android.view.WindowManagerGlobal", "getInstance", new Object[0]);
                LIZIZ = objLIZ;
                try {
                    objLIZJ = C02PW.LIZJ(objLIZ);
                } catch (IllegalAccessException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ba.api.jav2", "gfie", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    objLIZJ = null;
                    LIZ = (ArrayList) objLIZJ;
                } catch (NoSuchFieldException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.ba.api.jav2", "gfie", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    objLIZJ = null;
                    LIZ = (ArrayList) objLIZJ;
                }
                LIZ = (ArrayList) objLIZJ;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.CommonLeakFixer$WindowManagerLeakFix", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
