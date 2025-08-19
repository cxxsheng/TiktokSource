package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2584809xr;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizInviteMessageBridge;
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
public class ILinkMicBizInviteMessageExtensionImpl extends ModelExtensionBase<ILinkMicBizInviteMessageBridge, ILinkMicBizInviteMessage> implements ILinkMicBizInviteMessage, C07WH {
    public Integer bizType;
    public String inviteName;
    public String inviteSubTitle;
    public String inviteTitle;
    public int inviteType;
    public long inviteUid;
    public final IAnchorLinkUser inviteUser;
    public NullableCachedModelProperty<IAnchorLinkUser> inviteUserDelegate;
    public ILinkMicBizExtra linkMicBizExtra;
    public NullableCachedModelProperty<ILinkMicBizExtra> linkMicBizExtraDelegate;
    public final List<IBattleRivalTag> tags;
    public long waitSec;

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizInviteMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizInviteMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizInviteMessage
    public IAnchorLinkUser getInviteUser() {
        return this.inviteUserDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizInviteMessage
    public ILinkMicBizExtra getLinkMicBizExtra() {
        return this.linkMicBizExtraDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizInviteMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizInviteMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizInviteMessage
    public void setLinkMicBizExtra(ILinkMicBizExtra iLinkMicBizExtra) {
        this.linkMicBizExtraDelegate.setValue(iLinkMicBizExtra);
    }

    public ILinkMicBizInviteMessageExtensionImpl() {
        this((ILinkMicBizInviteMessageBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkMicBizInviteMessageBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizInviteMessage
    public Integer getBizType() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBizInviteMessage.Companion.getClass();
        return (Integer) dataNode.get(C2584809xr.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizInviteMessage
    public String getInviteName() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBizInviteMessage.Companion.getClass();
        return (String) dataNode.get(C2584809xr.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizInviteMessage
    public String getInviteSubTitle() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBizInviteMessage.Companion.getClass();
        return (String) dataNode.get(C2584809xr.LJIIIIZZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizInviteMessage
    public String getInviteTitle() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBizInviteMessage.Companion.getClass();
        return (String) dataNode.get(C2584809xr.LJII, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizInviteMessage
    public int getInviteType() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBizInviteMessage.Companion.getClass();
        return ((Integer) dataNode.get(C2584809xr.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizInviteMessage
    public long getInviteUid() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBizInviteMessage.Companion.getClass();
        return ((Long) dataNode.get(C2584809xr.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizInviteMessage
    public List<IBattleRivalTag> getTags() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkMicBizInviteMessage.Companion.getClass();
        return (List) dataNode.get(C2584809xr.LJI, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizInviteMessage
    public long getWaitSec() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBizInviteMessage.Companion.getClass();
        return ((Long) dataNode.get(C2584809xr.LJIIIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizInviteMessage
    public void setBizType(Integer num) {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBizInviteMessage.Companion.getClass();
        dataNode.set(C2584809xr.LIZJ, num);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizInviteMessage
    public void setInviteName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        ILinkMicBizInviteMessage.Companion.getClass();
        dataNode.set(C2584809xr.LJ, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizInviteMessage
    public void setInviteSubTitle(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        ILinkMicBizInviteMessage.Companion.getClass();
        dataNode.set(C2584809xr.LJIIIIZZ, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizInviteMessage
    public void setInviteTitle(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        ILinkMicBizInviteMessage.Companion.getClass();
        dataNode.set(C2584809xr.LJII, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizInviteMessage
    public void setInviteType(int i) {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBizInviteMessage.Companion.getClass();
        dataNode.set(C2584809xr.LIZIZ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizInviteMessage
    public void setInviteUid(long j) {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBizInviteMessage.Companion.getClass();
        dataNode.set(C2584809xr.LIZLLL, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizInviteMessage
    public void setWaitSec(long j) {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBizInviteMessage.Companion.getClass();
        dataNode.set(C2584809xr.LJIIIZ, Long.valueOf(j));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkMicBizInviteMessageExtensionImpl(ILinkMicBizInviteMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ILinkMicBizInviteMessage.Companion.getClass();
        this.inviteUserDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C2584809xr.LJFF, null);
        this.linkMicBizExtraDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C2584809xr.LJIIJ, null);
    }
}
