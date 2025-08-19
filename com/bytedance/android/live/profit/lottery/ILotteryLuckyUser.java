package com.bytedance.android.live.profit.lottery;

import X.C17WI;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface ILotteryLuckyUser extends FlexModel<ILotteryLuckyUser> {
    public static final C17WI Companion = C17WI.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getAvatarUrl();

    long getExpireTime();

    long getGrantCount();

    long getLotteryId();

    long getLuckyId();

    String getOrderInfo();

    String getPrizeName();

    long getPrizeType();

    long getRoomId();

    String getSecUserId();

    boolean getUseNewAward();

    String getUserExtraInfo();

    long getUserId();

    String getUserName();

    String getUserOpenId();
}
