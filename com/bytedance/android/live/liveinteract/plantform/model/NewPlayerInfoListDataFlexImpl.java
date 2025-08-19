package com.bytedance.android.live.liveinteract.plantform.model;

import X.C07WH;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class NewPlayerInfoListDataFlexImpl extends FlexModelBase<NewPlayerInfoListData> implements NewPlayerInfoListData, C07WH {
    public ClientUIInfo clientUiInfo;
    public NullableCachedModelProperty<ClientUIInfo> clientUiInfoDelegate;
    public boolean hasMore;
    public final ILinkerBaseInfo linkerBaseInfo;
    public NullableCachedModelProperty<ILinkerBaseInfo> linkerBaseInfoDelegate;
    public Map<Long, ? extends IRoomLinkerContentBridge> linkerContentMap;
    public List<? extends LinkmicPositionItem> lockedPositions;
    public List<? extends IAnchorLinkUserBridge> mPlayerInfo;
    public List<? extends LinkmicPositionItem> positions;
    public List<? extends IAnchorLinkUserBridge> preOnlineList;
    public long totalCount;
    public final long version;

    @Override // com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData
    public ClientUIInfo getClientUiInfo() {
        return this.clientUiInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData
    public ILinkerBaseInfo getLinkerBaseInfo() {
        return this.linkerBaseInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData
    public void setClientUiInfo(ClientUIInfo clientUIInfo) {
        this.clientUiInfoDelegate.setValue(clientUIInfo);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData
    public boolean getHasMore() {
        FlexDataNode dataNode = getDataNode();
        NewPlayerInfoListData.Companion.getClass();
        return ((Boolean) dataNode.get(NewPlayerInfoListData.Companion.LIZLLL, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData
    public Map<Long, IRoomLinkerContentBridge> getLinkerContentMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        NewPlayerInfoListData.Companion.getClass();
        return (Map) dataNode.get(NewPlayerInfoListData.Companion.LJII, linkedHashMap);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData
    public List<LinkmicPositionItem> getLockedPositions() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        NewPlayerInfoListData.Companion.getClass();
        return (List) dataNode.get(NewPlayerInfoListData.Companion.LIZJ, arrayList);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData
    public List<IAnchorLinkUserBridge> getMPlayerInfo() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        NewPlayerInfoListData.Companion.getClass();
        return (List) dataNode.get(NewPlayerInfoListData.Companion.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData
    public List<LinkmicPositionItem> getPositions() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        NewPlayerInfoListData.Companion.getClass();
        return (List) dataNode.get(NewPlayerInfoListData.Companion.LJI, arrayList);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData
    public List<IAnchorLinkUserBridge> getPreOnlineList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        NewPlayerInfoListData.Companion.getClass();
        return (List) dataNode.get(NewPlayerInfoListData.Companion.LJFF, arrayList);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData
    public long getTotalCount() {
        FlexDataNode dataNode = getDataNode();
        NewPlayerInfoListData.Companion.getClass();
        return ((Long) dataNode.get(NewPlayerInfoListData.Companion.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData
    public long getVersion() {
        FlexDataNode dataNode = getDataNode();
        NewPlayerInfoListData.Companion.getClass();
        return ((Long) dataNode.get(NewPlayerInfoListData.Companion.LJIIIZ, 0L)).longValue();
    }

    public NewPlayerInfoListDataFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(NewPlayerInfoListData.class));
        NewPlayerInfoListData.Companion.getClass();
        this.linkerBaseInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), NewPlayerInfoListData.Companion.LJIIIIZZ, null);
        this.clientUiInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), NewPlayerInfoListData.Companion.LJIIJ, null);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData
    public void setLinkerContentMap(Map<Long, ? extends IRoomLinkerContentBridge> map) {
        FlexDataNode dataNode = getDataNode();
        NewPlayerInfoListData.Companion.getClass();
        dataNode.set(NewPlayerInfoListData.Companion.LJII, map);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData
    public void setLockedPositions(List<? extends LinkmicPositionItem> list) {
        FlexDataNode dataNode = getDataNode();
        NewPlayerInfoListData.Companion.getClass();
        dataNode.set(NewPlayerInfoListData.Companion.LIZJ, list);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData
    public void setMPlayerInfo(List<? extends IAnchorLinkUserBridge> list) {
        FlexDataNode dataNode = getDataNode();
        NewPlayerInfoListData.Companion.getClass();
        dataNode.set(NewPlayerInfoListData.Companion.LIZIZ, list);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData
    public void setPositions(List<? extends LinkmicPositionItem> list) {
        FlexDataNode dataNode = getDataNode();
        NewPlayerInfoListData.Companion.getClass();
        dataNode.set(NewPlayerInfoListData.Companion.LJI, list);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData
    public void setPreOnlineList(List<? extends IAnchorLinkUserBridge> list) {
        FlexDataNode dataNode = getDataNode();
        NewPlayerInfoListData.Companion.getClass();
        dataNode.set(NewPlayerInfoListData.Companion.LJFF, list);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData
    public void setHasMore(boolean z) {
        FlexDataNode dataNode = getDataNode();
        NewPlayerInfoListData.Companion.getClass();
        dataNode.set(NewPlayerInfoListData.Companion.LIZLLL, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData
    public void setTotalCount(long j) {
        FlexDataNode dataNode = getDataNode();
        NewPlayerInfoListData.Companion.getClass();
        dataNode.set(NewPlayerInfoListData.Companion.LJ, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewPlayerInfoListDataFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        NewPlayerInfoListData.Companion.getClass();
        this.linkerBaseInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), NewPlayerInfoListData.Companion.LJIIIIZZ, null);
        this.clientUiInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), NewPlayerInfoListData.Companion.LJIIJ, null);
        getDataNode().initWith(reader, NewPlayerInfoListData.Companion.LJIIJJI);
    }
}
