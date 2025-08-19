package com.bytedance.android.live.profit.dress;

import X.C21197317qa;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.profit.dress.config.IAvatarBorderConfig;
import com.bytedance.android.live.profit.dress.config.IBadgeConfig;
import com.bytedance.android.live.profit.dress.config.IEnterEffectConfig;
import com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig;
import com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig;
import com.bytedance.android.live.profit.dress.config.ILinkmicRealTimeChorusConfig;
import com.bytedance.android.live.profit.dress.config.IOpenAssetConfig;
import com.bytedance.android.live.profit.dress.config.IProfileSkinConfig;
import com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin;
import com.bytedance.android.live.profit.dress.config.IRolePropConfig;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IDressModel extends FlexModel<IDressModel> {
    public static final C21197317qa Companion = C21197317qa.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IAvatarBorderConfig getAvatarBorderConfig();

    IBadgeConfig getBadgeConfig();

    String getDressId();

    String getDressName();

    int getDressType();

    IEnterEffectConfig getEnterEffectConfig();

    IGuestBattleThemeElementConfig getGuestBattleThemeElement();

    ILinkmicDecorationConfig getLinkmicDecorationConfig();

    ILinkmicRealTimeChorusConfig getLinkmicRealTimeChorusConfig();

    IOpenAssetConfig getOpenAssetConfig();

    long getPriority();

    IProfileSkinConfig getProfileSkinConfig();

    IRedEnvelopeSkin getRedEnvelopeSkin();

    IRolePropConfig getRolePropConfig();
}
