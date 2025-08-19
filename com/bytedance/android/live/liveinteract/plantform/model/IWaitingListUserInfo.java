package com.bytedance.android.live.liveinteract.plantform.model;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface IWaitingListUserInfo extends FlexModel<IWaitingListUserInfo> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getApplyReason();

    Long getApplyTimeSec();

    String getFuzzyFanTicketStr();

    String getLast7DaysGiftCountTxt();

    boolean isHasExpired();

    boolean isMutualFollow();

    void setApplyReason(String str);

    void setApplyTimeSec(Long l);

    void setFuzzyFanTicketStr(String str);

    void setHasExpired(boolean z);

    void setLast7DaysGiftCountTxt(String str);

    void setMutualFollow(boolean z);
}
