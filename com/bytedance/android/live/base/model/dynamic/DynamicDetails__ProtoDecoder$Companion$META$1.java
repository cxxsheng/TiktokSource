package com.bytedance.android.live.base.model.dynamic;

import X.C0ALX;
import X.C0AN1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public /* synthetic */ class DynamicDetails__ProtoDecoder$Companion$META$1 extends FunctionReferenceImpl implements Function1 {
    public DynamicDetails__ProtoDecoder$Companion$META$1(Object obj) {
        super(1, obj, C0ALX.class, "createInstanceWith", "createInstanceWith(Lcom/bytedance/tools/kcp/modelx/runtime/FlexDataNode;)Lcom/bytedance/android/live/base/model/dynamic/DynamicDetails;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object dataNode) {
        this.receiver.getClass();
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        return new C0AN1();
    }
}
