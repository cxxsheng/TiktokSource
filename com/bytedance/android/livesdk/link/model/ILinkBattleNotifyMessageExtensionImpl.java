package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2464609eT;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.ILinkBattleNotifyMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkBattleNotifyMessageExtensionImpl extends ModelExtensionBase<ILinkBattleNotifyMessageBridge, ILinkBattleNotifyMessage> implements ILinkBattleNotifyMessage, C07WH {
    public final String content;
    public final long continueSeconds;
    public final int notifyType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkBattleNotifyMessageExtensionImpl(ILinkBattleNotifyMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkBattleNotifyMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkBattleNotifyMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkBattleNotifyMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkBattleNotifyMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public ILinkBattleNotifyMessageExtensionImpl() {
        this((ILinkBattleNotifyMessageBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkBattleNotifyMessageBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkBattleNotifyMessage
    public String getContent() {
        FlexDataNode dataNode = getDataNode();
        ILinkBattleNotifyMessage.Companion.getClass();
        return (String) dataNode.get(C2464609eT.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkBattleNotifyMessage
    public long getContinueSeconds() {
        FlexDataNode dataNode = getDataNode();
        ILinkBattleNotifyMessage.Companion.getClass();
        return ((Long) dataNode.get(C2464609eT.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkBattleNotifyMessage
    public int getNotifyType() {
        FlexDataNode dataNode = getDataNode();
        ILinkBattleNotifyMessage.Companion.getClass();
        return ((Integer) dataNode.get(C2464609eT.LIZJ, 0)).intValue();
    }
}
