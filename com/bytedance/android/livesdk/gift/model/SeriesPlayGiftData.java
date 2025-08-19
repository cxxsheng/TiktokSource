package com.bytedance.android.livesdk.gift.model;

import X.C1641210shY;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface SeriesPlayGiftData extends FlexModel<SeriesPlayGiftData> {
    public static final C1641210shY Companion = C1641210shY.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IAnchorGiftData getAnchorGift();

    AssetEffectMixInfo getAssetEffectMixInfo();

    String getDiyItemInfo();

    IGift getGift();

    SendTogetherInfo getSendTogetherInfo();

    SeriesTrayInfo getSeriesTrayInfo();
}
