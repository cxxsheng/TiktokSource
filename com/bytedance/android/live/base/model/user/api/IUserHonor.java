package com.bytedance.android.live.base.model.user.api;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IBaseUseHonor;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes49.dex */
public interface IUserHonor extends IBaseUseHonor {
    @Override // com.bytedance.android.live.api.IBaseUseHonor, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.live.api.IBaseUseHonor, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getCurrentHonorIcon();

    String getCurrentHonorName();

    IImageModel getDiamondIcon();

    String getGradeBanner();

    boolean getGradeDescribeShining();

    List<Object> getGradeIconList();

    IImageModel getImIcon();

    IImageModel getImIconWithLevel();

    IImageModel getLiveIcon();

    IImageModel getNewLiveIcon();

    IImageModel getNextHonorIcon();

    String getNextHonorName();

    String getNextPrivileges();

    long getPayDiamondBak();

    long getUpgradeNeedConsume();

    void setNextPrivileges(String str);

    void setPayDiamondBak(long j);
}
