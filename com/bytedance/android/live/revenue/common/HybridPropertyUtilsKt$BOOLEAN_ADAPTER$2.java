package com.bytedance.android.live.revenue.common;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public /* synthetic */ class HybridPropertyUtilsKt$BOOLEAN_ADAPTER$2 extends FunctionReferenceImpl implements Function2<String, Object, Unit> {
    public static final HybridPropertyUtilsKt$BOOLEAN_ADAPTER$2 INSTANCE = new HybridPropertyUtilsKt$BOOLEAN_ADAPTER$2();

    public HybridPropertyUtilsKt$BOOLEAN_ADAPTER$2() {
        super(2, HybridPropertyUtilsKt.class, "writeToString", "writeToString(Ljava/lang/String;Ljava/lang/Object;)V", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Object obj) {
        invoke2(str, obj);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, Object p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        HybridPropertyUtilsKt.LIZJ(p1, p0);
    }
}
