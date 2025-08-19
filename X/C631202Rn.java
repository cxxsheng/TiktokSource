package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;

/* renamed from: X.02Rn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C631202Rn {
    public static final Class LIZ;
    public static final Object LIZIZ;

    static {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("sun.misc.Unsafe");
            LIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
            LIZIZ = C625802Pl.LJFF(C625802Pl.LIZLLL(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "getUnsafe", new Class[0]), null, new Object[0]);
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.qmi.ref24.UnsafeProxy", "<clinit>", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static long LIZ(Field field) {
        Object objLJFF = C625802Pl.LJFF(C625802Pl.LIZLLL(LIZ, "objectFieldOffset", Field.class), LIZIZ, field);
        if (objLJFF == null) {
            return 0L;
        }
        return ((Long) objLJFF).longValue();
    }

    public static void LIZIZ(Object obj, long j, Object obj2) {
        Object objLJFF = C625802Pl.LJFF(C625802Pl.LIZLLL(LIZ, "putObject", Object.class, Long.TYPE, Object.class), LIZIZ, obj, Long.valueOf(j), obj2);
        if (objLJFF != null) {
            ((Long) objLJFF).longValue();
        }
    }
}
