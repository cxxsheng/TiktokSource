package X;

import android.app.Activity;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.0HhM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C452090HhM {
    public static boolean LIZ(Activity activity) {
        return activity.isLaunchedFromBubble();
    }

    public static boolean LIZIZ(Activity activity, String str) {
        try {
            return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(PackageManager.class.getMethod("shouldShowRequestPermissionRationale", String.class), activity.getApplication().getPackageManager(), new Object[]{str})).booleanValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            if (!HeliosOptimize.shouldSkip(102609, activity)) {
                Object[] objArr = {str};
                if (!HeliosOptimize.shouldSkip(102609, activity, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Z");
                    extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-1753232869));
                    extraInfo.setHashTokenValue(-1753232869);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(102609, "android/app/Activity", "shouldShowRequestPermissionRationale", activity, objArr, "boolean", extraInfo);
                    if (resultPreInvoke.isIntercept()) {
                        return ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
                    }
                }
            }
            return activity.shouldShowRequestPermissionRationale(str);
        }
    }
}
