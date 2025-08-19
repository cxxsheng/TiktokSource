package com.bytedance.android.live.liveinteract.multiscene;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ITeamfightRoomBattleContent extends FlexModel<ITeamfightRoomBattleContent> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getAnchorRelationType();

    String getBeginType();

    String getExtra();

    long getIfPeakHour();

    String getIfThemeDefault();

    int getInviteSource();

    IRoomBattleMode getRoomBattleMode();

    Map<Long, IRoomBattleRoomInfo> getRoomInfoMap();

    long getThemeChooserRoomId();
}
