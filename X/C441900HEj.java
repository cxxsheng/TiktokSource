package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HEj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441900HEj {
    public static int LIZIZ(Context context) {
        if (HeliosOptimize.shouldSkip(102608, context)) {
            return context.checkSelfPermission("android.permission.READ_PHONE_STATE");
        }
        Object[] objArr = {"android.permission.READ_PHONE_STATE"};
        if (HeliosOptimize.shouldSkip(102608, context, objArr)) {
            return context.checkSelfPermission("android.permission.READ_PHONE_STATE");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-108630615));
        extraInfo.setHashTokenValue(-108630615);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102608, "android/content/Context", "checkSelfPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkSelfPermission("android.permission.READ_PHONE_STATE");
    }

    public static boolean LIZ(Context context) {
        try {
            if (LIZIZ(context) == 0) {
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.uti.InstallPmsUtils", "chpe", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
