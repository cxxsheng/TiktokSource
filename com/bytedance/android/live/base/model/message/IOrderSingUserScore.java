package com.bytedance.android.live.base.model.message;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IOrderSingUserScore extends FlexModel<IOrderSingUserScore> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getCurrentRoundMicCount();

    int getCurrentScore();

    int getCurrentTaskMicrophoneType();

    int getGoldenMicrophoneNum();

    int getNeedScoreToNext();

    int getOrderSingStage();

    int getSilverMicrophoneNum();

    IBaseUser getTitleSponsor();

    String getUserIdString();

    void setTitleSponsor(IBaseUser iBaseUser);
}
