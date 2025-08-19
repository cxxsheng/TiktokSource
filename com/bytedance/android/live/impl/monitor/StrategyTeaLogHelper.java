package com.bytedance.android.live.impl.monitor;

import com.bytedance.android.live.commonui.LIVE_STRATEGY_INFO_SAMPLE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes45.dex */
public final class StrategyTeaLogHelper {
    public static final ConcurrentHashMap<String, Map<String, String>> LIZ = new ConcurrentHashMap<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(25));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(26));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(23));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(24));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(27));

    public static void LIZIZ(String faName, String strategyId) {
        Intrinsics.checkNotNullParameter(faName, "faName");
        Intrinsics.checkNotNullParameter(strategyId, "strategyId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(faName);
        sb.append('|');
        sb.append(strategyId);
        LIZ.remove(StringBuilderCache.release(sb));
    }

    public static boolean LIZ(String str, Map map) {
        String str2;
        Boolean boolValueOf;
        String str3;
        Boolean boolValueOf2;
        Object[] objArr = (Object[]) LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(objArr, "<get-filterFactorList>(...)");
        if (ArraysKt___ArraysKt.contains((String[]) objArr, str)) {
            return false;
        }
        Object[] objArr2 = (Object[]) LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(objArr2, "<get-detailIdFilterList>(...)");
        Object obj = map.get("detail_combine_id");
        if (obj == null) {
            obj = "";
        }
        if (ArraysKt___ArraysKt.contains(objArr2, obj)) {
            return false;
        }
        Map map2 = (Map) ((Map) LIZIZ.getValue()).get(str);
        if (map2 != null && (str3 = (String) map.get("fa_value")) != null) {
            String str4 = (String) map2.get("filter_fa_value");
            if (str4 != null) {
                boolValueOf2 = Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) str4, (CharSequence) str3, false, 2, (Object) null));
            } else {
                boolValueOf2 = null;
            }
            if (Intrinsics.areEqual(boolValueOf2, Boolean.TRUE) && map2.get("filter_type") != null && (Intrinsics.areEqual(map2.get("filter_type"), "0") || Intrinsics.areEqual(map2.get("filter_type"), map.get("combine_info_type")))) {
                return false;
            }
        }
        Map map3 = (Map) ((Map) LIZJ.getValue()).get(str);
        if (map3 != null && (str2 = (String) map.get("fa_value")) != null) {
            String str5 = (String) map3.get("filter_fa_value");
            if (str5 != null) {
                boolValueOf = Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) str5, (CharSequence) str2, false, 2, (Object) null));
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && map3.get("filter_type") != null && (Intrinsics.areEqual(map3.get("filter_type"), "0") || Intrinsics.areEqual(map3.get("filter_type"), map.get("combine_info_type")))) {
                return false;
            }
        }
        if (StringsKt__StringsJVMKt.equals$default((String) map.get("combine_info_type"), ProfileManager.VERSION, false, 2, null) && Math.random() * 100 > LIVE_STRATEGY_INFO_SAMPLE.INSTANCE.getValue().intValue()) {
            return false;
        }
        return true;
    }

    public static void LIZJ(String faName, String strategyId, Map extra) {
        Intrinsics.checkNotNullParameter(faName, "faName");
        Intrinsics.checkNotNullParameter(strategyId, "strategyId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(faName);
        sb.append('|');
        sb.append(strategyId);
        LIZ.put(StringBuilderCache.release(sb), extra);
    }
}
