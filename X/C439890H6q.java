package X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;

/* renamed from: X.0H6q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439890H6q {
    public static WeakReference<Bundle> LIZ;

    public static ApplicationInfo LIZ(PackageManager packageManager, String str) {
        if (HeliosOptimize.shouldSkip(101313, packageManager)) {
            return packageManager.getApplicationInfo(str, 128);
        }
        Object[] objArr = {str, 128};
        if (HeliosOptimize.shouldSkip(101313, packageManager, objArr)) {
            return packageManager.getApplicationInfo(str, 128);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;");
        extraInfo.setHashTokenValue(1273573833);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101313, "android/content/pm/PackageManager", "getApplicationInfo", packageManager, objArr, "android.content.pm.ApplicationInfo", extraInfo);
        return resultPreInvoke.isIntercept() ? (ApplicationInfo) resultPreInvoke.getReturnValue() : packageManager.getApplicationInfo(str, 128);
    }

    public static Object LIZIZ(Context context, String str) {
        Bundle bundle;
        if (context == null) {
            return null;
        }
        try {
            WeakReference<Bundle> weakReference = LIZ;
            if (weakReference != null) {
                bundle = weakReference.get();
            } else {
                bundle = null;
            }
            if (bundle == null) {
                bundle = LIZ(context.getPackageManager(), context.getPackageName()).metaData;
                LIZ = new WeakReference<>(bundle);
            }
            return bundle.get(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.app8.man19", "reak", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
