package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* renamed from: X.0HLw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443850HLw<T> {
    public final Method LIZ;

    public C443850HLw(Class[] clsArr) throws NoSuchMethodException, SecurityException {
        Method declaredMethod;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.UserHandle");
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                try {
                    declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("myUserId", clsArr);
                } catch (NoSuchMethodException e) {
                    CatcherTrace.reportThrowable(e, "c.b.storagehandlerapi.ut.RefUtils", "gmet", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                }
                this.LIZ = declaredMethod;
            } else {
                declaredMethod = null;
                this.LIZ = declaredMethod;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.storagehandlerapi.ut.RefUtils$MethodRef", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
        Method method = this.LIZ;
        if (method != null) {
            method.setAccessible(true);
        }
    }
}
