package com.bytedance.android.livesdk.link.model;

import X.C0AX9;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IAnchorBattleUserSettings extends FlexModel<IAnchorBattleUserSettings> {
    public static final C0AX9 Companion = C0AX9.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    boolean getAcceptFollowedInvite();

    boolean getAcceptHourlyRankInvite();

    boolean getAcceptNotFollowerInvite();

    boolean getAcceptPopularityRankInvite();

    boolean getAcceptUnionRecommendInvite();

    boolean getAllowGiftToOtherAnchors();

    boolean getAllowGiftToOtherAnchorsInLinkmic();

    boolean getAllowGiftToOtherAnchorsInPK();

    boolean getAutoStartPropCard();

    long getInviteRejectPermanent();

    long getInviteRejectTemporary();

    String getInviteRejectTemporaryText();

    boolean getPkAcceptVolumeUp();

    boolean getPkAutoConfirm();

    boolean isTurnOn();

    void setAutoStartPropCard(boolean z);
}
