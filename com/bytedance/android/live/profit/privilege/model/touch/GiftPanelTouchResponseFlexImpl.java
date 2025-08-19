package com.bytedance.android.live.profit.privilege.model.touch;

import X.C07WH;
import X.C1651300sxp;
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
/* loaded from: classes27.dex */
public class GiftPanelTouchResponseFlexImpl extends FlexModelBase<GiftPanelTouchResponse> implements GiftPanelTouchResponse, C07WH {
    public final Map<String, String> extra;
    public final RechargeButtonTouch rechargeButtonTouch;
    public NullableCachedModelProperty<RechargeButtonTouch> rechargeButtonTouchDelegate;

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTouchResponse
    public RechargeButtonTouch getRechargeButtonTouch() {
        return this.rechargeButtonTouchDelegate.getValue();
    }

    public GiftPanelTouchResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(GiftPanelTouchResponse.class));
        GiftPanelTouchResponse.Companion.getClass();
        this.rechargeButtonTouchDelegate = new NullableCachedModelProperty<>(getDataNode(), C1651300sxp.LIZIZ, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTouchResponse
    public Map<String, String> getExtra() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        GiftPanelTouchResponse.Companion.getClass();
        return (Map) dataNode.get(C1651300sxp.LIZJ, linkedHashMap);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GiftPanelTouchResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        GiftPanelTouchResponse.Companion.getClass();
        this.rechargeButtonTouchDelegate = new NullableCachedModelProperty<>(getDataNode(), C1651300sxp.LIZIZ, null);
        getDataNode().initWith(reader, C1651300sxp.LIZLLL);
    }
}
