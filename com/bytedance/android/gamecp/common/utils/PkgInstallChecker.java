package com.bytedance.android.gamecp.common.utils;

import X.C1296280jjD;
import android.content.pm.PackageInfo;
import android.util.LruCache;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

/* loaded from: classes21.dex */
public final class PkgInstallChecker {
    public static final LruCache<String, C1296280jjD> LIZ = new LruCache<>(30);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(13));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(14));

    public static long LIZ(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101325, packageInfo)) {
            return packageInfo.firstInstallTime;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101325, packageInfo, objArr)) {
            return packageInfo.firstInstallTime;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "J");
        extraInfo.setHashTokenValue(270250902);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long j = packageInfo.firstInstallTime;
        heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, Long.valueOf(j), extraInfo, true);
        return j;
    }

    public static long LIZIZ(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101326, packageInfo)) {
            return packageInfo.lastUpdateTime;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101326, packageInfo, objArr)) {
            return packageInfo.lastUpdateTime;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "J");
        extraInfo.setHashTokenValue(270250902);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101326, "android/content/pm/PackageInfo", "lastUpdateTime", packageInfo, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101326, "android/content/pm/PackageInfo", "lastUpdateTime", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long j = packageInfo.lastUpdateTime;
        heliosApiHook.postInvoke(101326, "android/content/pm/PackageInfo", "lastUpdateTime", packageInfo, objArr, Long.valueOf(j), extraInfo, true);
        return j;
    }

    public static boolean LIZLLL() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0115 A[Catch: NameNotFoundException -> 0x0169, TryCatch #0 {NameNotFoundException -> 0x0169, blocks: (B:32:0x00ac, B:34:0x00b2, B:37:0x00ba, B:41:0x00c8, B:42:0x00ec, B:44:0x00f2, B:46:0x00f8, B:48:0x00fc, B:50:0x0102, B:52:0x010d, B:57:0x013c, B:55:0x0115), top: B:62:0x00ac }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013c A[Catch: NameNotFoundException -> 0x0169, TRY_LEAVE, TryCatch #0 {NameNotFoundException -> 0x0169, blocks: (B:32:0x00ac, B:34:0x00b2, B:37:0x00ba, B:41:0x00c8, B:42:0x00ec, B:44:0x00f2, B:46:0x00f8, B:48:0x00fc, B:50:0x0102, B:52:0x010d, B:57:0x013c, B:55:0x0115), top: B:62:0x00ac }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1296280jjD LIZJ(android.content.Context r15, java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.common.utils.PkgInstallChecker.LIZJ(android.content.Context, java.lang.String):X.0jjD");
    }
}
