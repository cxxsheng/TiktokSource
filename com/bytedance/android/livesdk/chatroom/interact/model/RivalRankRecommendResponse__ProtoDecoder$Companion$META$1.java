package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C265270ALa;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public /* synthetic */ class RivalRankRecommendResponse__ProtoDecoder$Companion$META$1 extends FunctionReferenceImpl implements Function1 {
    public RivalRankRecommendResponse__ProtoDecoder$Companion$META$1(Object obj) {
        super(1, obj, C265270ALa.class, "createInstanceWith", "createInstanceWith(Lcom/bytedance/tools/kcp/modelx/runtime/FlexDataNode;)Lcom/bytedance/android/livesdk/chatroom/interact/model/RivalRankRecommendResponse;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object dataNode) {
        this.receiver.getClass();
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        return new RivalRankRecommendResponse();
    }
}
