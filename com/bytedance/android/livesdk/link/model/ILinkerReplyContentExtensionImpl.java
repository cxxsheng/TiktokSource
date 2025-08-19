package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C267530ATs;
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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkerReplyContentExtensionImpl extends ModelExtensionBase<com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerReplyContent, ILinkerReplyContent> implements ILinkerReplyContent, C07WH {
    public final String battleAttachedInfoStr;
    public final String battleConfigSettingStr;
    public final boolean bizJoinChannel;
    public final int bizType;
    public final String clientAttachedInfoStr;
    public final String eventTrackingInfo;
    public final ILinkMicInfo fromLinkmicInfo;
    public NullableCachedModelProperty<ILinkMicInfo> fromLinkmicInfoDelegate;
    public final long fromRoomId;
    public final String fromUid;
    public final String kickedUsersniqueId;
    public final IAnchorLayoutInfo layoutInfo;
    public CachedModelProperty<IAnchorLayoutInfo> layoutInfoDelegate;
    public final long linkType;
    public List<? extends IAnchorLinkUser> linkUsers;
    public final Map<Long, IRoomLinkerContent> linkerContentMap;
    public final ILinkerSetting linkerSetting;
    public NullableCachedModelProperty<ILinkerSetting> linkerSettingDelegate;
    public final long matchType;
    public final IMultiChannelInfo multiChannelInfo;
    public NullableCachedModelProperty<IMultiChannelInfo> multiChannelInfoDelegate;
    public final IMultiLiveCoreInfo multiLiveCoreInfo;
    public NullableCachedModelProperty<IMultiLiveCoreInfo> multiLiveCoreInfoDelegate;
    public final int multiPkMode;
    public final IMultiRtcInfoBridge multiRtcInfo;
    public NullableCachedModelProperty<IMultiRtcInfoBridge> multiRtcInfoDelegate;
    public IPreRtcInfo preRtcInfo;
    public NullableCachedModelProperty<IPreRtcInfo> preRtcInfoDelegate;
    public final long replyStatus;
    public final IUserVersionInfo replyVersionInfo;
    public CachedModelProperty<IUserVersionInfo> replyVersionInfoDelegate;
    public final int switchToScene;
    public final int toBizType;
    public final ILinkMicInfo toLinkmicInfo;
    public NullableCachedModelProperty<ILinkMicInfo> toLinkmicInfoDelegate;
    public final String toUid;
    public final String toast;
    public final long version;

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public ILinkMicInfo getFromLinkmicInfo() {
        return this.fromLinkmicInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public IAnchorLayoutInfo getLayoutInfo() {
        return this.layoutInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public ILinkerSetting getLinkerSetting() {
        return this.linkerSettingDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public IMultiChannelInfo getMultiChannelInfo() {
        return this.multiChannelInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public IMultiLiveCoreInfo getMultiLiveCoreInfo() {
        return this.multiLiveCoreInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public IMultiRtcInfoBridge getMultiRtcInfo() {
        return this.multiRtcInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public IPreRtcInfo getPreRtcInfo() {
        return this.preRtcInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public IUserVersionInfo getReplyVersionInfo() {
        return this.replyVersionInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public ILinkMicInfo getToLinkmicInfo() {
        return this.toLinkmicInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public void setPreRtcInfo(IPreRtcInfo iPreRtcInfo) {
        this.preRtcInfoDelegate.setValue(iPreRtcInfo);
    }

    public ILinkerReplyContentExtensionImpl() {
        this((com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerReplyContent) ((FlexModel) C21248617yr.LIZLLL(com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerReplyContent.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public String getBattleAttachedInfoStr() {
        FlexDataNode dataNode = getDataNode();
        ILinkerReplyContent.Companion.getClass();
        return (String) dataNode.get(C267530ATs.LJJI, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public String getBattleConfigSettingStr() {
        FlexDataNode dataNode = getDataNode();
        ILinkerReplyContent.Companion.getClass();
        return (String) dataNode.get(C267530ATs.LJIILL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public boolean getBizJoinChannel() {
        FlexDataNode dataNode = getDataNode();
        ILinkerReplyContent.Companion.getClass();
        return ((Boolean) dataNode.get(C267530ATs.LJII, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public int getBizType() {
        FlexDataNode dataNode = getDataNode();
        ILinkerReplyContent.Companion.getClass();
        return ((Integer) dataNode.get(C267530ATs.LJJII, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public String getClientAttachedInfoStr() {
        FlexDataNode dataNode = getDataNode();
        ILinkerReplyContent.Companion.getClass();
        return (String) dataNode.get(C267530ATs.LJIJJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public String getEventTrackingInfo() {
        FlexDataNode dataNode = getDataNode();
        ILinkerReplyContent.Companion.getClass();
        return (String) dataNode.get(C267530ATs.LJJIII, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public long getFromRoomId() {
        FlexDataNode dataNode = getDataNode();
        ILinkerReplyContent.Companion.getClass();
        return ((Long) dataNode.get(C267530ATs.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public String getFromUid() {
        FlexDataNode dataNode = getDataNode();
        ILinkerReplyContent.Companion.getClass();
        Long l = (Long) dataNode.get(C267530ATs.LJJIIJ, null);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public String getKickedUsersniqueId() {
        FlexDataNode dataNode = getDataNode();
        ILinkerReplyContent.Companion.getClass();
        return (String) dataNode.get(C267530ATs.LJIILIIL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public long getLinkType() {
        FlexDataNode dataNode = getDataNode();
        ILinkerReplyContent.Companion.getClass();
        return ((Long) dataNode.get(C267530ATs.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public List<IAnchorLinkUser> getLinkUsers() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkerReplyContent.Companion.getClass();
        return (List) dataNode.get(C267530ATs.LJIJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public Map<Long, IRoomLinkerContent> getLinkerContentMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        ILinkerReplyContent.Companion.getClass();
        return (Map) dataNode.get(C267530ATs.LJIIJJI, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public long getMatchType() {
        FlexDataNode dataNode = getDataNode();
        ILinkerReplyContent.Companion.getClass();
        return ((Long) dataNode.get(C267530ATs.LJIIL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public int getMultiPkMode() {
        FlexDataNode dataNode = getDataNode();
        ILinkerReplyContent.Companion.getClass();
        return ((Integer) dataNode.get(C267530ATs.LJIIIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public long getReplyStatus() {
        FlexDataNode dataNode = getDataNode();
        ILinkerReplyContent.Companion.getClass();
        return ((Long) dataNode.get(C267530ATs.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public int getSwitchToScene() {
        FlexDataNode dataNode = getDataNode();
        ILinkerReplyContent.Companion.getClass();
        return ((Integer) dataNode.get(C267530ATs.LJIILJJIL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public int getToBizType() {
        FlexDataNode dataNode = getDataNode();
        ILinkerReplyContent.Companion.getClass();
        return ((Integer) dataNode.get(C267530ATs.LJJIFFI, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public String getToUid() {
        FlexDataNode dataNode = getDataNode();
        ILinkerReplyContent.Companion.getClass();
        Long l = (Long) dataNode.get(C267530ATs.LJJIIJZLJL, null);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public String getToast() {
        FlexDataNode dataNode = getDataNode();
        ILinkerReplyContent.Companion.getClass();
        return (String) dataNode.get(C267530ATs.LJIIJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public long getVersion() {
        FlexDataNode dataNode = getDataNode();
        ILinkerReplyContent.Companion.getClass();
        return ((Long) dataNode.get(C267530ATs.LJIJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerReplyContent
    public void setLinkUsers(List<? extends IAnchorLinkUser> list) {
        FlexDataNode dataNode = getDataNode();
        ILinkerReplyContent.Companion.getClass();
        dataNode.set(C267530ATs.LJIJ, list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkerReplyContentExtensionImpl(com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerReplyContent flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ILinkerReplyContent.Companion.getClass();
        this.fromLinkmicInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267530ATs.LIZJ, null);
        this.toLinkmicInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267530ATs.LIZLLL, null);
        this.linkerSettingDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267530ATs.LJI, null);
        this.multiChannelInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267530ATs.LJIIIIZZ, null);
        this.replyVersionInfoDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), C267530ATs.LJIILLIIL, null);
        this.layoutInfoDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), C267530ATs.LJIIZILJ, null);
        this.multiRtcInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267530ATs.LJIJJLI, null);
        this.multiLiveCoreInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267530ATs.LJIL, null);
        this.preRtcInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267530ATs.LJJ, null);
    }
}
