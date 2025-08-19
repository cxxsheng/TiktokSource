package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timonbase.report.TMDataCollector;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedList;

/* renamed from: X.0iMO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243690iMO {
    public static boolean LIZ;
    public static volatile boolean LIZIZ;
    public static final LinkedList<C1243700iMP> LIZJ = new LinkedList<>();
    public static volatile Method LIZLLL = null;

    public static synchronized void LIZ(C1243700iMP c1243700iMP) {
        LIZJ.addLast(c1243700iMP);
    }

    public static void LIZIZ(C1243700iMP c1243700iMP) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZLLL, TMDataCollector.INSTANCE, new Object[]{c1243700iMP.LIZ, c1243700iMP.LIZIZ, c1243700iMP.LIZJ, Boolean.valueOf(c1243700iMP.LIZLLL), c1243700iMP.LJ, c1243700iMP.LJFF});
        } catch (IllegalAccessException | InvocationTargetException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tim.sam", "caldosam5cal", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }
}
