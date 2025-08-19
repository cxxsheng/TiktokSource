package com.bytedance.android.live.recharge.platform.business.model.diamond;

import X.C07WH;
import X.C21096117aG;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class PreCalcPromotionResultFlexImpl extends FlexModelBase<PreCalcPromotionResult> implements PreCalcPromotionResult, C07WH {
    public List<? extends DiamondCouponInfo> coupons;
    public final Map<Long, IPanelExtraInfo> panelExtraInfo;

    public PreCalcPromotionResultFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(PreCalcPromotionResult.class));
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.PreCalcPromotionResult
    public List<DiamondCouponInfo> getCoupons() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        PreCalcPromotionResult.Companion.getClass();
        return (List) dataNode.get(C21096117aG.LIZJ, arrayList);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.PreCalcPromotionResult
    public Map<Long, IPanelExtraInfo> getPanelExtraInfo() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        PreCalcPromotionResult.Companion.getClass();
        return (Map) dataNode.get(C21096117aG.LIZIZ, linkedHashMap);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.PreCalcPromotionResult
    public void setCoupons(List<? extends DiamondCouponInfo> list) {
        FlexDataNode dataNode = getDataNode();
        PreCalcPromotionResult.Companion.getClass();
        dataNode.set(C21096117aG.LIZJ, list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreCalcPromotionResultFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        PreCalcPromotionResult.Companion.getClass();
        dataNode.initWith(reader, C21096117aG.LIZLLL);
    }
}
