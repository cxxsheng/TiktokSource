package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C2561909uA;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.link.model.ILinkAutoMatchModelMsg;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkAutoMatchModelMsgFlexImpl extends FlexModelBase<ILinkAutoMatchModelMsg> implements ILinkAutoMatchModelMsg, C07WH {
    public String battleAttachedInfo;
    public final boolean canHighWay;
    public final IImageModel defaultAvatar;
    public NullableCachedModelProperty<IImageModel> defaultAvatarDelegate;
    public final String defaultContent;
    public final long expectTime;
    public final long matchType;
    public final long maxWaitTime;
    public List<? extends IAutoMatchPreviewUserMsg> previewUserList;
    public final IRoom rivalRoom;
    public NullableCachedModelProperty<IRoom> rivalRoomDelegate;
    public final String rivalUserId;
    public List<? extends ILinkAutoMatchModelMsg.IRivalInfoMsg> rivals;
    public String signExtra;

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModelMsg
    public IImageModel getDefaultAvatar() {
        return this.defaultAvatarDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModelMsg, X.InterfaceC20984116xI
    public IRoom getRivalRoom() {
        return this.rivalRoomDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModelMsg, X.InterfaceC20984116xI
    public String getBattleAttachedInfo() {
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModelMsg.Companion.getClass();
        return (String) dataNode.get(C2561909uA.LJIIJJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModelMsg
    public boolean getCanHighWay() {
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModelMsg.Companion.getClass();
        return ((Boolean) dataNode.get(C2561909uA.LJIIIIZZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModelMsg
    public String getDefaultContent() {
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModelMsg.Companion.getClass();
        return (String) dataNode.get(C2561909uA.LJFF, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModelMsg, X.InterfaceC20984116xI
    public long getExpectTime() {
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModelMsg.Companion.getClass();
        return ((Long) dataNode.get(C2561909uA.LJII, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModelMsg
    public long getMatchType() {
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModelMsg.Companion.getClass();
        return ((Long) dataNode.get(C2561909uA.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModelMsg
    public long getMaxWaitTime() {
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModelMsg.Companion.getClass();
        return ((Long) dataNode.get(C2561909uA.LJIIIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModelMsg
    public List<IAutoMatchPreviewUserMsg> getPreviewUserList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModelMsg.Companion.getClass();
        return (List) dataNode.get(C2561909uA.LIZJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModelMsg
    public String getRivalUserId() {
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModelMsg.Companion.getClass();
        Long l = (Long) dataNode.get(C2561909uA.LJIIL, null);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModelMsg
    public List<ILinkAutoMatchModelMsg.IRivalInfoMsg> getRivals() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModelMsg.Companion.getClass();
        return (List) dataNode.get(C2561909uA.LIZLLL, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModelMsg
    public String getSignExtra() {
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModelMsg.Companion.getClass();
        return (String) dataNode.get(C2561909uA.LJIIJ, "");
    }

    public ILinkAutoMatchModelMsgFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkAutoMatchModelMsg.class));
        ILinkAutoMatchModelMsg.Companion.getClass();
        this.rivalRoomDelegate = new NullableCachedModelProperty<>(getDataNode(), C2561909uA.LJ, null);
        this.defaultAvatarDelegate = new NullableCachedModelProperty<>(getDataNode(), C2561909uA.LJI, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModelMsg
    public void setRivals(List<? extends ILinkAutoMatchModelMsg.IRivalInfoMsg> list) {
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModelMsg.Companion.getClass();
        dataNode.set(C2561909uA.LIZLLL, list);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModelMsg
    public void setBattleAttachedInfo(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModelMsg.Companion.getClass();
        dataNode.set(C2561909uA.LJIIJJI, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModelMsg
    public void setPreviewUserList(List<? extends IAutoMatchPreviewUserMsg> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModelMsg.Companion.getClass();
        dataNode.set(C2561909uA.LIZJ, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModelMsg
    public void setSignExtra(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModelMsg.Companion.getClass();
        dataNode.set(C2561909uA.LJIIJ, value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkAutoMatchModelMsgFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkAutoMatchModelMsg.Companion.getClass();
        this.rivalRoomDelegate = new NullableCachedModelProperty<>(getDataNode(), C2561909uA.LJ, null);
        this.defaultAvatarDelegate = new NullableCachedModelProperty<>(getDataNode(), C2561909uA.LJI, null);
        getDataNode().initWith(reader, C2561909uA.LJIILIIL);
    }
}
