package com.bytedance.android.gamecp.common.model.live;

import X.C1IFT;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes49.dex */
public /* synthetic */ class Ranking__ProtoDecoder$Companion$META$1 extends FunctionReferenceImpl implements Function1 {
    public Ranking__ProtoDecoder$Companion$META$1(Object obj) {
        super(1, obj, C1IFT.class, "createInstanceWith", "createInstanceWith(Lcom/bytedance/tools/kcp/modelx/runtime/FlexDataNode;)Lcom/bytedance/android/gamecp/common/model/live/Ranking;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.receiver.getClass();
        return C1IFT.LIZ((FlexDataNode) obj);
    }
}
