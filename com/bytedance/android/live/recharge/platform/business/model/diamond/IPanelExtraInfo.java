package com.bytedance.android.live.recharge.platform.business.model.diamond;

import X.C21148817il;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IPanelExtraInfo extends FlexModel<IPanelExtraInfo> {
    public static final C21148817il Companion = C21148817il.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getConfirmButtonDesc();

    String getConfirmButtonUpperBubbleInfo();

    CouponBarInfo getCouponBarInfo();

    String getCouponInfo();

    String getDiamondDesc();

    Map<String, MetricsTags> getEventMap();

    String getPreCalcInfo();
}
