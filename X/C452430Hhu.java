package X;

import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* renamed from: X.0Hhu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C452430Hhu {
    public static void LIZIZ(ViewTreeObserver viewTreeObserver) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        if (viewTreeObserver == null) {
            return;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewTreeObserver");
            Field declaredField = viewTreeObserver.getClass().getDeclaredField("mOnComputeInternalInsetsListeners");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(viewTreeObserver);
            Method declaredMethod = obj.getClass().getDeclaredMethod("getArray", new Class[0]);
            declaredMethod.setAccessible(true);
            ArrayList arrayList = (ArrayList) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, obj, new Object[0]);
            Class<?>[] clsArr = {GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewTreeObserver$OnComputeInternalInsetsListener")};
            if (arrayList != null && arrayList.size() > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("removeOnComputeInternalInsetsListener", clsArr), viewTreeObserver, new Object[]{arrayList.get(0)});
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.pus.per.boo2.lis2.OnComputeReflectionUtils", "removeOnComputeInternalInsetsListener", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error when removeOnComputeInternalInsetsListener:");
            sb.append(e.getLocalizedMessage());
            C0HZA.LJ("OnComputeReflectionUtils", StringBuilderCache.release(sb));
        }
    }

    public static void LIZ(ViewTreeObserver viewTreeObserver, Object obj) {
        if (viewTreeObserver == null) {
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewTreeObserver").getDeclaredMethod("addOnComputeInternalInsetsListener", GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewTreeObserver$OnComputeInternalInsetsListener")), viewTreeObserver, new Object[]{obj});
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.lis2.OnComputeReflectionUtils", "addOnComputeInternalInsetsListener", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error when addOnComputeInternalInsetsListener:");
            sb.append(th.getLocalizedMessage());
            C0HZA.LJ("OnComputeReflectionUtils", StringBuilderCache.release(sb));
        }
    }
}
