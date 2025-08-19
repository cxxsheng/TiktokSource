package com.bytedance.android.live.recharge.platform.business.model.exchange;

import X.C07WH;
import X.C21176917nI;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IDiamondExchangeDataHsFlexImpl extends FlexModelBase<IDiamondExchangeDataHs> implements IDiamondExchangeDataHs, C07WH {
    public final String orderId;
    public final String prompt;
    public final String promptBody;
    public final int userType;

    public IDiamondExchangeDataHsFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IDiamondExchangeDataHs.class));
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.exchange.IDiamondExchangeDataHs, X.InterfaceC21194117q4
    public String getOrderId() {
        FlexDataNode dataNode = getDataNode();
        IDiamondExchangeDataHs.Companion.getClass();
        return (String) dataNode.get(C21176917nI.LJ, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.exchange.IDiamondExchangeDataHs
    public String getPrompt() {
        FlexDataNode dataNode = getDataNode();
        IDiamondExchangeDataHs.Companion.getClass();
        return (String) dataNode.get(C21176917nI.LIZJ, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.exchange.IDiamondExchangeDataHs
    public String getPromptBody() {
        FlexDataNode dataNode = getDataNode();
        IDiamondExchangeDataHs.Companion.getClass();
        return (String) dataNode.get(C21176917nI.LIZLLL, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.exchange.IDiamondExchangeDataHs
    public int getUserType() {
        FlexDataNode dataNode = getDataNode();
        IDiamondExchangeDataHs.Companion.getClass();
        return ((Integer) dataNode.get(C21176917nI.LIZIZ, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IDiamondExchangeDataHsFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IDiamondExchangeDataHs.Companion.getClass();
        dataNode.initWith(reader, C21176917nI.LJFF);
    }
}
