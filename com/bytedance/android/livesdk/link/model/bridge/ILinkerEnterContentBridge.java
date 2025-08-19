package com.bytedance.android.livesdk.link.model.bridge;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ICityEffect;
import com.bytedance.android.livesdkapi.depend.model.live.linker.IMatchEffect;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkerEnterContentBridge extends FlexModel<ILinkerEnterContentBridge> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ int getApplyType();

    ICityEffect getCityEffect();

    ClientUIInfo getClientUiInfo();

    /* synthetic */ List<IAnchorLinkUserBridge> getLinkUsers();

    /* synthetic */ Map<Long, IRoomLinkerContentBridge> getLinkerContentMap();

    IMatchEffect getMatchEffect();

    IMessageBoardInfo getMessageBoardInfo();

    List<IAnchorLinkUserBridge> getPreOnlineUsers();

    String getUserIdString();

    /* synthetic */ long getVersion();

    /* synthetic */ void setApplyType(int i);

    void setCityEffect(ICityEffect iCityEffect);

    /* synthetic */ void setLinkUsers(List<? extends IAnchorLinkUserBridge> list);

    /* synthetic */ void setLinkerContentMap(Map<Long, ? extends IRoomLinkerContentBridge> map);

    void setMatchEffect(IMatchEffect iMatchEffect);

    void setMessageBoardInfo(IMessageBoardInfo iMessageBoardInfo);

    void setPreOnlineUsers(List<? extends IAnchorLinkUserBridge> list);

    void setUserIdString(String str);

    /* synthetic */ void setVersion(long j);
}
