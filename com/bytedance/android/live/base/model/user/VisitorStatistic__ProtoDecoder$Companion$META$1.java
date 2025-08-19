package com.bytedance.android.live.base.model.user;

import X.C955950asI;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public /* synthetic */ class VisitorStatistic__ProtoDecoder$Companion$META$1 extends FunctionReferenceImpl implements Function1 {
    public VisitorStatistic__ProtoDecoder$Companion$META$1(Object obj) {
        super(1, obj, C955950asI.class, "createInstanceWith", "createInstanceWith(Lcom/bytedance/tools/kcp/modelx/runtime/FlexDataNode;)Lcom/bytedance/android/live/base/model/user/VisitorStatistic;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object dataNode) {
        this.receiver.getClass();
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        return new VisitorStatistic();
    }
}
