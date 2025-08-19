package com.bytedance.android.livesdk.link.model;

import X.C0A77;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IBattlePrecisionMatch extends FlexModel<IBattlePrecisionMatch> {
    public static final C0A77 Companion = C0A77.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getActivityId();

    String getActivityName();

    String getBattleAttachedInfo();

    long getDuration();

    String getMatchReason();

    List<IBattlePrecisionMatcher> getMatcherList();

    String getNotDisturbText();

    long getPrecisionMatchId();

    String getRecommendReason();

    String getSignExtra();

    int getSource();

    String getSponsorId();

    long getWaitSeconds();
}
