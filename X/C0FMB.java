package X;

import android.os.Build;
import android.view.View;
import androidx.compose.ui.platform.ViewLayer;
import com.GlobalProxyLancet;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.0FMB, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FMB {
    public static void LIZ(View view) {
        try {
            if (!ViewLayer.f5086t) {
                ViewLayer.f5086t = true;
                if (Build.VERSION.SDK_INT >= 28) {
                    ViewLayer.r = (Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()), View.class, new Object[]{"updateDisplayListIfDirty", new Class[0]});
                    ViewLayer.s = (Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredField", String.class), View.class, new Object[]{"mRecreateDisplayList"});
                } else {
                    ViewLayer.r = View.class.getDeclaredMethod("updateDisplayListIfDirty", new Class[0]);
                    ViewLayer.s = View.class.getDeclaredField("mRecreateDisplayList");
                }
                Method method = ViewLayer.r;
                if (method != null) {
                    method.setAccessible(true);
                }
                Field field = ViewLayer.s;
                if (field != null) {
                    field.setAccessible(true);
                }
            }
            Field field2 = ViewLayer.s;
            if (field2 != null) {
                field2.setBoolean(view, true);
            }
            Method method2 = ViewLayer.r;
            if (method2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, view, new Object[0]);
            }
        } catch (Throwable unused) {
            ViewLayer.u = true;
        }
    }
}
