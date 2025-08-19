package com.bytedance.android.livesdk.link.model;

import X.C0AX2;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IRivalRankSeasonInfo extends FlexModel<IRivalRankSeasonInfo> {
    public static final C0AX2 Companion = C0AX2.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getBgImg();

    String getButtonText();

    boolean getEnableTab();

    IQualifyInfo getQualifyInfo();

    IRankInfo getRankInfo();

    String getRankSchema();

    String getRuleSchema();

    IScoreInfo getScoreInfo();

    int getSeasonStatus();

    String getUnLockTxt();

    boolean isUnlockedRank();
}
