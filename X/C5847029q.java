package X;

import android.view.View;
import com.GlobalProxyLancet;
import java.lang.reflect.Method;

/* renamed from: X.029q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5847029q {
    public static Object LIZ() throws NoSuchMethodException, SecurityException {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.RenderNode");
        Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("create", String.class, View.class);
        declaredMethod.setAccessible(true);
        Class<?> cls = Integer.TYPE;
        Method declaredMethod2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("start", cls, cls);
        declaredMethod2.setAccessible(true);
        Method declaredMethod3 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("end", GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.DisplayListCanvas"));
        declaredMethod3.setAccessible(true);
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"empty", null});
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod3, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod2, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[]{0, 0})});
        return objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
    }
}
