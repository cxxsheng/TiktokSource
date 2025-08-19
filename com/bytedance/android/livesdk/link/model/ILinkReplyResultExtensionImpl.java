package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C267500ATp;
import com.bytedance.android.livesdk.link.model.bridge.ILinkReplyResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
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
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkReplyResultExtensionImpl extends ModelExtensionBase<ILinkReplyResultBridge, ILinkReplyResult> implements ILinkReplyResult, C07WH {
    public final String accessKey;
    public final boolean bizJoinChannel;
    public final int bizType;
    public final long curMaxInviteNum;
    public final String eventTrackingInfo;
    public final IUserVersionInfo inviterVersionInfo;
    public CachedModelProperty<IUserVersionInfo> inviterVersionInfoDelegate;
    public final IAnchorLayoutInfo layoutInfo;
    public CachedModelProperty<IAnchorLayoutInfo> layoutInfoDelegate;
    public List<? extends IAnchorLinkUser> linkUsers;
    public final String lynxData;
    public final IMultiLiveCoreInfo multiLiveCoreInfo;
    public NullableCachedModelProperty<IMultiLiveCoreInfo> multiLiveCoreInfoDelegate;
    public final IMultiRtcInfoBridge multiRtcInfo;
    public NullableCachedModelProperty<IMultiRtcInfoBridge> multiRtcInfoDelegate;
    public IPreRtcInfo preRtcInfo;
    public NullableCachedModelProperty<IPreRtcInfo> preRtcInfoDelegate;
    public final int switchToScene;
    public final int toBizType;
    public final long version;

    @Override // com.bytedance.android.livesdk.link.model.ILinkReplyResult
    public IUserVersionInfo getInviterVersionInfo() {
        return this.inviterVersionInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkReplyResult
    public IAnchorLayoutInfo getLayoutInfo() {
        return this.layoutInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkReplyResultBridge
    public final long getLinkMicId() {
        return getFlexInstance().getLinkMicId();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkReplyResultBridge
    public final String getLinkMicIdStr() {
        return getFlexInstance().getLinkMicIdStr();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkReplyResultBridge
    public final Map<Long, IRoomLinkerContentBridge> getLinkerContentMap() {
        return getFlexInstance().getLinkerContentMap();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkReplyResultBridge
    public final IMultiChannelInfoBridge getMultiChannelInfo() {
        return getFlexInstance().getMultiChannelInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkReplyResult
    public IMultiLiveCoreInfo getMultiLiveCoreInfo() {
        return this.multiLiveCoreInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkReplyResult
    public IMultiRtcInfoBridge getMultiRtcInfo() {
        return this.multiRtcInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkReplyResult
    public IPreRtcInfo getPreRtcInfo() {
        return this.preRtcInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkReplyResultBridge
    public final String getRtcExtInfo() {
        return getFlexInstance().getRtcExtInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkReplyResult
    public void setPreRtcInfo(IPreRtcInfo iPreRtcInfo) {
        this.preRtcInfoDelegate.setValue(iPreRtcInfo);
    }

    public ILinkReplyResultExtensionImpl() {
        this((ILinkReplyResultBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkReplyResultBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkReplyResult
    public String getAccessKey() {
        FlexDataNode dataNode = getDataNode();
        ILinkReplyResult.Companion.getClass();
        return (String) dataNode.get(C267500ATp.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkReplyResult
    public boolean getBizJoinChannel() {
        FlexDataNode dataNode = getDataNode();
        ILinkReplyResult.Companion.getClass();
        return ((Boolean) dataNode.get(C267500ATp.LJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkReplyResult
    public int getBizType() {
        FlexDataNode dataNode = getDataNode();
        ILinkReplyResult.Companion.getClass();
        return ((Integer) dataNode.get(C267500ATp.LJIILIIL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkReplyResult
    public long getCurMaxInviteNum() {
        FlexDataNode dataNode = getDataNode();
        ILinkReplyResult.Companion.getClass();
        return ((Long) dataNode.get(C267500ATp.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkReplyResult
    public String getEventTrackingInfo() {
        FlexDataNode dataNode = getDataNode();
        ILinkReplyResult.Companion.getClass();
        return (String) dataNode.get(C267500ATp.LJIILL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkReplyResult
    public List<IAnchorLinkUser> getLinkUsers() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkReplyResult.Companion.getClass();
        return (List) dataNode.get(C267500ATp.LJFF, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkReplyResult
    public String getLynxData() {
        FlexDataNode dataNode = getDataNode();
        ILinkReplyResult.Companion.getClass();
        return (String) dataNode.get(C267500ATp.LJIILJJIL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkReplyResult
    public int getSwitchToScene() {
        FlexDataNode dataNode = getDataNode();
        ILinkReplyResult.Companion.getClass();
        return ((Integer) dataNode.get(C267500ATp.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkReplyResult
    public int getToBizType() {
        FlexDataNode dataNode = getDataNode();
        ILinkReplyResult.Companion.getClass();
        return ((Integer) dataNode.get(C267500ATp.LJIIL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkReplyResult
    public long getVersion() {
        FlexDataNode dataNode = getDataNode();
        ILinkReplyResult.Companion.getClass();
        return ((Long) dataNode.get(C267500ATp.LJIIJJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkReplyResult
    public void setLinkUsers(List<? extends IAnchorLinkUser> list) {
        FlexDataNode dataNode = getDataNode();
        ILinkReplyResult.Companion.getClass();
        dataNode.set(C267500ATp.LJFF, list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkReplyResultExtensionImpl(ILinkReplyResultBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ILinkReplyResult.Companion.getClass();
        this.layoutInfoDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), C267500ATp.LJI, null);
        this.multiRtcInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267500ATp.LJII, null);
        this.multiLiveCoreInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267500ATp.LJIIIIZZ, null);
        this.preRtcInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267500ATp.LJIIIZ, null);
        this.inviterVersionInfoDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), C267500ATp.LJIIJ, null);
    }
}
