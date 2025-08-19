package com.bytedance.android.live.recharge.platform.business.model.diamond;

import X.C07WH;
import X.C21208717sQ;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class DiamondCouponInfoFlexImpl extends FlexModelBase<DiamondCouponInfo> implements DiamondCouponInfo, C07WH {
    public final String conditionTitle;
    public final String couponId;
    public final String discountAmount;
    public final String discountAmountUtil;
    public final Long expiredTime;
    public final boolean isDisable;
    public final boolean isSelected;
    public final String subTitle;
    public final String title;

    public DiamondCouponInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(DiamondCouponInfo.class));
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.DiamondCouponInfo
    public String getConditionTitle() {
        FlexDataNode dataNode = getDataNode();
        DiamondCouponInfo.Companion.getClass();
        return (String) dataNode.get(C21208717sQ.LJII, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.DiamondCouponInfo
    public String getCouponId() {
        FlexDataNode dataNode = getDataNode();
        DiamondCouponInfo.Companion.getClass();
        return (String) dataNode.get(C21208717sQ.LIZIZ, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.DiamondCouponInfo
    public String getDiscountAmount() {
        FlexDataNode dataNode = getDataNode();
        DiamondCouponInfo.Companion.getClass();
        return (String) dataNode.get(C21208717sQ.LJFF, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.DiamondCouponInfo
    public String getDiscountAmountUtil() {
        FlexDataNode dataNode = getDataNode();
        DiamondCouponInfo.Companion.getClass();
        return (String) dataNode.get(C21208717sQ.LJI, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.DiamondCouponInfo
    public Long getExpiredTime() {
        FlexDataNode dataNode = getDataNode();
        DiamondCouponInfo.Companion.getClass();
        return (Long) dataNode.get(C21208717sQ.LIZJ, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.DiamondCouponInfo
    public String getSubTitle() {
        FlexDataNode dataNode = getDataNode();
        DiamondCouponInfo.Companion.getClass();
        return (String) dataNode.get(C21208717sQ.LJ, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.DiamondCouponInfo
    public String getTitle() {
        FlexDataNode dataNode = getDataNode();
        DiamondCouponInfo.Companion.getClass();
        return (String) dataNode.get(C21208717sQ.LIZLLL, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.DiamondCouponInfo
    public boolean isDisable() {
        FlexDataNode dataNode = getDataNode();
        DiamondCouponInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C21208717sQ.LJIIIIZZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.DiamondCouponInfo
    public boolean isSelected() {
        FlexDataNode dataNode = getDataNode();
        DiamondCouponInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C21208717sQ.LJIIIZ, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiamondCouponInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        DiamondCouponInfo.Companion.getClass();
        dataNode.initWith(reader, C21208717sQ.LJIIJ);
    }
}
