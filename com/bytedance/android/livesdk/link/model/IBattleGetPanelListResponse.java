package com.bytedance.android.livesdk.link.model;

import X.C268040AVr;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleGetPanelListResponse extends FlexModel<IBattleGetPanelListResponse> {
    public static final C268040AVr Companion = C268040AVr.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IBattleGetPanelAutoMatchInfo getAutoMatchInfo();

    List<String> getCannotPkAnchorIds();

    String getCustomEntranceTag();

    List<IBattlePanel> getList();

    int getPkCheckState();

    int getSelectTabType();

    boolean getSelfDataSwitch();

    List<IPanelTab> getTabList();

    void setCustomEntranceTag(String str);

    void setSelectTabType(int i);

    void setTabList(List<? extends IPanelTab> list);
}
