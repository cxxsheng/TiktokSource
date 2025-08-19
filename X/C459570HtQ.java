package X;

import android.app.Activity;
import android.content.pm.ActivityInfo;
import android.content.res.TypedArray;
import com.GlobalProxyLancet;
import java.lang.reflect.Method;

/* renamed from: X.0HtQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459570HtQ {
    public static boolean LIZ(Activity activity) {
        boolean zBooleanValue;
        try {
            TypedArray typedArrayObtainStyledAttributes = activity.obtainStyledAttributes((int[]) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.internal.R$styleable").getField("Window").get(null));
            Method method = ActivityInfo.class.getMethod("isTranslucentOrFloating", TypedArray.class);
            method.setAccessible(true);
            zBooleanValue = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{typedArrayObtainStyledAttributes})).booleanValue();
            try {
                method.setAccessible(false);
                return zBooleanValue;
            } catch (Throwable th) {
                th = th;
                C0IFT.LIZLLL("ActivityFixUtils", "isTranslucentOrFloating exception", th);
                return zBooleanValue;
            }
        } catch (Throwable th2) {
            th = th2;
            zBooleanValue = false;
        }
    }
}
