package com.bytedance.android.live.profit.lottery;

import X.C21238717xG;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface ILotteryInfo extends FlexModel<ILotteryInfo> {
    public static final C21238717xG Companion = C21238717xG.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getAnchorId();

    String getAnchorOpenId();

    long getCandidateNum();

    List<ILotteryCondition> getConditions();

    long getCountDown();

    long getCurrentTime();

    long getDrawTime();

    String getExtra();

    int getIndex();

    String getLaunchTaskId();

    long getLotteryId();

    String getLotteryIdStr();

    long getLuckyCount();

    List<ILotteryLuckyUser> getLuckyUsers();

    int getOwnerType();

    long getOwnerUserId();

    String getOwnerUserOpenId();

    long getPrizeCount();

    ILotteryPrize getPrizeInfo();

    long getRealDrawTime();

    long getRealLuckyCount();

    long getRoomId();

    String getRoomIdStr();

    String getSecAnchorId();

    String getSecOwnerUserId();

    String getServerBizData();

    long getStartTime();

    int getStatus();

    long getTotalGrantCount();

    String getUiConfig();

    boolean getUseNewDrawInteraction();

    long getWithdrawCount();
}
