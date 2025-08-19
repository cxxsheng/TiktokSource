package com.bytedance.android.gamecp.common.model.banner;

import X.C1IFI;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes49.dex */
public /* synthetic */ class FeedBanner__ProtoDecoder$Companion$META$1 extends FunctionReferenceImpl implements Function1 {
    public FeedBanner__ProtoDecoder$Companion$META$1(Object obj) {
        super(1, obj, C1IFI.class, "createInstanceWith", "createInstanceWith(Lcom/bytedance/tools/kcp/modelx/runtime/FlexDataNode;)Lcom/bytedance/android/gamecp/common/model/banner/FeedBanner;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.receiver.getClass();
        return C1IFI.LIZ((FlexDataNode) obj);
    }
}
