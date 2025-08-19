package com.bytedance.android.livesdk.chatroom.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface IWaitingListResult extends FlexModel<IWaitingListResult> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IWaitingListUser getCurrentUserWaitingInfo();

    IText getDisplayText();

    boolean getHasMore();

    boolean getHasPrepareApply();

    String getNextCursor();

    long getNormalListTotalCount();

    long getNow();

    boolean getOpenPaidQueue();

    long getPaidListTotalCount();

    boolean getShowPaidLinkMicGuide();

    boolean getShowPaidListTab();

    int getSortType();

    long getTotalCount();

    int getWaitingListType();

    List<IWaitingListUser> getWaitingUserList();
}
