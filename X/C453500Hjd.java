package X;

import android.app.Activity;
import android.app.SharedElementCallback;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* renamed from: X.0Hjd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C453500Hjd {
    public static void LIZ(Object obj) {
        ((SharedElementCallback.OnSharedElementsReadyListener) obj).onSharedElementsReady();
    }

    public static boolean LIZJ(Activity activity, String str) {
        if (!HeliosOptimize.shouldSkip(102609, activity)) {
            Object[] objArr = {str};
            if (!HeliosOptimize.shouldSkip(102609, activity, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Z");
                extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-1780014978));
                extraInfo.setHashTokenValue(-1780014978);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(102609, "android/app/Activity", "shouldShowRequestPermissionRationale", activity, objArr, "boolean", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    return ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
                }
            }
        }
        return activity.shouldShowRequestPermissionRationale(str);
    }

    public static void LIZIZ(Activity activity, String[] strArr, int i) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_PermissionLancet_requestPermissionsActivity(activity, strArr, i);
    }
}
