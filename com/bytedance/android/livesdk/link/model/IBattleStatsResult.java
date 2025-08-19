package com.bytedance.android.livesdk.link.model;

import X.C0ACT;
import X.InterfaceC21248217yn;
import X.InterfaceC2479609gt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleStatsResult extends FlexModel<IBattleStatsResult>, InterfaceC2479609gt {
    public static final C0ACT Companion = C0ACT.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ List<IBattleDataScore> getBattleScorePairList();

    /* synthetic */ IBattleDataSetting getBattleSetting();

    /* synthetic */ Map<String, IBattleUserInfo> getBattleUserInfoMap();

    /* synthetic */ IBreakthroughInfo getBreakthroughInfo();

    /* synthetic */ long getChannelId();

    /* synthetic */ IChannelInfo getChannelInfo();

    /* synthetic */ String getGuestId();

    /* synthetic */ List<IMvpListInfo> getMvpListInfoList();

    /* synthetic */ IBattleSkinConfig getSkinConfig();

    /* synthetic */ int getSkinType();

    /* synthetic */ ITeamTask getTeamTask();

    /* synthetic */ String getTeamTaskJson();
}
