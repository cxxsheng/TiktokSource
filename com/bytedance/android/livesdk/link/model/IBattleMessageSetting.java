package com.bytedance.android.livesdk.link.model;

import X.C0AXJ;
import X.InterfaceC20910516lQ;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IBattleMessageSetting extends FlexModel<IBattleMessageSetting>, InterfaceC20910516lQ {
    public static final C0AXJ Companion = C0AXJ.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ String getActivityType();

    /* synthetic */ String getBannerUrl();

    @Override // X.InterfaceC20910516lQ
    /* synthetic */ IBattleBarConfig getBarConfig();

    /* synthetic */ String getBattleConfig();

    @Override // X.InterfaceC20910516lQ
    /* synthetic */ IBattleConfigSetting getBattleConfigSetting();

    @Override // X.InterfaceC20910516lQ
    /* synthetic */ long getBattleId();

    @Override // X.InterfaceC20910516lQ
    /* synthetic */ int getBattleType();

    @Override // X.InterfaceC20910516lQ
    /* synthetic */ long getChannelId();

    /* synthetic */ String getDisconnectToastContent();

    @Override // X.InterfaceC20910516lQ
    /* synthetic */ boolean getDisplayLastResult();

    @Override // X.InterfaceC20910516lQ
    /* synthetic */ long getDuration();

    /* synthetic */ IBattleBarConfig getHotsoonBarConfig();

    /* synthetic */ String getHotsoonNotifySchemeUrl();

    String getInitiatorId();

    @Override // X.InterfaceC20910516lQ
    /* synthetic */ int getInviteType();

    @Override // X.InterfaceC20910516lQ
    /* synthetic */ String getLynxData();

    @Override // X.InterfaceC20910516lQ
    /* synthetic */ long getMatchType();

    @Override // X.InterfaceC20910516lQ
    /* synthetic */ int getMode();

    @Override // X.InterfaceC20910516lQ
    /* synthetic */ boolean getNeedCloseLinkmic();

    /* synthetic */ String getNotifySchemeUrl();

    /* synthetic */ int getOptimizeVersion();

    /* synthetic */ List<Integer> getPlayTags();

    @Override // X.InterfaceC20910516lQ
    /* synthetic */ IBattleTitleConfig getPunishConfig();

    @Override // X.InterfaceC20910516lQ
    /* synthetic */ long getPunishDuration();

    @Override // X.InterfaceC20910516lQ
    /* synthetic */ boolean getPunishOptimizeOn();

    @Override // X.InterfaceC20910516lQ
    /* synthetic */ long getPunishStartTimeMs();

    @Override // X.InterfaceC20910516lQ
    /* synthetic */ long getStartTimeMs();

    @Override // X.InterfaceC20910516lQ
    /* synthetic */ long getStatusDisplayDuration();

    @Override // X.InterfaceC20910516lQ
    /* synthetic */ long getStealTowerDuration();

    @Override // X.InterfaceC20910516lQ
    /* synthetic */ String getTheme();

    @Override // X.InterfaceC20910516lQ
    /* synthetic */ IBattleTitleConfig getTitleConfig();

    @Override // X.InterfaceC20910516lQ
    /* synthetic */ long get_bloodDisplayDuration();

    @Override // X.InterfaceC20910516lQ
    /* synthetic */ void setPunishDuration(long j);
}
