package X;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import pub.devrel.easypermissions.AfterPermissionGranted;

/* renamed from: X.02h6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C697302h6 {
    public static boolean LIZ(Context context, String... strArr) {
        if (context != null) {
            for (String str : strArr) {
                if (ContextCompat.checkSelfPermission(context, str) != 0) {
                    return false;
                }
            }
            return true;
        }
        throw new IllegalArgumentException("Can't check permissions for null context");
    }

    public static void LIZIZ(int i, String[] strArr, int[] iArr, Object... objArr) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            String str = strArr[i2];
            if (iArr[i2] == 0) {
                arrayList.add(str);
            } else {
                arrayList2.add(str);
            }
        }
        for (Object obj : objArr) {
            if (!arrayList.isEmpty() && (obj instanceof InterfaceC697402h7)) {
                ((InterfaceC697402h7) obj).I2();
            }
            if (!arrayList2.isEmpty() && (obj instanceof InterfaceC697402h7)) {
                ((InterfaceC697402h7) obj).J3();
            }
            if (!arrayList.isEmpty() && arrayList2.isEmpty()) {
                Class<?> superclass = obj.getClass();
                if (obj.getClass().getSimpleName().endsWith("_")) {
                    try {
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("org.androidannotations.api.view.HasViews").isInstance(obj)) {
                            superclass = superclass.getSuperclass();
                        }
                    } catch (ClassNotFoundException unused) {
                    }
                }
                while (superclass != null) {
                    for (Method method : superclass.getDeclaredMethods()) {
                        AfterPermissionGranted afterPermissionGranted = (AfterPermissionGranted) method.getAnnotation(AfterPermissionGranted.class);
                        if (afterPermissionGranted != null && afterPermissionGranted.value() == i) {
                            if (method.getParameterTypes().length <= 0) {
                                try {
                                    if (!method.isAccessible()) {
                                        method.setAccessible(true);
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
                                } catch (IllegalAccessException | InvocationTargetException unused2) {
                                }
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Cannot execute method ");
                                sb.append(method.getName());
                                sb.append(" because it is non-void method and/or has input parameters.");
                                throw new RuntimeException(StringBuilderCache.release(sb));
                            }
                        }
                    }
                    superclass = superclass.getSuperclass();
                }
            }
        }
    }
}
