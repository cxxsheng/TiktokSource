package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2464909eW;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IGameRuntimeMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IGameRuntimeMessageExtensionImpl extends ModelExtensionBase<IGameRuntimeMessageBridge, IGameRuntimeMessage> implements IGameRuntimeMessage, C07WH {
    public String appId;
    public Long gameId;
    public Long linkGameId;
    public int runtimeType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IGameRuntimeMessageExtensionImpl(IGameRuntimeMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.IGameRuntimeMessage, com.bytedance.android.livesdk.link.model.bridge.IGameRuntimeMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.IGameRuntimeMessage, com.bytedance.android.livesdk.link.model.bridge.IGameRuntimeMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public IGameRuntimeMessageExtensionImpl() {
        this((IGameRuntimeMessageBridge) ((FlexModel) C21248617yr.LIZLLL(IGameRuntimeMessageBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IGameRuntimeMessage
    public String getAppId() {
        FlexDataNode dataNode = getDataNode();
        IGameRuntimeMessage.Companion.getClass();
        return (String) dataNode.get(C2464909eW.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IGameRuntimeMessage
    public Long getGameId() {
        FlexDataNode dataNode = getDataNode();
        IGameRuntimeMessage.Companion.getClass();
        return (Long) dataNode.get(C2464909eW.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IGameRuntimeMessage
    public Long getLinkGameId() {
        FlexDataNode dataNode = getDataNode();
        IGameRuntimeMessage.Companion.getClass();
        return (Long) dataNode.get(C2464909eW.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IGameRuntimeMessage
    public int getRuntimeType() {
        FlexDataNode dataNode = getDataNode();
        IGameRuntimeMessage.Companion.getClass();
        return ((Integer) dataNode.get(C2464909eW.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IGameRuntimeMessage
    public void setAppId(String str) {
        FlexDataNode dataNode = getDataNode();
        IGameRuntimeMessage.Companion.getClass();
        dataNode.set(C2464909eW.LIZLLL, str);
    }

    @Override // com.bytedance.android.livesdk.link.model.IGameRuntimeMessage
    public void setGameId(Long l) {
        FlexDataNode dataNode = getDataNode();
        IGameRuntimeMessage.Companion.getClass();
        dataNode.set(C2464909eW.LIZJ, l);
    }

    @Override // com.bytedance.android.livesdk.link.model.IGameRuntimeMessage
    public void setLinkGameId(Long l) {
        FlexDataNode dataNode = getDataNode();
        IGameRuntimeMessage.Companion.getClass();
        dataNode.set(C2464909eW.LJ, l);
    }

    @Override // com.bytedance.android.livesdk.link.model.IGameRuntimeMessage
    public void setRuntimeType(int i) {
        FlexDataNode dataNode = getDataNode();
        IGameRuntimeMessage.Companion.getClass();
        dataNode.set(C2464909eW.LIZIZ, Integer.valueOf(i));
    }
}
