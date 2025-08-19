package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult;
import com.bytedance.android.livesdk.link.model.ILinkerGame;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ICityEffect;
import com.bytedance.android.livesdkapi.depend.model.live.linker.IMatchEffect;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IJoinChannelResultExtensionImpl extends ModelExtensionBase<IJoinChannelResultBridge, IJoinChannelResult> implements IJoinChannelResult, C07WH {
    public int applyType;
    public ICityEffect cityEffect;
    public NullableCachedModelProperty<ICityEffect> cityEffectDelegate;
    public ClientUIInfo clientUiInfo;
    public NullableCachedModelProperty<ClientUIInfo> clientUiInfoDelegate;
    public DelegateSetting delegateSetting;
    public NullableCachedModelProperty<DelegateSetting> delegateSettingDelegate;
    public ILinkerGame linkGameInfo;
    public NullableCachedModelProperty<ILinkerGame> linkGameInfoDelegate;
    public List<? extends IAnchorLinkUserBridge> linkedUsers;
    public final Map<Long, IRoomLinkerContentBridge> linkerContentMap;
    public String liveCoreSettings;
    public IMatchEffect matchEffect;
    public NullableCachedModelProperty<IMatchEffect> matchEffectDelegate;
    public boolean paidLinkmic;
    public long payCount;
    public String prompt;
    public String promptWithEarphone;
    public long version;

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult
    public ICityEffect getCityEffect() {
        return this.cityEffectDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge
    public final ClientUIInfo getClientUIInfo() {
        return getFlexInstance().getClientUIInfo();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult
    public ClientUIInfo getClientUiInfo() {
        return this.clientUiInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult
    public DelegateSetting getDelegateSetting() {
        return this.delegateSettingDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge
    public final ICityEffect getICityEffect() {
        return getFlexInstance().getICityEffect();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge
    public final IMatchEffect getIMatchEffect() {
        return getFlexInstance().getIMatchEffect();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult
    public ILinkerGame getLinkGameInfo() {
        return this.linkGameInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult
    public IMatchEffect getMatchEffect() {
        return this.matchEffectDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult, com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge, X.C0CA8
    public final String getToken() {
        return getFlexInstance().getToken();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge
    public final boolean isPaidLinkmic() {
        return getFlexInstance().isPaidLinkmic();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult
    public void setCityEffect(ICityEffect iCityEffect) {
        this.cityEffectDelegate.setValue(iCityEffect);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult
    public void setClientUiInfo(ClientUIInfo clientUIInfo) {
        this.clientUiInfoDelegate.setValue(clientUIInfo);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult
    public void setDelegateSetting(DelegateSetting delegateSetting) {
        this.delegateSettingDelegate.setValue(delegateSetting);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult
    public void setLinkGameInfo(ILinkerGame iLinkerGame) {
        this.linkGameInfoDelegate.setValue(iLinkerGame);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult
    public void setMatchEffect(IMatchEffect iMatchEffect) {
        this.matchEffectDelegate.setValue(iMatchEffect);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult, com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge
    public final void setToken(String str) {
        getFlexInstance().setToken(str);
    }

    public IJoinChannelResultExtensionImpl() {
        this((IJoinChannelResultBridge) ((FlexModel) C21248617yr.LIZLLL(IJoinChannelResultBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult, com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge
    public int getApplyType() {
        FlexDataNode dataNode = getDataNode();
        IJoinChannelResult.Companion.getClass();
        return ((Integer) dataNode.get(IJoinChannelResult.Companion.LJIIIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult, com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge
    public List<IAnchorLinkUserBridge> getLinkedUsers() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IJoinChannelResult.Companion.getClass();
        return (List) dataNode.get(IJoinChannelResult.Companion.LJI, arrayList);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult
    public Map<Long, IRoomLinkerContentBridge> getLinkerContentMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IJoinChannelResult.Companion.getClass();
        return (Map) dataNode.get(IJoinChannelResult.Companion.LJIILIIL, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult
    public String getLiveCoreSettings() {
        FlexDataNode dataNode = getDataNode();
        IJoinChannelResult.Companion.getClass();
        return (String) dataNode.get(IJoinChannelResult.Companion.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult
    public boolean getPaidLinkmic() {
        FlexDataNode dataNode = getDataNode();
        IJoinChannelResult.Companion.getClass();
        return ((Boolean) dataNode.get(IJoinChannelResult.Companion.LJIIJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult
    public long getPayCount() {
        FlexDataNode dataNode = getDataNode();
        IJoinChannelResult.Companion.getClass();
        return ((Long) dataNode.get(IJoinChannelResult.Companion.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult
    public String getPrompt() {
        FlexDataNode dataNode = getDataNode();
        IJoinChannelResult.Companion.getClass();
        return (String) dataNode.get(IJoinChannelResult.Companion.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult
    public String getPromptWithEarphone() {
        FlexDataNode dataNode = getDataNode();
        IJoinChannelResult.Companion.getClass();
        return (String) dataNode.get(IJoinChannelResult.Companion.LJIIJJI, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult, com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge
    public long getVersion() {
        FlexDataNode dataNode = getDataNode();
        IJoinChannelResult.Companion.getClass();
        return ((Long) dataNode.get(IJoinChannelResult.Companion.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult, com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge
    public void setLinkedUsers(List<? extends IAnchorLinkUserBridge> list) {
        FlexDataNode dataNode = getDataNode();
        IJoinChannelResult.Companion.getClass();
        dataNode.set(IJoinChannelResult.Companion.LJI, list);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult
    public void setLiveCoreSettings(String str) {
        FlexDataNode dataNode = getDataNode();
        IJoinChannelResult.Companion.getClass();
        dataNode.set(IJoinChannelResult.Companion.LJ, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult
    public void setPrompt(String str) {
        FlexDataNode dataNode = getDataNode();
        IJoinChannelResult.Companion.getClass();
        dataNode.set(IJoinChannelResult.Companion.LIZIZ, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult
    public void setPromptWithEarphone(String str) {
        FlexDataNode dataNode = getDataNode();
        IJoinChannelResult.Companion.getClass();
        dataNode.set(IJoinChannelResult.Companion.LJIIJJI, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult
    public void setApplyType(int i) {
        FlexDataNode dataNode = getDataNode();
        IJoinChannelResult.Companion.getClass();
        dataNode.set(IJoinChannelResult.Companion.LJIIIZ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult
    public void setPaidLinkmic(boolean z) {
        FlexDataNode dataNode = getDataNode();
        IJoinChannelResult.Companion.getClass();
        dataNode.set(IJoinChannelResult.Companion.LJIIJ, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult
    public void setPayCount(long j) {
        FlexDataNode dataNode = getDataNode();
        IJoinChannelResult.Companion.getClass();
        dataNode.set(IJoinChannelResult.Companion.LIZLLL, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult
    public void setVersion(long j) {
        FlexDataNode dataNode = getDataNode();
        IJoinChannelResult.Companion.getClass();
        dataNode.set(IJoinChannelResult.Companion.LJFF, Long.valueOf(j));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IJoinChannelResultExtensionImpl(IJoinChannelResultBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IJoinChannelResult.Companion.getClass();
        this.delegateSettingDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), IJoinChannelResult.Companion.LIZJ, null);
        this.matchEffectDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), IJoinChannelResult.Companion.LJII, null);
        this.cityEffectDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), IJoinChannelResult.Companion.LJIIIIZZ, null);
        this.linkGameInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), IJoinChannelResult.Companion.LJIIL, null);
        this.clientUiInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), IJoinChannelResult.Companion.LJIILJJIL, null);
    }
}
