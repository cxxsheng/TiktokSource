package com.bytedance.android.live.profit.privilege.model.touch;

import X.C21206817s7;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface TouchPositionDetail extends FlexModel<TouchPositionDetail> {
    public static final C21206817s7 Companion = C21206817s7.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    DiamondListBannerDetail getDiamondListBannerDetail();

    GiftPanelEntranceDetail getGiftPanelPrivilegeEntranceInfo();

    GiftPanelTopDetail getGiftPanelTopDetail();

    void setDiamondListBannerDetail(DiamondListBannerDetail diamondListBannerDetail);

    void setGiftPanelPrivilegeEntranceInfo(GiftPanelEntranceDetail giftPanelEntranceDetail);

    void setGiftPanelTopDetail(GiftPanelTopDetail giftPanelTopDetail);
}
