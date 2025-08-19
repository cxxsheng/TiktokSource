package com.bytedance.ad.common.uaid.identity;

import X.C0HMG;
import X.C0HMQ;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class UAIDDelegate {
    public static final C0HMQ LIZ = new C0HMQ();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(2));

    public static int LIZIZ(Context context, String str) {
        if (HeliosOptimize.shouldSkip(102608, context)) {
            return context.checkSelfPermission(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(102608, context, objArr)) {
            return context.checkSelfPermission(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-1535468255));
        extraInfo.setHashTokenValue(-1535468255);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102608, "android/content/Context", "checkSelfPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkSelfPermission(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [boolean] */
    public static String LIZ(Context context) throws NoSuchMethodException, SecurityException {
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        Network networkCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork;
        NetworkCapabilities networkCapabilities;
        boolean z;
        if (LIZIZ(context, "android.permission.ACCESS_NETWORK_STATE") == -1) {
            return "31128";
        }
        C0HMG netWorkUtils = C0HMG.LIZ(context);
        Intrinsics.checkNotNullExpressionValue(netWorkUtils, "netWorkUtils");
        netWorkUtils.getClass();
        ?? BooleanValue = 0;
        BooleanValue = 0;
        BooleanValue = 0;
        BooleanValue = 0;
        BooleanValue = 0;
        BooleanValue = 0;
        BooleanValue = 0;
        try {
            ConnectivityManager connectivityManager = netWorkUtils.LIZ;
            if (connectivityManager != null) {
                networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager);
            } else {
                networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = null;
            }
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable() && (networkCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork(netWorkUtils.LIZ)) != null && (networkCapabilities = netWorkUtils.LIZ.getNetworkCapabilities(networkCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork)) != null) {
                boolean zHasTransport = networkCapabilities.hasTransport(4);
                boolean zHasTransport2 = networkCapabilities.hasTransport(0);
                boolean zHasTransport3 = networkCapabilities.hasTransport(1);
                if (zHasTransport) {
                    BooleanValue = 4;
                } else {
                    ConnectivityManager connectivityManager2 = netWorkUtils.LIZ;
                    try {
                        Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", new Class[0]);
                        declaredMethod.setAccessible(true);
                        BooleanValue = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, connectivityManager2, new Object[0])).booleanValue();
                        z = BooleanValue;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ad.com.uaid.identity.ut.net4", "isDataMobileEnabled", "java/lang/Exception", ProfileManager.VERSION);
                        z = BooleanValue;
                    }
                    BooleanValue = (z && zHasTransport3) ? 3 : zHasTransport3 ? 1 : zHasTransport2 ? 2 : 5;
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ad.com.uaid.identity.ut.net4", "gnetty", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (BooleanValue == 3 && LIZIZ(context, "android.permission.CHANGE_NETWORK_STATE") == -1) {
            return "31128";
        }
        if (BooleanValue != 3 && BooleanValue != 2) {
            ?? r1 = StringBuilderCache.get();
            r1.append("21128");
            r1.append(BooleanValue);
            return StringBuilderCache.release(r1);
        }
        return "41128";
    }
}
