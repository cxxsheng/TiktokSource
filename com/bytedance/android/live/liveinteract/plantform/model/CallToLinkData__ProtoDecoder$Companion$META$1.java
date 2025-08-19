package com.bytedance.android.live.liveinteract.plantform.model;

import X.C0AIJ;
import X.C0AIM;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public /* synthetic */ class CallToLinkData__ProtoDecoder$Companion$META$1 extends FunctionReferenceImpl implements Function1 {
    public CallToLinkData__ProtoDecoder$Companion$META$1(Object obj) {
        super(1, obj, C0AIJ.class, "createInstanceWith", "createInstanceWith(Lcom/bytedance/tools/kcp/modelx/runtime/FlexDataNode;)Lcom/bytedance/android/live/liveinteract/plantform/model/CallToLinkData;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object dataNode) {
        this.receiver.getClass();
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        return new C0AIM();
    }
}
