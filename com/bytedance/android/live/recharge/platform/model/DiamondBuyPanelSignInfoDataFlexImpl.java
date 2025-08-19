package com.bytedance.android.live.recharge.platform.model;

import X.C07WH;
import X.C21171917mU;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class DiamondBuyPanelSignInfoDataFlexImpl extends FlexModelBase<DiamondBuyPanelSignInfoData> implements DiamondBuyPanelSignInfoData, C07WH {
    public String renderDataInfo;
    public List<? extends SignData> signInfos;
    public int type;

    public DiamondBuyPanelSignInfoDataFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(DiamondBuyPanelSignInfoData.class));
    }

    @Override // com.bytedance.android.live.recharge.platform.model.DiamondBuyPanelSignInfoData
    public String getRenderDataInfo() {
        FlexDataNode dataNode = getDataNode();
        DiamondBuyPanelSignInfoData.Companion.getClass();
        return (String) dataNode.get(C21171917mU.LIZJ, "");
    }

    @Override // com.bytedance.android.live.recharge.platform.model.DiamondBuyPanelSignInfoData
    public List<SignData> getSignInfos() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        DiamondBuyPanelSignInfoData.Companion.getClass();
        return (List) dataNode.get(C21171917mU.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.live.recharge.platform.model.DiamondBuyPanelSignInfoData
    public int getType() {
        FlexDataNode dataNode = getDataNode();
        DiamondBuyPanelSignInfoData.Companion.getClass();
        return ((Integer) dataNode.get(C21171917mU.LIZLLL, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiamondBuyPanelSignInfoDataFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        DiamondBuyPanelSignInfoData.Companion.getClass();
        dataNode.initWith(reader, C21171917mU.LJ);
    }

    @Override // com.bytedance.android.live.recharge.platform.model.DiamondBuyPanelSignInfoData
    public void setRenderDataInfo(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        DiamondBuyPanelSignInfoData.Companion.getClass();
        dataNode.set(C21171917mU.LIZJ, value);
    }

    @Override // com.bytedance.android.live.recharge.platform.model.DiamondBuyPanelSignInfoData
    public void setSignInfos(List<? extends SignData> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        DiamondBuyPanelSignInfoData.Companion.getClass();
        dataNode.set(C21171917mU.LIZIZ, value);
    }

    @Override // com.bytedance.android.live.recharge.platform.model.DiamondBuyPanelSignInfoData
    public void setType(int i) {
        FlexDataNode dataNode = getDataNode();
        DiamondBuyPanelSignInfoData.Companion.getClass();
        dataNode.set(C21171917mU.LIZLLL, Integer.valueOf(i));
    }
}
