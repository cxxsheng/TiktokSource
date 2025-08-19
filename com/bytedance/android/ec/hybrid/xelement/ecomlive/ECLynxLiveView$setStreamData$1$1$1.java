package com.bytedance.android.ec.hybrid.xelement.ecomlive;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ECLynxLiveView$setStreamData$1$1$1 extends FunctionReferenceImpl implements Function2<String, Map<String, ? extends Object>, Unit> {
    public ECLynxLiveView$setStreamData$1$1$1(Object obj) {
        super(2, obj, ECLynxLiveView.class, "sendCustomEvents", "sendCustomEvents(Ljava/lang/String;Ljava/util/Map;)V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ECLynxLiveView) this.receiver).sendCustomEvents(p0, map);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
        invoke2(str, map);
        return Unit.INSTANCE;
    }
}
