package com.bytedance.android.live.incentive.balance.gemstone;

import X.C07WH;
import X.C21177017nJ;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class DiamondExchangeResponseFlexImpl extends FlexModelBase<DiamondExchangeResponse> implements DiamondExchangeResponse, C07WH {
    public final String orderId;
    public final String prompt;
    public final String promptBody;
    public final int userType;

    public DiamondExchangeResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(DiamondExchangeResponse.class));
    }

    @Override // com.bytedance.android.live.incentive.balance.gemstone.DiamondExchangeResponse
    public String getOrderId() {
        FlexDataNode dataNode = getDataNode();
        DiamondExchangeResponse.Companion.getClass();
        return (String) dataNode.get(C21177017nJ.LIZIZ, "");
    }

    @Override // com.bytedance.android.live.incentive.balance.gemstone.DiamondExchangeResponse
    public String getPrompt() {
        FlexDataNode dataNode = getDataNode();
        DiamondExchangeResponse.Companion.getClass();
        return (String) dataNode.get(C21177017nJ.LIZLLL, "");
    }

    @Override // com.bytedance.android.live.incentive.balance.gemstone.DiamondExchangeResponse
    public String getPromptBody() {
        FlexDataNode dataNode = getDataNode();
        DiamondExchangeResponse.Companion.getClass();
        return (String) dataNode.get(C21177017nJ.LJ, "");
    }

    @Override // com.bytedance.android.live.incentive.balance.gemstone.DiamondExchangeResponse
    public int getUserType() {
        FlexDataNode dataNode = getDataNode();
        DiamondExchangeResponse.Companion.getClass();
        return ((Integer) dataNode.get(C21177017nJ.LIZJ, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiamondExchangeResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        DiamondExchangeResponse.Companion.getClass();
        dataNode.initWith(reader, C21177017nJ.LJFF);
    }
}
