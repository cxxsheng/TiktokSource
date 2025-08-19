package com.bytedance.android.live.recharge.platform.business.model.diamond;

import X.C07WH;
import X.C21182017o7;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ICustomDiamondFlexImpl extends FlexModelBase<ICustomDiamond> implements ICustomDiamond, C07WH {
    public final String couponId;
    public final String describe;
    public final float diamondCountRate;
    public final long id;
    public final int maxPrice;
    public final int minPrice;
    public final int rewardDiamondCount;

    public ICustomDiamondFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ICustomDiamond.class));
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.ICustomDiamond
    public String getCouponId() {
        FlexDataNode dataNode = getDataNode();
        ICustomDiamond.Companion.getClass();
        return (String) dataNode.get(C21182017o7.LJII, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.ICustomDiamond
    public String getDescribe() {
        FlexDataNode dataNode = getDataNode();
        ICustomDiamond.Companion.getClass();
        return (String) dataNode.get(C21182017o7.LJI, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.ICustomDiamond
    public float getDiamondCountRate() {
        FlexDataNode dataNode = getDataNode();
        ICustomDiamond.Companion.getClass();
        return ((Float) dataNode.get(C21182017o7.LJ, Float.valueOf(0.0f))).floatValue();
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.ICustomDiamond
    public long getId() {
        FlexDataNode dataNode = getDataNode();
        ICustomDiamond.Companion.getClass();
        return ((Long) dataNode.get(C21182017o7.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.ICustomDiamond
    public int getMaxPrice() {
        FlexDataNode dataNode = getDataNode();
        ICustomDiamond.Companion.getClass();
        return ((Integer) dataNode.get(C21182017o7.LIZLLL, 0)).intValue();
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.ICustomDiamond
    public int getMinPrice() {
        FlexDataNode dataNode = getDataNode();
        ICustomDiamond.Companion.getClass();
        return ((Integer) dataNode.get(C21182017o7.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.ICustomDiamond
    public int getRewardDiamondCount() {
        FlexDataNode dataNode = getDataNode();
        ICustomDiamond.Companion.getClass();
        return ((Integer) dataNode.get(C21182017o7.LJFF, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ICustomDiamondFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ICustomDiamond.Companion.getClass();
        dataNode.initWith(reader, C21182017o7.LJIIIIZZ);
    }
}
