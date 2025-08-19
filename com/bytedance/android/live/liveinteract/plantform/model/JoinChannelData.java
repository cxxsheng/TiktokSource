package com.bytedance.android.live.liveinteract.plantform.model;

import X.C265160AKp;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.ILinkerGame;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface JoinChannelData extends FlexModel<JoinChannelData> {
    public static final C265160AKp Companion = C265160AKp.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getApplyType();

    CityEffectData getCityEffect();

    ClientUIInfo getClientUiInfo();

    DelegateSettingData getDelegateSetting();

    ILinkerGame getLinkGameInfo();

    List<IAnchorLinkUserBridge> getLinkedUsers();

    String getLiveCoreSettings();

    MatchEffectData getMatchEffect();

    IMessageBoardInfo getMsgBoardItem();

    long getPayCount();

    String getPrompt();

    String getPromptWithEarphone();

    String getToken();

    long getVersion();

    Boolean isPaidLinkMic();

    void setApplyType(int i);

    void setCityEffect(CityEffectData cityEffectData);

    void setClientUiInfo(ClientUIInfo clientUIInfo);

    void setDelegateSetting(DelegateSettingData delegateSettingData);

    void setLinkGameInfo(ILinkerGame iLinkerGame);

    void setLinkedUsers(List<? extends IAnchorLinkUserBridge> list);

    void setLiveCoreSettings(String str);

    void setMatchEffect(MatchEffectData matchEffectData);

    void setMsgBoardItem(IMessageBoardInfo iMessageBoardInfo);

    void setPaidLinkMic(Boolean bool);

    void setPayCount(long j);

    void setPrompt(String str);

    void setPromptWithEarphone(String str);

    void setToken(String str);

    void setVersion(long j);
}
