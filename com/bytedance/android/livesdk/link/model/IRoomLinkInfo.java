package com.bytedance.android.livesdk.link.model;

import X.C267950AVi;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomLinkInfoBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IRoomLinkInfo extends InterfaceC21248217yn<IRoomLinkInfoBase>, IRoomLinkInfoBase {
    public static final C267950AVi Companion = C267950AVi.LIZ;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomLinkInfoBase, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomLinkInfoBase, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    List<ILinkMicBattleScore> getBattleScorePairList();

    ILinkMicBattleSetting getBattleSetting();

    long getChannelId();

    ILinkMicChannelInfo getChannelInfo();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    String getGuestId();
}
