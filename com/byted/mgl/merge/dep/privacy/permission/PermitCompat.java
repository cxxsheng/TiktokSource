package com.byted.mgl.merge.dep.privacy.permission;

import android.app.Activity;
import android.content.Context;
import android.os.Process;
import androidx.core.app.ActivityCompat;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class PermitCompat {
    public static final PermitCompat INSTANCE = new PermitCompat();

    public static int com_byted_mgl_merge_dep_privacy_permission_PermitCompat_1937020564_android_content_Context_checkPermission(Context context, String str, int i, int i2) {
        if (HeliosOptimize.shouldSkip(102607, context)) {
            return context.checkPermission(str, i, i2);
        }
        Object[] objArr = {str, Integer.valueOf(i), Integer.valueOf(i2)};
        if (HeliosOptimize.shouldSkip(102607, context, objArr)) {
            return context.checkPermission(str, i, i2);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;II)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(1937020564));
        extraInfo.setHashTokenValue(1937020564);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102607, "android/content/Context", "checkPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkPermission(str, i, i2);
    }

    public final boolean shouldShowRequestPermissionRationale(Activity activity, String permission) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permission, "permission");
        return ActivityCompat.shouldShowRequestPermissionRationale(activity, permission);
    }

    public final boolean checkPermissionForMiUI(Context context, String permission) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permission, "permission");
        if (context.getPackageManager().checkPermission(permission, context.getPackageName()) == 0) {
            return true;
        }
        return false;
    }

    public final int checkSelfPermission(Context context, String permission) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permission, "permission");
        try {
            return com_byted_mgl_merge_dep_privacy_permission_PermitCompat_1937020564_android_content_Context_checkPermission(context, permission, Process.myPid(), Process.myUid());
        } catch (Throwable th) {
            AppBrandLogger.e("PermitCompat", th);
            return -1;
        }
    }
}
