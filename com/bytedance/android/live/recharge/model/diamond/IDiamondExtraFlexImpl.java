package com.bytedance.android.live.recharge.model.diamond;

import X.C07WH;
import X.C21172317mY;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IDiamondExtraFlexImpl extends FlexModelBase<IDiamondExtra> implements IDiamondExtra, C07WH {
    public final String confirmButtonUpperBubbleInfo;
    public final String couponInfo;

    public IDiamondExtraFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IDiamondExtra.class));
    }

    @Override // com.bytedance.android.live.recharge.model.diamond.IDiamondExtra
    public String getConfirmButtonUpperBubbleInfo() {
        FlexDataNode dataNode = getDataNode();
        IDiamondExtra.Companion.getClass();
        return (String) dataNode.get(C21172317mY.LIZJ, null);
    }

    @Override // com.bytedance.android.live.recharge.model.diamond.IDiamondExtra
    public String getCouponInfo() {
        FlexDataNode dataNode = getDataNode();
        IDiamondExtra.Companion.getClass();
        return (String) dataNode.get(C21172317mY.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IDiamondExtraFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IDiamondExtra.Companion.getClass();
        dataNode.initWith(reader, C21172317mY.LIZLLL);
    }
}
