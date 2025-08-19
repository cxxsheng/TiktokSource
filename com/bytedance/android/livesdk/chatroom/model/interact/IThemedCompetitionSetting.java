package com.bytedance.android.livesdk.chatroom.model.interact;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IThemedCompetitionSetting extends FlexModel<IThemedCompetitionSetting> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    boolean getCanEditScore();

    String getCustomTheme();

    List<Long> getJudgesAwemeIdList();

    List<String> getJudgesOpenIdList();

    long getMaxJudgesCount();

    long getMaxScore();

    long getMaxWinCount();

    int getSelectionType();

    List<String> getServerThemeList();

    String getTheme();

    int getThemeType();

    long getWinCount();

    void setSelectionType(int i);
}
