package com.bytedance.android.live.profit.dress.config;

import X.C21194517q8;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IMainLinkmicDecorationConfig extends InterfaceC21248217yn<ILinkmicDecorationConfig>, ILinkmicDecorationConfig {
    public static final C21194517q8 Companion = C21194517q8.LIZ;

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    String getSponsorBgColor();
}
