package com.bytedance.android.live.recharge.platform.business.model.income;

import X.C21177417nN;
import X.InterfaceC21195417qH;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.recharge.platform.business.model.IIncomeRebateData;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IIncomeBalanceInfoDy extends FlexModel<IIncomeBalanceInfoDy>, InterfaceC21195417qH {
    public static final C21177417nN Companion = C21177417nN.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ long getCashBalance();

    long getEquivalentCashValue();

    long getGoldBalance();

    /* synthetic */ long getMaxCash();

    long getMaxGoldCount();

    IIncomeRebateData getRebateData();
}
