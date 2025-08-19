package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DT5, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DT5 {
    public static String LIZ() throws NoSuchMethodException, SecurityException {
        try {
            Method method = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.livesdk.uicomponent.DouyinThemeManager").getDeclaredMethod("isDouyinLight", new Class[0]);
            Intrinsics.checkExpressionValueIsNotNull(method, "method");
            method.setAccessible(true);
            if (((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[0])).booleanValue()) {
                return "light";
            }
            return "dark";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.uic.ut.dou41", "islig", "java/lang/Exception", ProfileManager.VERSION);
            return "dark";
        }
    }
}
