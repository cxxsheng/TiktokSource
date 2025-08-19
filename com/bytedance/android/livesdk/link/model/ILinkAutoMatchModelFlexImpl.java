package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268210AWi;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel;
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
public class ILinkAutoMatchModelFlexImpl extends FlexModelBase<ILinkAutoMatchModel> implements ILinkAutoMatchModel, C07WH {
    public String battleAttachedInfo;
    public final boolean canHighWay;
    public final IImageModel defaultAvatar;
    public NullableCachedModelProperty<IImageModel> defaultAvatarDelegate;
    public final String defaultContent;
    public final long expectTime;
    public final long matchStrategy;
    public final long maxWaitTime;
    public List<? extends IAutoMatchPreviewUser> previewUserList;
    public final IRoom rivalRoom;
    public NullableCachedModelProperty<IRoom> rivalRoomDelegate;
    public final String rivalUserId;
    public List<? extends ILinkAutoMatchModel.IRivalInfo> rivals;
    public final boolean showNewTips;
    public String signExtra;

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel
    public IImageModel getDefaultAvatar() {
        return this.defaultAvatarDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel, X.InterfaceC20984116xI
    public IRoom getRivalRoom() {
        return this.rivalRoomDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel, X.InterfaceC20984116xI
    public String getBattleAttachedInfo() {
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModel.Companion.getClass();
        return (String) dataNode.get(C268210AWi.LJIIL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel
    public boolean getCanHighWay() {
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModel.Companion.getClass();
        return ((Boolean) dataNode.get(C268210AWi.LJIIIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel
    public String getDefaultContent() {
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModel.Companion.getClass();
        return (String) dataNode.get(C268210AWi.LJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel, X.InterfaceC20984116xI
    public long getExpectTime() {
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModel.Companion.getClass();
        return ((Long) dataNode.get(C268210AWi.LJIIIIZZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel
    public long getMatchStrategy() {
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModel.Companion.getClass();
        return ((Long) dataNode.get(C268210AWi.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel
    public long getMaxWaitTime() {
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModel.Companion.getClass();
        return ((Long) dataNode.get(C268210AWi.LJIIJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel
    public List<IAutoMatchPreviewUser> getPreviewUserList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModel.Companion.getClass();
        return (List) dataNode.get(C268210AWi.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel
    public String getRivalUserId() {
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModel.Companion.getClass();
        Long l = (Long) dataNode.get(C268210AWi.LJIILIIL, null);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel
    public List<ILinkAutoMatchModel.IRivalInfo> getRivals() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModel.Companion.getClass();
        return (List) dataNode.get(C268210AWi.LIZJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel
    public boolean getShowNewTips() {
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModel.Companion.getClass();
        return ((Boolean) dataNode.get(C268210AWi.LJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel
    public String getSignExtra() {
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModel.Companion.getClass();
        return (String) dataNode.get(C268210AWi.LJIIJJI, "");
    }

    public ILinkAutoMatchModelFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkAutoMatchModel.class));
        ILinkAutoMatchModel.Companion.getClass();
        this.rivalRoomDelegate = new NullableCachedModelProperty<>(getDataNode(), C268210AWi.LJFF, null);
        this.defaultAvatarDelegate = new NullableCachedModelProperty<>(getDataNode(), C268210AWi.LJII, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel
    public void setRivals(List<? extends ILinkAutoMatchModel.IRivalInfo> list) {
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModel.Companion.getClass();
        dataNode.set(C268210AWi.LIZJ, list);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel
    public void setBattleAttachedInfo(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModel.Companion.getClass();
        dataNode.set(C268210AWi.LJIIL, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel
    public void setPreviewUserList(List<? extends IAutoMatchPreviewUser> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModel.Companion.getClass();
        dataNode.set(C268210AWi.LIZIZ, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel
    public void setSignExtra(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModel.Companion.getClass();
        dataNode.set(C268210AWi.LJIIJJI, value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkAutoMatchModelFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkAutoMatchModel.Companion.getClass();
        this.rivalRoomDelegate = new NullableCachedModelProperty<>(getDataNode(), C268210AWi.LJFF, null);
        this.defaultAvatarDelegate = new NullableCachedModelProperty<>(getDataNode(), C268210AWi.LJII, null);
        getDataNode().initWith(reader, C268210AWi.LJIILJJIL);
    }
}
