package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C267550ATu;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.IUserVersionInfo;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkerInviteContentExtensionImpl extends ModelExtensionBase<ILinkerInviteContentBridge, ILinkerInviteContent> implements ILinkerInviteContent, C07WH {
    public final IAnchorLinkUser appliedUser;
    public NullableCachedModelProperty<IAnchorLinkUser> appliedUserDelegate;
    public final String battleAttachedInfoStr;
    public final int bizType;
    public final String clientAttachedInfoStr;
    public final long curInviteNum;
    public final String eventTrackingInfo;
    public final ILinkMicInfo fromLinkMicInfo;
    public NullableCachedModelProperty<ILinkMicInfo> fromLinkMicInfoDelegate;
    public final long fromRoomId;
    public final String gameAppId;
    public final String inviteRejectTemporaryText;
    public final IAnchorLinkUser inviteUser;
    public NullableCachedModelProperty<IAnchorLinkUser> inviteUserDelegate;
    public final IUserVersionInfo inviterVersionInfo;
    public CachedModelProperty<IUserVersionInfo> inviterVersionInfoDelegate;
    public final IMultiChannelInfo multiChannelInfo;
    public CachedModelProperty<IMultiChannelInfo> multiChannelInfoDelegate;
    public final IMultiLiveCoreInfo multiLiveCoreInfo;
    public NullableCachedModelProperty<IMultiLiveCoreInfo> multiLiveCoreInfoDelegate;
    public final int multiPkMode;
    public final IMultiRtcInfoBridge multiRtcInfo;
    public NullableCachedModelProperty<IMultiRtcInfoBridge> multiRtcInfoDelegate;
    public final String peerDesc;
    public IPreRtcInfo preRtcInfo;
    public NullableCachedModelProperty<IPreRtcInfo> preRtcInfoDelegate;
    public final boolean supportMultiInvite;
    public final boolean supportMultiPkTeamMode;
    public final List<IBattleRivalTag> tags;
    public final long toJoinChannelId;
    public final String toLinkMicIdStr;
    public final long toRoomId;
    public final String toRtcExtInfo;
    public final long waitSec;

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public IAnchorLinkUser getAppliedUser() {
        return this.appliedUserDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public ILinkMicInfo getFromLinkMicInfo() {
        return this.fromLinkMicInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent, com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    public final int getInviteSource() {
        return getFlexInstance().getInviteSource();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public IAnchorLinkUser getInviteUser() {
        return this.inviteUserDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent, com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    public final List<IAnchorLinkUserBridge> getInviteeFollowUsers() {
        return getFlexInstance().getInviteeFollowUsers();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent, com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    public final List<IAnchorLinkUserBridge> getInviterUsers() {
        return getFlexInstance().getInviterUsers();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public IUserVersionInfo getInviterVersionInfo() {
        return this.inviterVersionInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent, com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    public final boolean getInviterWithAudience() {
        return getFlexInstance().getInviterWithAudience();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public IMultiChannelInfo getMultiChannelInfo() {
        return this.multiChannelInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public IMultiLiveCoreInfo getMultiLiveCoreInfo() {
        return this.multiLiveCoreInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public IMultiRtcInfoBridge getMultiRtcInfo() {
        return this.multiRtcInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public IPreRtcInfo getPreRtcInfo() {
        return this.preRtcInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    public final String get_fromUid() {
        return getFlexInstance().get_fromUid();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    public final String get_secFromUid() {
        return getFlexInstance().get_secFromUid();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public void setPreRtcInfo(IPreRtcInfo iPreRtcInfo) {
        this.preRtcInfoDelegate.setValue(iPreRtcInfo);
    }

    public ILinkerInviteContentExtensionImpl() {
        this((ILinkerInviteContentBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkerInviteContentBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public String getBattleAttachedInfoStr() {
        FlexDataNode dataNode = getDataNode();
        ILinkerInviteContent.Companion.getClass();
        return (String) dataNode.get(C267550ATu.LJJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public int getBizType() {
        FlexDataNode dataNode = getDataNode();
        ILinkerInviteContent.Companion.getClass();
        return ((Integer) dataNode.get(C267550ATu.LJJI, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public String getClientAttachedInfoStr() {
        FlexDataNode dataNode = getDataNode();
        ILinkerInviteContent.Companion.getClass();
        return (String) dataNode.get(C267550ATu.LJIIL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public long getCurInviteNum() {
        FlexDataNode dataNode = getDataNode();
        ILinkerInviteContent.Companion.getClass();
        return ((Long) dataNode.get(C267550ATu.LJII, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public String getEventTrackingInfo() {
        FlexDataNode dataNode = getDataNode();
        ILinkerInviteContent.Companion.getClass();
        return (String) dataNode.get(C267550ATu.LJJII, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public long getFromRoomId() {
        FlexDataNode dataNode = getDataNode();
        ILinkerInviteContent.Companion.getClass();
        return ((Long) dataNode.get(C267550ATu.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public String getGameAppId() {
        FlexDataNode dataNode = getDataNode();
        ILinkerInviteContent.Companion.getClass();
        return (String) dataNode.get(C267550ATu.LJIJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public String getInviteRejectTemporaryText() {
        FlexDataNode dataNode = getDataNode();
        ILinkerInviteContent.Companion.getClass();
        return (String) dataNode.get(C267550ATu.LJIJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public int getMultiPkMode() {
        FlexDataNode dataNode = getDataNode();
        ILinkerInviteContent.Companion.getClass();
        return ((Integer) dataNode.get(C267550ATu.LJIIZILJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public String getPeerDesc() {
        FlexDataNode dataNode = getDataNode();
        ILinkerInviteContent.Companion.getClass();
        return (String) dataNode.get(C267550ATu.LJJIFFI, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public boolean getSupportMultiInvite() {
        FlexDataNode dataNode = getDataNode();
        ILinkerInviteContent.Companion.getClass();
        return ((Boolean) dataNode.get(C267550ATu.LJI, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public boolean getSupportMultiPkTeamMode() {
        FlexDataNode dataNode = getDataNode();
        ILinkerInviteContent.Companion.getClass();
        return ((Boolean) dataNode.get(C267550ATu.LJIILLIIL, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public List<IBattleRivalTag> getTags() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkerInviteContent.Companion.getClass();
        return (List) dataNode.get(C267550ATu.LJIILJJIL, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public long getToJoinChannelId() {
        FlexDataNode dataNode = getDataNode();
        ILinkerInviteContent.Companion.getClass();
        return ((Long) dataNode.get(C267550ATu.LJIL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public String getToLinkMicIdStr() {
        FlexDataNode dataNode = getDataNode();
        ILinkerInviteContent.Companion.getClass();
        return (String) dataNode.get(C267550ATu.LJIIIIZZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public long getToRoomId() {
        FlexDataNode dataNode = getDataNode();
        ILinkerInviteContent.Companion.getClass();
        return ((Long) dataNode.get(C267550ATu.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public String getToRtcExtInfo() {
        FlexDataNode dataNode = getDataNode();
        ILinkerInviteContent.Companion.getClass();
        return (String) dataNode.get(C267550ATu.LJIIJJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInviteContent
    public long getWaitSec() {
        FlexDataNode dataNode = getDataNode();
        ILinkerInviteContent.Companion.getClass();
        return ((Long) dataNode.get(C267550ATu.LJIILL, 0L)).longValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkerInviteContentExtensionImpl(ILinkerInviteContentBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ILinkerInviteContent.Companion.getClass();
        this.multiChannelInfoDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), C267550ATu.LIZLLL, null);
        this.fromLinkMicInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267550ATu.LJ, null);
        this.appliedUserDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267550ATu.LJFF, null);
        this.multiRtcInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267550ATu.LJIIIZ, null);
        this.multiLiveCoreInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267550ATu.LJIIJ, null);
        this.inviteUserDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267550ATu.LJIILIIL, null);
        this.inviterVersionInfoDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), C267550ATu.LJIJJ, null);
        this.preRtcInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267550ATu.LJIJJLI, null);
    }
}
