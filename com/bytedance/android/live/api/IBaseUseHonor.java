package com.bytedance.android.live.api;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.user.IGradeBuffInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes39.dex */
public interface IBaseUseHonor extends FlexModel<IBaseUseHonor> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IGradeBuffInfo getBuffInfo();

    long getCurrentDiamond();

    String getGradeDescribe();

    boolean getGradeDescribeShining();

    IImageModel getHonorBuffBadge();

    int getLevel();

    IImageModel getLiveIcon();

    IImageModel getNewImIconWithLevel();

    IImageModel getNewLiveIcon();

    long getNextDiamond();

    IImageModel getProfileDialogBackBg();

    IImageModel getProfileDialogBg();

    long getScore();

    long getScreenChatType();

    long getThisGradeMaxDiamond();

    long getThisGradeMinDiamond();

    long getTotalDiamond();

    void setBuffInfo(IGradeBuffInfo iGradeBuffInfo);

    void setGradeDescribe(String str);

    void setGradeDescribeShining(boolean z);

    void setLevel(int i);

    void setNewImIconWithLevel(IImageModel iImageModel);

    void setNewLiveIcon(IImageModel iImageModel);

    void setScore(long j);

    void setScreenChatType(long j);

    void setThisGradeMaxDiamond(long j);

    void setThisGradeMinDiamond(long j);
}
