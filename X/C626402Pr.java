package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* renamed from: X.02Pr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C626402Pr<T> {
    public final Method LIZ;

    public final Object LIZ(InterfaceC1267110iyA interfaceC1267110iyA, Object[] objArr) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LIZ, interfaceC1267110iyA, objArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.dis4.migrateapi.ut.RefUtils$MethodRef", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public C626402Pr(String str, Class[] clsArr) throws NoSuchMethodException, SecurityException {
        Method declaredMethod;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.disk.core.DiskMigrateServerImpl");
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                try {
                    declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod(str, clsArr);
                } catch (NoSuchMethodException e) {
                    CatcherTrace.reportThrowable(e, "c.b.dis4.migrateapi.ut.RefUtils", "gmet", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                }
                this.LIZ = declaredMethod;
            } else {
                declaredMethod = null;
                this.LIZ = declaredMethod;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.dis4.migrateapi.ut.RefUtils$MethodRef", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
        Method method = this.LIZ;
        if (method != null) {
            method.setAccessible(true);
        }
    }
}
