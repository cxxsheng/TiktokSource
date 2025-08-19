package com.bytedance.android.livesdk.link.model;

import X.C0AX8;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IAnchorLinkmicUserSettings extends FlexModel<IAnchorLinkmicUserSettings> {
    public static final C0AX8 Companion = C0AX8.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    boolean getAcceptBigLayout();

    boolean getAcceptFriendInvite();

    boolean getAcceptHourlyRankInvite();

    boolean getAcceptMultiAnchorLink();

    boolean getAcceptNotFollowerInvite();

    boolean getAcceptPopularityRankInvite();

    boolean getAcceptRecommendSearchInvite();

    boolean getAllowGiftToOtherAnchors();

    boolean getAllowGiftToOtherAnchorsInLinkmic();

    boolean getAllowGiftToOtherAnchorsInPK();

    boolean isTurnOn();
}
