package com.bytedance.android.livesdk.gift.platform.core.model;

import X.C1643810slk;
import X.C1644150smI;
import X.C1644520smt;
import X.C1644540smv;
import X.C1644710snC;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface IGiftsInfo extends FlexModel<IGiftsInfo> {
    public static final C1644520smt Companion = C1644520smt.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    C1643810slk getExtraParam();

    List<Long> getFansClubIds();

    long getFastGiftId();

    long getFirstChargeSpeedyGiftId();

    List<C1644710snC> getGiftComboInfoList();

    IImageModel getGiftEntranceIcon();

    GiftSearchConfig getGiftSearchConfig();

    List<C1644540smv> getGroupCountInfo();

    List<Long> getHonorLevelGiftIds();

    Map<String, String> getMsgProcessFilter();

    long getNewGiftId();

    String getNewGiftTip();

    List<Long> getNobleGiftIds();

    C1644150smI getSpeedyGiftPopupInfo();
}
