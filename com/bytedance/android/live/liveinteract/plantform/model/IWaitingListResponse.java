package com.bytedance.android.live.liveinteract.plantform.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface IWaitingListResponse extends FlexModel<IWaitingListResponse> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getAddPriceAudienceNum();

    IText getDisplayText();

    boolean getHasMore();

    boolean getHasPreApply();

    List<IWaitingListUser> getMWaitingUserInfo();

    String getNextCursor();

    long getNormalListTotalCount();

    long getNow();

    boolean getOpenPaidQueue();

    long getPaidListTotalCount();

    boolean getShowPaidLinkGuide();

    boolean getShowPaidListTab();

    int getSortStrategy();

    long getTotalCount();

    int getWaitingListType();

    IWaitingListUser getWaitingUser();
}
