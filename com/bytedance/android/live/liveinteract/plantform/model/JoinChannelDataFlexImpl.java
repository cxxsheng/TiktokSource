package com.bytedance.android.live.liveinteract.plantform.model;

import X.C07WH;
import X.C265160AKp;
import com.bytedance.android.livesdk.link.model.ILinkerGame;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class JoinChannelDataFlexImpl extends FlexModelBase<JoinChannelData> implements JoinChannelData, C07WH {
    public int applyType;
    public CityEffectData cityEffect;
    public NullableCachedModelProperty<CityEffectData> cityEffectDelegate;
    public ClientUIInfo clientUiInfo;
    public NullableCachedModelProperty<ClientUIInfo> clientUiInfoDelegate;
    public DelegateSettingData delegateSetting;
    public NullableCachedModelProperty<DelegateSettingData> delegateSettingDelegate;
    public Boolean isPaidLinkMic;
    public ILinkerGame linkGameInfo;
    public NullableCachedModelProperty<ILinkerGame> linkGameInfoDelegate;
    public List<? extends IAnchorLinkUserBridge> linkedUsers;
    public String liveCoreSettings;
    public MatchEffectData matchEffect;
    public NullableCachedModelProperty<MatchEffectData> matchEffectDelegate;
    public IMessageBoardInfo msgBoardItem;
    public NullableCachedModelProperty<IMessageBoardInfo> msgBoardItemDelegate;
    public long payCount;
    public String prompt;
    public String promptWithEarphone;
    public String token;
    public long version;

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public CityEffectData getCityEffect() {
        return this.cityEffectDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public ClientUIInfo getClientUiInfo() {
        return this.clientUiInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public DelegateSettingData getDelegateSetting() {
        return this.delegateSettingDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public ILinkerGame getLinkGameInfo() {
        return this.linkGameInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public MatchEffectData getMatchEffect() {
        return this.matchEffectDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public IMessageBoardInfo getMsgBoardItem() {
        return this.msgBoardItemDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public void setCityEffect(CityEffectData cityEffectData) {
        this.cityEffectDelegate.setValue(cityEffectData);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public void setClientUiInfo(ClientUIInfo clientUIInfo) {
        this.clientUiInfoDelegate.setValue(clientUIInfo);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public void setDelegateSetting(DelegateSettingData delegateSettingData) {
        this.delegateSettingDelegate.setValue(delegateSettingData);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public void setLinkGameInfo(ILinkerGame iLinkerGame) {
        this.linkGameInfoDelegate.setValue(iLinkerGame);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public void setMatchEffect(MatchEffectData matchEffectData) {
        this.matchEffectDelegate.setValue(matchEffectData);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public void setMsgBoardItem(IMessageBoardInfo iMessageBoardInfo) {
        this.msgBoardItemDelegate.setValue(iMessageBoardInfo);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public int getApplyType() {
        FlexDataNode dataNode = getDataNode();
        JoinChannelData.Companion.getClass();
        return ((Integer) dataNode.get(C265160AKp.LJII, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public List<IAnchorLinkUserBridge> getLinkedUsers() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        JoinChannelData.Companion.getClass();
        return (List) dataNode.get(C265160AKp.LJI, arrayList);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public String getLiveCoreSettings() {
        FlexDataNode dataNode = getDataNode();
        JoinChannelData.Companion.getClass();
        return (String) dataNode.get(C265160AKp.LJFF, null);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public long getPayCount() {
        FlexDataNode dataNode = getDataNode();
        JoinChannelData.Companion.getClass();
        return ((Long) dataNode.get(C265160AKp.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public String getPrompt() {
        FlexDataNode dataNode = getDataNode();
        JoinChannelData.Companion.getClass();
        return (String) dataNode.get(C265160AKp.LIZIZ, null);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public String getPromptWithEarphone() {
        FlexDataNode dataNode = getDataNode();
        JoinChannelData.Companion.getClass();
        return (String) dataNode.get(C265160AKp.LJIILIIL, null);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public String getToken() {
        FlexDataNode dataNode = getDataNode();
        JoinChannelData.Companion.getClass();
        return (String) dataNode.get(C265160AKp.LIZLLL, null);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public long getVersion() {
        FlexDataNode dataNode = getDataNode();
        JoinChannelData.Companion.getClass();
        return ((Long) dataNode.get(C265160AKp.LJIIIIZZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public Boolean isPaidLinkMic() {
        FlexDataNode dataNode = getDataNode();
        JoinChannelData.Companion.getClass();
        return (Boolean) dataNode.get(C265160AKp.LJIIL, null);
    }

    public JoinChannelDataFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(JoinChannelData.class));
        JoinChannelData.Companion.getClass();
        this.delegateSettingDelegate = new NullableCachedModelProperty<>(getDataNode(), C265160AKp.LIZJ, null);
        this.matchEffectDelegate = new NullableCachedModelProperty<>(getDataNode(), C265160AKp.LJIIIZ, null);
        this.cityEffectDelegate = new NullableCachedModelProperty<>(getDataNode(), C265160AKp.LJIIJ, null);
        this.msgBoardItemDelegate = new NullableCachedModelProperty<>(getDataNode(), C265160AKp.LJIIJJI, null);
        this.linkGameInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C265160AKp.LJIILJJIL, null);
        this.clientUiInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C265160AKp.LJIILL, null);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public void setLinkedUsers(List<? extends IAnchorLinkUserBridge> list) {
        FlexDataNode dataNode = getDataNode();
        JoinChannelData.Companion.getClass();
        dataNode.set(C265160AKp.LJI, list);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public void setLiveCoreSettings(String str) {
        FlexDataNode dataNode = getDataNode();
        JoinChannelData.Companion.getClass();
        dataNode.set(C265160AKp.LJFF, str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public void setPaidLinkMic(Boolean bool) {
        FlexDataNode dataNode = getDataNode();
        JoinChannelData.Companion.getClass();
        dataNode.set(C265160AKp.LJIIL, bool);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public void setPrompt(String str) {
        FlexDataNode dataNode = getDataNode();
        JoinChannelData.Companion.getClass();
        dataNode.set(C265160AKp.LIZIZ, str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public void setPromptWithEarphone(String str) {
        FlexDataNode dataNode = getDataNode();
        JoinChannelData.Companion.getClass();
        dataNode.set(C265160AKp.LJIILIIL, str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public void setToken(String str) {
        FlexDataNode dataNode = getDataNode();
        JoinChannelData.Companion.getClass();
        dataNode.set(C265160AKp.LIZLLL, str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public void setApplyType(int i) {
        FlexDataNode dataNode = getDataNode();
        JoinChannelData.Companion.getClass();
        dataNode.set(C265160AKp.LJII, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public void setPayCount(long j) {
        FlexDataNode dataNode = getDataNode();
        JoinChannelData.Companion.getClass();
        dataNode.set(C265160AKp.LJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData
    public void setVersion(long j) {
        FlexDataNode dataNode = getDataNode();
        JoinChannelData.Companion.getClass();
        dataNode.set(C265160AKp.LJIIIIZZ, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public JoinChannelDataFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        JoinChannelData.Companion.getClass();
        this.delegateSettingDelegate = new NullableCachedModelProperty<>(getDataNode(), C265160AKp.LIZJ, null);
        this.matchEffectDelegate = new NullableCachedModelProperty<>(getDataNode(), C265160AKp.LJIIIZ, null);
        this.cityEffectDelegate = new NullableCachedModelProperty<>(getDataNode(), C265160AKp.LJIIJ, null);
        this.msgBoardItemDelegate = new NullableCachedModelProperty<>(getDataNode(), C265160AKp.LJIIJJI, null);
        this.linkGameInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C265160AKp.LJIILJJIL, null);
        this.clientUiInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C265160AKp.LJIILL, null);
        getDataNode().initWith(reader, C265160AKp.LJIILLIIL);
    }
}
