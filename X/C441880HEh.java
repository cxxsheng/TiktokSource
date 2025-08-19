package X;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.0HEh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441880HEh {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZJ(int i, Context context, int i2, String str) {
        if (HeliosOptimize.shouldSkip(102607, context)) {
            return context.checkPermission(str, i, i2);
        }
        Object[] objArr = {str, Integer.valueOf(i), Integer.valueOf(i2)};
        if (HeliosOptimize.shouldSkip(102607, context, objArr)) {
            return context.checkPermission(str, i, i2);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;II)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(1861742665));
        extraInfo.setHashTokenValue(1861742665);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102607, "android/content/Context", "checkPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkPermission(str, i, i2);
    }

    public static int LIZIZ(Context context, String permission) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permission, "permission");
        try {
            return LIZJ(Process.myPid(), context, Process.myUid(), permission);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.bdp1.se.per.per35", "chsel2pe", "java/lang/Throwable", ProfileManager.VERSION);
            return -1;
        }
    }

    public static boolean LIZ(Context context, String permission) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        String strReplaceFirst;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permission, "permission");
        try {
            if (Intrinsics.areEqual("android.permission.ACCESS_COARSE_LOCATION", permission)) {
                strReplaceFirst = "COARSE_LOCATION";
            } else if (Intrinsics.areEqual("android.permission.ACCESS_FINE_LOCATION", permission)) {
                strReplaceFirst = "FINE_LOCATION";
            } else {
                strReplaceFirst = new Regex("android.permission.").replaceFirst(permission, "");
            }
            Object systemService = context.getSystemService("appops");
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "context.packageManager");
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, context.getPackageName(), 1);
            Intrinsics.checkNotNullExpressionValue(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo, "pm.getPackageInfo(contex…geManager.GET_ACTIVITIES)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OP_");
            sb.append(strReplaceFirst);
            Field field = AppOpsManager.class.getField(StringBuilderCache.release(sb));
            Class cls = Integer.TYPE;
            Method declaredMethod = AppOpsManager.class.getDeclaredMethod("checkOp", cls, cls, String.class);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, systemService, new Object[]{Integer.valueOf(field.getInt(systemService)), Integer.valueOf(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo.uid), C439960H6x.LIZ(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo)});
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).intValue();
            if (iIntValue != 2 && iIntValue != 1 && iIntValue != 4) {
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp1.se.per.per53", "chpeomiuikikat", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }
}
