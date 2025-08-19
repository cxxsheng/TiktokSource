package com.bytedance.android.live.recharge.platform.model;

import X.C07WH;
import X.C17ZR;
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
public class DiamondExtraInfoFlexImpl extends FlexModelBase<DiamondExtraInfo> implements DiamondExtraInfo, C07WH {
    public final Map<String, String> bizExtra;
    public final RechargeBannerInfo rechargeBannerInfo;
    public NullableCachedModelProperty<RechargeBannerInfo> rechargeBannerInfoDelegate;

    @Override // com.bytedance.android.live.recharge.platform.model.DiamondExtraInfo
    public RechargeBannerInfo getRechargeBannerInfo() {
        return this.rechargeBannerInfoDelegate.getValue();
    }

    public DiamondExtraInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(DiamondExtraInfo.class));
        DiamondExtraInfo.Companion.getClass();
        this.rechargeBannerInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C17ZR.LIZIZ, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.model.DiamondExtraInfo
    public Map<String, String> getBizExtra() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        DiamondExtraInfo.Companion.getClass();
        return (Map) dataNode.get(C17ZR.LIZJ, linkedHashMap);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiamondExtraInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        DiamondExtraInfo.Companion.getClass();
        this.rechargeBannerInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C17ZR.LIZIZ, null);
        getDataNode().initWith(reader, C17ZR.LIZLLL);
    }
}
