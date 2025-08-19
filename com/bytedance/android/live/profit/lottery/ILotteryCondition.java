package com.bytedance.android.live.profit.lottery;

import X.C21199117qs;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface ILotteryCondition extends FlexModel<ILotteryCondition> {
    public static final C21199117qs Companion = C21199117qs.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getConditionId();

    String getContent();

    String getDescription();

    long getGiftCount();

    long getGiftId();

    String getGiftName();

    long getMinFansLevel();

    long getNeedDiamondCount();

    int getStatus();

    int getType();
}
