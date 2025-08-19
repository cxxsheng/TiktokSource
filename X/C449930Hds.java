package X;

import android.app.Activity;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* renamed from: X.0Hds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C449930Hds {
    public static boolean LIZ(Activity activity, String str) {
        if (!HeliosOptimize.shouldSkip(102609, activity)) {
            Object[] objArr = {str};
            if (!HeliosOptimize.shouldSkip(102609, activity, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Z");
                extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-1752309348));
                extraInfo.setHashTokenValue(-1752309348);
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
