package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2509609lj;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAnchorLinkmicBackstageInviteMessageExtensionImpl extends ModelExtensionBase<IAnchorLinkmicBackstageInviteMessageBridge, IAnchorLinkmicBackstageInviteMessage> implements IAnchorLinkmicBackstageInviteMessage, C07WH {
    public ICommonMessageData commonData;
    public NullableCachedModelProperty<ICommonMessageData> commonDataDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicBackstageInviteMessage, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge
    public final int getBizType() {
        return getFlexInstance().getBizType();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicBackstageInviteMessage, X.InterfaceC1638720sdX
    public ICommonMessageData getCommonData() {
        return this.commonDataDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicBackstageInviteMessage, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge, X.InterfaceC21052617Jx
    public final int getInviteSource() {
        return getFlexInstance().getInviteSource();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicBackstageInviteMessage, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge, X.InterfaceC21052617Jx
    public final int getInviteType() {
        return getFlexInstance().getInviteType();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicBackstageInviteMessage, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge, X.InterfaceC21052617Jx
    public final int getMatchType() {
        return getFlexInstance().getMatchType();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicBackstageInviteMessage, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge, X.InterfaceC21052617Jx
    public final int getScene() {
        return getFlexInstance().getScene();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicBackstageInviteMessage, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge
    public final String getToRevInviteeFollowedUserIds() {
        return getFlexInstance().getToRevInviteeFollowedUserIds();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicBackstageInviteMessage, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge, X.InterfaceC21052617Jx
    public final String getToRevUid() {
        return getFlexInstance().getToRevUid();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicBackstageInviteMessage, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge, X.InterfaceC21052617Jx
    public final String getToRoomId() {
        return getFlexInstance().getToRoomId();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicBackstageInviteMessage
    public void setCommonData(ICommonMessageData iCommonMessageData) {
        this.commonDataDelegate.setValue(iCommonMessageData);
    }

    public IAnchorLinkmicBackstageInviteMessageExtensionImpl() {
        this((IAnchorLinkmicBackstageInviteMessageBridge) ((FlexModel) C21248617yr.LIZLLL(IAnchorLinkmicBackstageInviteMessageBridge.class)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IAnchorLinkmicBackstageInviteMessageExtensionImpl(IAnchorLinkmicBackstageInviteMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IAnchorLinkmicBackstageInviteMessage.Companion.getClass();
        this.commonDataDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C2509609lj.LIZIZ, null);
    }
}
