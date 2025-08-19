package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AV6;
import X.C21248617yr;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage;
import com.bytedance.android.livesdk.link.model.bridge.IBattleAuxiliaryMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleAuxiliaryMessageExtensionImpl extends ModelExtensionBase<IBattleAuxiliaryMessageBridge, IBattleAuxiliaryMessage> implements IBattleAuxiliaryMessage, C07WH {
    public final IBattleAuxiliaryMessage.CloseContent closeContent;
    public CachedModelProperty<IBattleAuxiliaryMessage.CloseContent> closeContentDelegate;
    public final IBattleAuxiliaryMessage.InviteContent inviteContent;
    public CachedModelProperty<IBattleAuxiliaryMessage.InviteContent> inviteContentDelegate;
    public final IBattleAuxiliaryMessage.RejectContent rejectContent;
    public CachedModelProperty<IBattleAuxiliaryMessage.RejectContent> rejectContentDelegate;
    public final IBattleAuxiliaryMessage.ReplyContent replyContent;
    public CachedModelProperty<IBattleAuxiliaryMessage.ReplyContent> replyContentDelegate;
    public final IBattleAuxiliaryMessage.SwitchContent switchContent;
    public CachedModelProperty<IBattleAuxiliaryMessage.SwitchContent> switchContentDelegate;
    public final int type;

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage
    public IBattleAuxiliaryMessage.CloseContent getCloseContent() {
        return this.closeContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleAuxiliaryMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage
    public IBattleAuxiliaryMessage.InviteContent getInviteContent() {
        return this.inviteContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage
    public IBattleAuxiliaryMessage.RejectContent getRejectContent() {
        return this.rejectContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage
    public IBattleAuxiliaryMessage.ReplyContent getReplyContent() {
        return this.replyContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage
    public IBattleAuxiliaryMessage.SwitchContent getSwitchContent() {
        return this.switchContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleAuxiliaryMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public IBattleAuxiliaryMessageExtensionImpl() {
        this((IBattleAuxiliaryMessageBridge) ((FlexModel) C21248617yr.LIZLLL(IBattleAuxiliaryMessageBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage
    public int getType() {
        FlexDataNode dataNode = getDataNode();
        IBattleAuxiliaryMessage.Companion.getClass();
        return ((Integer) dataNode.get(C0AV6.LJI, 0)).intValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IBattleAuxiliaryMessageExtensionImpl(IBattleAuxiliaryMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IBattleAuxiliaryMessage.Companion.getClass();
        this.inviteContentDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), C0AV6.LIZIZ, null);
        this.replyContentDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), C0AV6.LIZJ, null);
        this.switchContentDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), C0AV6.LIZLLL, null);
        this.closeContentDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), C0AV6.LJ, null);
        this.rejectContentDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), C0AV6.LJFF, null);
    }
}
