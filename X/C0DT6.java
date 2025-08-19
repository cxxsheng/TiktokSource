package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DT6, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DT6 {
    public static boolean LIZ() throws NoSuchMethodException, SecurityException {
        boolean zBooleanValue = false;
        try {
            Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.livesdk.uicomponent.DouyinThemeManager").getDeclaredMethod("isDouyinLight", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.Boolean");
            zBooleanValue = ((Boolean) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).booleanValue();
            return zBooleanValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.uic.the14", "isdou2lig", "java/lang/Exception", ProfileManager.VERSION);
            return zBooleanValue;
        }
    }
}
