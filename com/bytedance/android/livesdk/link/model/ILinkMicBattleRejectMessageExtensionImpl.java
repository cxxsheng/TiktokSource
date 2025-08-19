package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2465609ed;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleRejectMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkMicBattleRejectMessageExtensionImpl extends ModelExtensionBase<ILinkMicBattleRejectMessageBridge, ILinkMicBattleRejectMessage> implements ILinkMicBattleRejectMessage, C07WH {
    public final long battleId;
    public final long channelId;
    public final int inviteType;
    public final String prompt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkMicBattleRejectMessageExtensionImpl(ILinkMicBattleRejectMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleRejectMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleRejectMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleRejectMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleRejectMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public ILinkMicBattleRejectMessageExtensionImpl() {
        this((ILinkMicBattleRejectMessageBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkMicBattleRejectMessageBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleRejectMessage
    public long getBattleId() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleRejectMessage.Companion.getClass();
        return ((Long) dataNode.get(C2465609ed.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleRejectMessage
    public long getChannelId() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleRejectMessage.Companion.getClass();
        return ((Long) dataNode.get(C2465609ed.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleRejectMessage
    public int getInviteType() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleRejectMessage.Companion.getClass();
        return ((Integer) dataNode.get(C2465609ed.LJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleRejectMessage
    public String getPrompt() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleRejectMessage.Companion.getClass();
        return (String) dataNode.get(C2465609ed.LIZJ, "");
    }
}
