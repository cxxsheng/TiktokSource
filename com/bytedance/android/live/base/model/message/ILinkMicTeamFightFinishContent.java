package com.bytedance.android.live.base.model.message;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public interface ILinkMicTeamFightFinishContent extends FlexModel<ILinkMicTeamFightFinishContent> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getFinishReason();

    long getFinishRoomId();

    String getFinishToast();

    String getFinishUserIdString();

    String getGuestFinishToast();

    boolean getNeedToast();

    void setFinishReason(int i);

    void setFinishToast(String str);

    void setNeedToast(boolean z);
}
