package com.bytedance.android.live.revenue.common;

import com.bytedance.android.live.core.utils.JsonUtil;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public /* synthetic */ class HybridPropertyUtilsKt$STRING_MAP_ADAPTER$2 extends FunctionReferenceImpl implements Function2<String, Map<String, ? extends String>, Unit> {
    public static final HybridPropertyUtilsKt$STRING_MAP_ADAPTER$2 INSTANCE = new HybridPropertyUtilsKt$STRING_MAP_ADAPTER$2();

    public HybridPropertyUtilsKt$STRING_MAP_ADAPTER$2() {
        super(2, HybridPropertyUtilsKt.class, "writeStringMapToString", "writeStringMapToString(Ljava/lang/String;Ljava/util/Map;)V", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends String> map) {
        invoke2(str, (Map<String, String>) map);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, Map<String, String> p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        HybridPropertyUtilsKt.LIZ.edit().putString(p0, JsonUtil.toJSONString(p1)).apply();
    }
}
