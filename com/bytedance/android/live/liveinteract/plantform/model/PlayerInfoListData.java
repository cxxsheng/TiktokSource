package com.bytedance.android.live.liveinteract.plantform.model;

import X.C265540AMb;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface PlayerInfoListData extends FlexModel<PlayerInfoListData> {
    public static final C265540AMb Companion = C265540AMb.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    List<ILinkPlayerInfoBridge> getAiGuests();

    List<ILinkPlayerInfoBridge> getFriends();

    boolean getHasMore();

    boolean getHasPreApply();

    List<LinkmicPositionItem> getLockedPositions();

    String getNextCursor();

    long getNow();

    List<ILinkPlayerInfoBridge> getPlayerInfo();

    boolean getShowPaidLinkGuide();

    int getSortStrategy();

    long getTotalCount();

    void setAiGuests(List<? extends ILinkPlayerInfoBridge> list);

    void setFriends(List<? extends ILinkPlayerInfoBridge> list);

    void setHasMore(boolean z);

    void setHasPreApply(boolean z);

    void setLockedPositions(List<? extends LinkmicPositionItem> list);

    void setNextCursor(String str);

    void setNow(long j);

    void setPlayerInfo(List<? extends ILinkPlayerInfoBridge> list);

    void setShowPaidLinkGuide(boolean z);

    void setSortStrategy(int i);

    void setTotalCount(long j);
}
