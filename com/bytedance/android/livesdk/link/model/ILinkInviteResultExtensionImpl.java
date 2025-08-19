package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C267510ATq;
import com.bytedance.android.livesdk.link.model.bridge.ILinkInviteResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.IUserVersionInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkInviteResultExtensionImpl extends ModelExtensionBase<ILinkInviteResultBridge, ILinkInviteResult> implements ILinkInviteResult, C07WH {
    public final String battleAttachedInfo;
    public final int bizType;
    public final String eventTrackingInfo;
    public final IRoom inviteeRoom;
    public CachedModelProperty<IRoom> inviteeRoomDelegate;
    public final String linkMicIdStr;
    public final String lynxData;
    public final IMultiChannelInfo multiChannelInfo;
    public NullableCachedModelProperty<IMultiChannelInfo> multiChannelInfoDelegate;
    public final IMultiLiveCoreInfo multiLiveCoreInfo;
    public NullableCachedModelProperty<IMultiLiveCoreInfo> multiLiveCoreInfoDelegate;
    public final IMultiRtcInfoBridge multiRtcInfo;
    public NullableCachedModelProperty<IMultiRtcInfoBridge> multiRtcInfoDelegate;
    public final int pkCheckState;
    public final IPreRtcInfo preRtcInfo;
    public NullableCachedModelProperty<IPreRtcInfo> preRtcInfoDelegate;
    public final String rtcExtInfo;
    public final boolean supportMultiInvite;
    public final int switchPlayMode;
    public final String toast;
    public final int vendor;
    public final IUserVersionInfo versionInfo;
    public CachedModelProperty<IUserVersionInfo> versionInfoDelegate;
    public final IVoteSetting voteSetting;
    public NullableCachedModelProperty<IVoteSetting> voteSettingDelegate;
    public final long waitSec;

    @Override // com.bytedance.android.livesdk.link.model.ILinkInviteResult, com.bytedance.android.livesdk.link.model.bridge.ILinkInviteResultBridge
    public final long getChannelId() {
        return getFlexInstance().getChannelId();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkInviteResult
    public IRoom getInviteeRoom() {
        return this.inviteeRoomDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkInviteResult, com.bytedance.android.livesdk.link.model.bridge.ILinkInviteResultBridge
    public final boolean getInviteeWithAudience() {
        return getFlexInstance().getInviteeWithAudience();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkInviteResult
    public IMultiChannelInfo getMultiChannelInfo() {
        return this.multiChannelInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkInviteResult
    public IMultiLiveCoreInfo getMultiLiveCoreInfo() {
        return this.multiLiveCoreInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkInviteResult
    public IMultiRtcInfoBridge getMultiRtcInfo() {
        return this.multiRtcInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkInviteResult
    public IPreRtcInfo getPreRtcInfo() {
        return this.preRtcInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkInviteResult, com.bytedance.android.livesdk.link.model.bridge.ILinkInviteResultBridge
    public final long getScene() {
        return getFlexInstance().getScene();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkInviteResult
    public IUserVersionInfo getVersionInfo() {
        return this.versionInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkInviteResult
    public IVoteSetting getVoteSetting() {
        return this.voteSettingDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkInviteResultBridge
    public final List<String> get_cannotPkAnchorIds() {
        return getFlexInstance().get_cannotPkAnchorIds();
    }

    public ILinkInviteResultExtensionImpl() {
        this((ILinkInviteResultBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkInviteResultBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkInviteResult
    public String getBattleAttachedInfo() {
        FlexDataNode dataNode = getDataNode();
        ILinkInviteResult.Companion.getClass();
        return (String) dataNode.get(C267510ATq.LJIILL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkInviteResult
    public int getBizType() {
        FlexDataNode dataNode = getDataNode();
        ILinkInviteResult.Companion.getClass();
        return ((Integer) dataNode.get(C267510ATq.LJIILLIIL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkInviteResult
    public String getEventTrackingInfo() {
        FlexDataNode dataNode = getDataNode();
        ILinkInviteResult.Companion.getClass();
        return (String) dataNode.get(C267510ATq.LJIJI, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkInviteResult
    public String getLinkMicIdStr() {
        FlexDataNode dataNode = getDataNode();
        ILinkInviteResult.Companion.getClass();
        return (String) dataNode.get(C267510ATq.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkInviteResult
    public String getLynxData() {
        FlexDataNode dataNode = getDataNode();
        ILinkInviteResult.Companion.getClass();
        return (String) dataNode.get(C267510ATq.LJIJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkInviteResult
    public int getPkCheckState() {
        FlexDataNode dataNode = getDataNode();
        ILinkInviteResult.Companion.getClass();
        return ((Integer) dataNode.get(C267510ATq.LJIIIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkInviteResult
    public String getRtcExtInfo() {
        FlexDataNode dataNode = getDataNode();
        ILinkInviteResult.Companion.getClass();
        return (String) dataNode.get(C267510ATq.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkInviteResult
    public boolean getSupportMultiInvite() {
        FlexDataNode dataNode = getDataNode();
        ILinkInviteResult.Companion.getClass();
        return ((Boolean) dataNode.get(C267510ATq.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkInviteResult
    public int getSwitchPlayMode() {
        FlexDataNode dataNode = getDataNode();
        ILinkInviteResult.Companion.getClass();
        return ((Integer) dataNode.get(C267510ATq.LJIIJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkInviteResult
    public String getToast() {
        FlexDataNode dataNode = getDataNode();
        ILinkInviteResult.Companion.getClass();
        return (String) dataNode.get(C267510ATq.LJIIIIZZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkInviteResult
    public int getVendor() {
        FlexDataNode dataNode = getDataNode();
        ILinkInviteResult.Companion.getClass();
        return ((Integer) dataNode.get(C267510ATq.LJIIL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkInviteResult
    public long getWaitSec() {
        FlexDataNode dataNode = getDataNode();
        ILinkInviteResult.Companion.getClass();
        return ((Long) dataNode.get(C267510ATq.LJ, 0L)).longValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkInviteResultExtensionImpl(ILinkInviteResultBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ILinkInviteResult.Companion.getClass();
        this.multiLiveCoreInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267510ATq.LJFF, null);
        this.multiRtcInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267510ATq.LJI, null);
        this.multiChannelInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267510ATq.LJII, null);
        this.voteSettingDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267510ATq.LJIIJJI, null);
        this.versionInfoDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), C267510ATq.LJIILIIL, null);
        this.preRtcInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267510ATq.LJIILJJIL, null);
        this.inviteeRoomDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), C267510ATq.LJIIZILJ, null);
    }
}
