package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;

/* renamed from: X.0HEk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441910HEk {
    public static boolean LIZ = true;
    public static long LIZIZ;

    public static int LIZ(Context context) {
        if (HeliosOptimize.shouldSkip(102608, context)) {
            return context.checkSelfPermission("android.permission.READ_PHONE_STATE");
        }
        Object[] objArr = {"android.permission.READ_PHONE_STATE"};
        if (HeliosOptimize.shouldSkip(102608, context, objArr)) {
            return context.checkSelfPermission("android.permission.READ_PHONE_STATE");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-539933962));
        extraInfo.setHashTokenValue(-539933962);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102608, "android/content/Context", "checkSelfPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkSelfPermission("android.permission.READ_PHONE_STATE");
    }

    public static boolean LIZIZ(Context context) {
        if (context == null) {
            return false;
        }
        try {
            if (LIZ(context) != 0) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.ut.CommonUtils", "hape", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static String LIZJ(Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (sb.length() > 0) {
                    sb.append("&");
                }
                sb.append(entry.getKey());
                sb.append("=");
                sb.append(entry.getValue());
            }
            return sb.toString();
        }
        return "";
    }
}
