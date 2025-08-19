package com.bytedance.android.live.profit.lottery;

import X.C17V7;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface ILotteryUserCondition extends FlexModel<ILotteryUserCondition> {
    public static final C17V7 Companion = C17V7.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getFansLevel();

    boolean getFansclubStatusActive();

    boolean getHasActivated();

    boolean getHasCommand();

    boolean getHasFollow();

    boolean getHasGift();

    boolean getHasHelpWish();

    boolean getHasShared();

    boolean isFansclubMember();

    boolean isSubscribeMember();

    boolean isWatching();
}
