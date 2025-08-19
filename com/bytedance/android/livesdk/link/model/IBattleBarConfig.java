package com.bytedance.android.livesdk.link.model;

import X.C0AVQ;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleBarConfig extends FlexModel<IBattleBarConfig> {
    public static final C0AVQ Companion = C0AVQ.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ IAnimeInfo getAnimeInfo();

    /* synthetic */ String getLeftColor();

    /* synthetic */ String getLeftScoreViewColor();

    /* synthetic */ String getRightColor();

    /* synthetic */ String getRightScoreViewColor();
}
