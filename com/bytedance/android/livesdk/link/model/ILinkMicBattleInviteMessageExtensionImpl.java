package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AWS;
import X.C21248617yr;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleInviteMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkMicBattleInviteMessageExtensionImpl extends ModelExtensionBase<ILinkMicBattleInviteMessageBridge, ILinkMicBattleInviteMessage> implements ILinkMicBattleInviteMessage, C07WH {
    public final IBattleConfigSetting battleConfigSetting;
    public NullableCachedModelProperty<IBattleConfigSetting> battleConfigSettingDelegate;
    public final long battleId;
    public final long channelId;
    public final String clientAttachedInfoStr;
    public final long durationTime;
    public final String eventTrackingInfo;
    public final String inviteTitle;
    public final int inviteType;
    public final int multiPkMode;
    public final String prompts;

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage
    public IBattleConfigSetting getBattleConfigSetting() {
        return this.battleConfigSettingDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleInviteMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleInviteMessageBridge
    public final String get_inviteUid() {
        return getFlexInstance().get_inviteUid();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleInviteMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public ILinkMicBattleInviteMessageExtensionImpl() {
        this((ILinkMicBattleInviteMessageBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkMicBattleInviteMessageBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage
    public long getBattleId() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleInviteMessage.Companion.getClass();
        return ((Long) dataNode.get(C0AWS.LJIIIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage
    public long getChannelId() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleInviteMessage.Companion.getClass();
        return ((Long) dataNode.get(C0AWS.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage
    public String getClientAttachedInfoStr() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleInviteMessage.Companion.getClass();
        return (String) dataNode.get(C0AWS.LJFF, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage
    public long getDurationTime() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleInviteMessage.Companion.getClass();
        return ((Long) dataNode.get(C0AWS.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage
    public String getEventTrackingInfo() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleInviteMessage.Companion.getClass();
        return (String) dataNode.get(C0AWS.LJIIJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage
    public String getInviteTitle() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleInviteMessage.Companion.getClass();
        return (String) dataNode.get(C0AWS.LJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage
    public int getInviteType() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleInviteMessage.Companion.getClass();
        return ((Integer) dataNode.get(C0AWS.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage
    public int getMultiPkMode() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleInviteMessage.Companion.getClass();
        return ((Integer) dataNode.get(C0AWS.LJII, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage
    public String getPrompts() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleInviteMessage.Companion.getClass();
        return (String) dataNode.get(C0AWS.LJIIIIZZ, "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkMicBattleInviteMessageExtensionImpl(ILinkMicBattleInviteMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ILinkMicBattleInviteMessage.Companion.getClass();
        this.battleConfigSettingDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0AWS.LIZLLL, null);
    }
}
