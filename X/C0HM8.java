package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HM8, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HM8 {
    public static final C0HM7 LIZ;
    public static final Class LIZIZ;
    public static final Object LIZJ;

    static {
        try {
            if (C0HM7.LIZ == null) {
                C0HM7.LIZ = new C0HM7();
            }
            C0HM7 c0hm7 = C0HM7.LIZ;
            LIZ = c0hm7;
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("sun.misc.Unsafe");
            LIZIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
            c0hm7.getClass();
            LIZJ = C0HM7.LIZIZ(C0HM7.LIZ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "getUnsafe", new Class[0]), null, new Object[0]);
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.mon.uti.unsafe.UnsafeProxy", "<clinit>", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZ(Object obj, long j, Object obj2) {
        C0HM7 c0hm7 = LIZ;
        Class cls = LIZIZ;
        Class[] clsArr = {Object.class, Long.TYPE, Object.class};
        c0hm7.getClass();
        Object objLIZIZ = C0HM7.LIZIZ(C0HM7.LIZ(cls, "putObject", clsArr), LIZJ, obj, Long.valueOf(j), obj2);
        if (objLIZIZ != null) {
            ((Long) objLIZIZ).longValue();
        }
    }
}
