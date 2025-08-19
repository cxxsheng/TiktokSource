package com.bytedance.android.live.profit.fansclub.backend;

import X.C17XT;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IMainParticipateIncentive extends InterfaceC21248217yn<IFansclubParticipateIncentive>, IFansclubParticipateIncentive {
    public static final C17XT Companion = C17XT.LIZ;

    @Override // com.bytedance.android.live.profit.fansclub.backend.IFansclubParticipateIncentive, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.live.profit.fansclub.backend.IFansclubParticipateIncentive, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    String getPopupData();
}
