package com.bytedance.android.live.recharge.platform.business.model.diamond;

import X.C21208717sQ;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface DiamondCouponInfo extends FlexModel<DiamondCouponInfo> {
    public static final C21208717sQ Companion = C21208717sQ.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getConditionTitle();

    String getCouponId();

    String getDiscountAmount();

    String getDiscountAmountUtil();

    Long getExpiredTime();

    String getSubTitle();

    String getTitle();

    boolean isDisable();

    boolean isSelected();
}
