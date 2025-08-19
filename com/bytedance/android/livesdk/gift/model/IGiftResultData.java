package com.bytedance.android.livesdk.gift.model;

import X.C0AYD;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface IGiftResultData extends FlexModel<IGiftResultData> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    AssetEffectMixInfo getAssetEffectMixInfo();

    int getBuffLevel();

    long getComboCount();

    String getDescribe();

    IText getDisplayText();

    C0AYD getGiftBanner();

    IGiftExtraWrapper getGiftExtra();

    long getGiftId();

    IGiftTip getGiftTip();

    GiftTrayInfo getGiftTrayInfo();

    long getGroupCount();

    long getMsgId();

    long getOriginGiftId();

    long getRepeatCount();

    String getTopBarText();

    IText getTrayDisplayText();
}
