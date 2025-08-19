package com.bytedance.android.livesdk.link.model;

import X.C0C01;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface ILinkerDetail extends FlexModel<ILinkerDetail> {
    public static final C0C01 Companion = new Object() { // from class: X.0C01
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    boolean getAnchorAcceptAudiencePreApply();

    int getAnchorManualUiLayout();

    String getClientUiInfo();

    long getEnlargeGuestTurnOnSource();

    List<Long> getFeatureList();

    boolean getForbidApplyFromOther();

    String getFunctionType2();

    String getInitSource();

    int getIntegrationAnchorEnableAudienceLinkmic();

    int getKtvExhibitMode();

    String getKtvLyricMode();

    int getLayoutConfigVersion();

    Map<String, String> getPlayModeDetail();

    List<Long> getPlayModes();

    int getUiLayout();

    boolean isFlexibleTeamFight();

    boolean isTeamFightShowing();

    void setAnchorAcceptAudiencePreApply(boolean z);

    void setAnchorManualUiLayout(int i);

    void setClientUiInfo(String str);

    void setFlexibleTeamFight(boolean z);

    void setIntegrationAnchorEnableAudienceLinkmic(int i);

    void setPlayModes(List<Long> list);

    void setTeamFightShowing(boolean z);

    void setUiLayout(int i);
}
