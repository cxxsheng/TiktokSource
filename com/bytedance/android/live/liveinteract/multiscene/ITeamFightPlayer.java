package com.bytedance.android.live.liveinteract.multiscene;

import X.C0APR;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ITeamFightPlayer extends FlexModel<ITeamFightPlayer> {
    public static final C0APR Companion = new Object() { // from class: X.0APR
    };

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface ITeamFightContributors extends FlexModel<ITeamFightContributors> {
        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        boolean contains(String str);

        List<String> getUserIds();

        List<Long> getUserIdsFlex();
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    ITeamFightContributors getContributorsFlex();

    ILinkMicQuickInteract getQuickInteract();

    int getRole();

    long getScoreFlex();

    String getScoreFuzzyFlex();

    String getScoreStrFlex();

    long getServerTeamId();

    String getUserIdString();

    boolean isDressUpdated();

    boolean isGrownDowngrade();

    boolean isGrownUpgrade();

    void setDressUpdated(boolean z);

    void setGrownDowngrade(boolean z);

    void setGrownUpgrade(boolean z);

    void setQuickInteract(ILinkMicQuickInteract iLinkMicQuickInteract);

    void setRole(int i);

    void setScoreFlex(long j);

    void setServerTeamId(long j);

    void setUserIdString(String str);
}
