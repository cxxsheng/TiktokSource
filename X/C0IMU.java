package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttm.utils.ConfigImpl;
import java.lang.reflect.Method;

/* renamed from: X.0IMU, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0IMU {
    public static Method LIZIZ;
    public static C0IMO LIZJ;
    public static volatile boolean LIZLLL;
    public AbstractC469300ILt LIZ;

    public final void finalize() throws Throwable {
        super.finalize();
        LIZ();
    }

    public final void LIZ() {
        AbstractC469300ILt abstractC469300ILt = this.LIZ;
        this.LIZ = null;
        if (abstractC469300ILt != null) {
            abstractC469300ILt.LIZJ();
        }
    }

    public C0IMU(long j) throws SecurityException {
        if (LIZJ != null) {
            this.LIZ = new ConfigImpl(j, 0);
            return;
        }
        if (!LIZLLL) {
            synchronized (C0IMU.class) {
                if (!LIZLLL) {
                    LIZLLL = true;
                    try {
                        LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.ttm.utils.ConfigImpl").getDeclaredMethod("create", Long.TYPE, Integer.TYPE);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.ttm2.ut.InitConfig", "<i", "java/lang/Exception", ProfileManager.VERSION);
                        LIZIZ = null;
                    }
                }
            }
        }
        Method method = LIZIZ;
        if (method == null) {
            return;
        }
        try {
            method.setAccessible(true);
            this.LIZ = (AbstractC469300ILt) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZIZ, null, new Object[]{Long.valueOf(j), 0});
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.ttm2.ut.InitConfig", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZIZ(int i, int i2) {
        AbstractC469300ILt abstractC469300ILt = this.LIZ;
        if (abstractC469300ILt != null) {
            abstractC469300ILt.LIZLLL(i, i2);
        }
    }
}
