package com.bytedance.android.live.base.model.rank;

import X.C0ANS;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes51.dex */
public /* synthetic */ class FeedRankItem__ProtoDecoder$Companion$META$1 extends FunctionReferenceImpl implements Function1 {
    public FeedRankItem__ProtoDecoder$Companion$META$1(Object obj) {
        super(1, obj, C0ANS.class, "createInstanceWith", "createInstanceWith(Lcom/bytedance/tools/kcp/modelx/runtime/FlexDataNode;)Lcom/bytedance/android/live/base/model/rank/FeedRankItem;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.receiver.getClass();
        return C0ANS.LIZ((FlexDataNode) obj);
    }
}
