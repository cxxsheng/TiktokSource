package com.bytedance.android.livesdk.link.model;

import X.C0AU2;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IBattleSeasonPkResultMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleSeasonPkResultMessage extends InterfaceC21248217yn<IBattleSeasonPkResultMessageBridge>, IBattleSeasonPkResultMessageBridge {
    public static final C0AU2 Companion = C0AU2.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleSeasonPkResultMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleSeasonPkResultMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleSeasonPkResultMessageBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    IGetGradeInfo getGetGrade();

    IPkResult getPkResult();

    IUpGradeResult getUpGradeResult();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleSeasonPkResultMessageBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
