package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0A6L;
import X.C21248617yr;
import com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge;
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
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkerEnterContentExtensionImpl extends ModelExtensionBase<ILinkerEnterContentBridge, ILinkerEnterContent> implements ILinkerEnterContent, C07WH {
    public final boolean battleDisplayEntrance;
    public final ILinkIconConfig linkIconConfig;
    public NullableCachedModelProperty<ILinkIconConfig> linkIconConfigDelegate;
    public final ILinkmicUIConfig uiConfig;
    public NullableCachedModelProperty<ILinkmicUIConfig> uiConfigDelegate;

    @Override // com.bytedance.android.livesdk.link.model.ILinkerEnterContent, com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public final int getApplyType() {
        return getFlexInstance().getApplyType();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public final ICityEffect getCityEffect() {
        return getFlexInstance().getCityEffect();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public final ClientUIInfo getClientUiInfo() {
        return getFlexInstance().getClientUiInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerEnterContent
    public ILinkIconConfig getLinkIconConfig() {
        return this.linkIconConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerEnterContent, com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public final List<IAnchorLinkUserBridge> getLinkUsers() {
        return getFlexInstance().getLinkUsers();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerEnterContent, com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public final Map<Long, IRoomLinkerContentBridge> getLinkerContentMap() {
        return getFlexInstance().getLinkerContentMap();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public final IMatchEffect getMatchEffect() {
        return getFlexInstance().getMatchEffect();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public final IMessageBoardInfo getMessageBoardInfo() {
        return getFlexInstance().getMessageBoardInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public final List<IAnchorLinkUserBridge> getPreOnlineUsers() {
        return getFlexInstance().getPreOnlineUsers();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerEnterContent
    public ILinkmicUIConfig getUiConfig() {
        return this.uiConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public final String getUserIdString() {
        return getFlexInstance().getUserIdString();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerEnterContent, com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public final long getVersion() {
        return getFlexInstance().getVersion();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerEnterContent, com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public final void setApplyType(int i) {
        getFlexInstance().setApplyType(i);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public final void setCityEffect(ICityEffect value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getFlexInstance().setCityEffect(value);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerEnterContent, com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public final void setLinkUsers(List<? extends IAnchorLinkUserBridge> list) {
        getFlexInstance().setLinkUsers(list);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerEnterContent, com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public final void setLinkerContentMap(Map<Long, ? extends IRoomLinkerContentBridge> map) {
        getFlexInstance().setLinkerContentMap(map);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public final void setMatchEffect(IMatchEffect value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getFlexInstance().setMatchEffect(value);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public final void setMessageBoardInfo(IMessageBoardInfo iMessageBoardInfo) {
        getFlexInstance().setMessageBoardInfo(iMessageBoardInfo);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public final void setPreOnlineUsers(List<? extends IAnchorLinkUserBridge> list) {
        getFlexInstance().setPreOnlineUsers(list);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public final void setUserIdString(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getFlexInstance().setUserIdString(value);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerEnterContent, com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public final void setVersion(long j) {
        getFlexInstance().setVersion(j);
    }

    public ILinkerEnterContentExtensionImpl() {
        this((ILinkerEnterContentBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkerEnterContentBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerEnterContent
    public boolean getBattleDisplayEntrance() {
        FlexDataNode dataNode = getDataNode();
        ILinkerEnterContent.Companion.getClass();
        return ((Boolean) dataNode.get(C0A6L.LIZLLL, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkerEnterContentExtensionImpl(ILinkerEnterContentBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ILinkerEnterContent.Companion.getClass();
        this.linkIconConfigDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0A6L.LIZIZ, null);
        this.uiConfigDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0A6L.LIZJ, null);
    }
}
