package com.bytedance.android.livesdk.link.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IRivalsListsData extends FlexModel<IRivalsListsData> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ IRivalGroupData getActivityData();

    /* synthetic */ IAnchorTopTips getAnchorTopTips();

    /* synthetic */ IAutoMatchBanner getAutoMatchBanner();

    /* synthetic */ long getDurationTime();

    /* synthetic */ List<IRoom> getFollowedList();

    /* synthetic */ String getFollowedListGroupName();

    /* synthetic */ boolean getPkAvailable();

    /* synthetic */ List<IRoom> getRecentList();

    /* synthetic */ List<IRoom> getRecommendList();

    /* synthetic */ Map<Long, IRivalExtraInfo> getRivalExtraInfos();

    /* synthetic */ Map<Long, IBattleRivalTags> getRoom2Tags();

    /* synthetic */ IRivalsSearchBar getSearchBar();

    /* synthetic */ int getSkinType();

    List<IRoom> getSortedFollowedList();

    /* synthetic */ long getTabLocate();

    /* synthetic */ Map<Long, IBattleRivalTags> getTagsMap();

    /* synthetic */ IRivalsTipBar getTipBar();

    /* synthetic */ String getTips();

    void setSortedFollowedList(List<? extends IRoom> list);
}
