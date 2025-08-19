package com.bytedance.android.live.recharge.platform.business.model.diamond;

import X.C07WH;
import X.C21148817il;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IPanelExtraInfoFlexImpl extends FlexModelBase<IPanelExtraInfo> implements IPanelExtraInfo, C07WH {
    public final String confirmButtonDesc;
    public final String confirmButtonUpperBubbleInfo;
    public final CouponBarInfo couponBarInfo;
    public NullableCachedModelProperty<CouponBarInfo> couponBarInfoDelegate;
    public final String couponInfo;
    public final String diamondDesc;
    public final Map<String, MetricsTags> eventMap;
    public final String preCalcInfo;

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfo
    public CouponBarInfo getCouponBarInfo() {
        return this.couponBarInfoDelegate.getValue();
    }

    public IPanelExtraInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPanelExtraInfo.class));
        IPanelExtraInfo.Companion.getClass();
        this.couponBarInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C21148817il.LIZLLL, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfo
    public String getConfirmButtonDesc() {
        FlexDataNode dataNode = getDataNode();
        IPanelExtraInfo.Companion.getClass();
        return (String) dataNode.get(C21148817il.LJFF, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfo
    public String getConfirmButtonUpperBubbleInfo() {
        FlexDataNode dataNode = getDataNode();
        IPanelExtraInfo.Companion.getClass();
        return (String) dataNode.get(C21148817il.LIZJ, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfo
    public String getCouponInfo() {
        FlexDataNode dataNode = getDataNode();
        IPanelExtraInfo.Companion.getClass();
        return (String) dataNode.get(C21148817il.LIZIZ, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfo
    public String getDiamondDesc() {
        FlexDataNode dataNode = getDataNode();
        IPanelExtraInfo.Companion.getClass();
        return (String) dataNode.get(C21148817il.LJ, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfo
    public Map<String, MetricsTags> getEventMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IPanelExtraInfo.Companion.getClass();
        return (Map) dataNode.get(C21148817il.LJII, linkedHashMap);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfo
    public String getPreCalcInfo() {
        FlexDataNode dataNode = getDataNode();
        IPanelExtraInfo.Companion.getClass();
        return (String) dataNode.get(C21148817il.LJI, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPanelExtraInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IPanelExtraInfo.Companion.getClass();
        this.couponBarInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C21148817il.LIZLLL, null);
        getDataNode().initWith(reader, C21148817il.LJIIIIZZ);
    }
}
