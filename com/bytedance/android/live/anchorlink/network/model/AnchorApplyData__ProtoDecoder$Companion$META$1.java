package com.bytedance.android.live.anchorlink.network.model;

import X.C0ALW;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public /* synthetic */ class AnchorApplyData__ProtoDecoder$Companion$META$1 extends FunctionReferenceImpl implements Function1 {
    public AnchorApplyData__ProtoDecoder$Companion$META$1(Object obj) {
        super(1, obj, C0ALW.class, "createInstanceWith", "createInstanceWith(Lcom/bytedance/tools/kcp/modelx/runtime/FlexDataNode;)Lcom/bytedance/android/live/anchorlink/network/model/AnchorApplyData;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FlexDataNode dataNode = (FlexDataNode) obj;
        this.receiver.getClass();
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AnchorApplyData anchorApplyData = new AnchorApplyData();
        ((ReflectiveFlexDataNode) anchorApplyData.getDataNode()).setupFieldValueMapFrom(dataNode);
        return anchorApplyData;
    }
}
