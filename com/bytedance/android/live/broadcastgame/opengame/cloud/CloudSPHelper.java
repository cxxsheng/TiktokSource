package com.bytedance.android.live.broadcastgame.opengame.cloud;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class CloudSPHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS328S0000000_30.get$arr$(203));

    public static SharedPrefHelper LIZJ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SharedPrefHelper) value;
    }

    public static boolean LIZLLL(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        boolean zContains = LIZJ().LIZ.contains(appId);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appId:");
        sb.append(appId);
        sb.append(", exist:");
        sb.append(zContains);
        ALogger.d("CloudSPHelper_sidExist", StringBuilderCache.release(sb));
        return zContains;
    }

    public static String LIZ(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        String strOptString = new JSONObject(LIZJ().LJII(appId, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject()))).optString("sid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appId:");
        sb.append(appId);
        sb.append(", sid:");
        sb.append(strOptString);
        ALogger.d("CloudSPHelper_getSid", StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(strOptString);
        return strOptString;
    }

    public static long LIZIZ(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        long jOptLong = new JSONObject(LIZJ().LJII(appId, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject()))).optLong("expiredTime", -1L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appId:");
        sb.append(appId);
        sb.append(", expiredTime:");
        sb.append(jOptLong);
        ALogger.d("CloudSPHelper_getSidExpiredTime", StringBuilderCache.release(sb));
        return jOptLong;
    }
}
