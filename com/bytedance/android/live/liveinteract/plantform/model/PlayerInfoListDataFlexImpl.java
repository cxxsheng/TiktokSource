package com.bytedance.android.live.liveinteract.plantform.model;

import X.C07WH;
import X.C265540AMb;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class PlayerInfoListDataFlexImpl extends FlexModelBase<PlayerInfoListData> implements PlayerInfoListData, C07WH {
    public List<? extends ILinkPlayerInfoBridge> aiGuests;
    public List<? extends ILinkPlayerInfoBridge> friends;
    public boolean hasMore;
    public boolean hasPreApply;
    public List<? extends LinkmicPositionItem> lockedPositions;
    public String nextCursor;
    public long now;
    public List<? extends ILinkPlayerInfoBridge> playerInfo;
    public boolean showPaidLinkGuide;
    public int sortStrategy;
    public long totalCount;

    public PlayerInfoListDataFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(PlayerInfoListData.class));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData
    public List<ILinkPlayerInfoBridge> getAiGuests() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        PlayerInfoListData.Companion.getClass();
        return (List) dataNode.get(C265540AMb.LIZLLL, arrayList);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData
    public List<ILinkPlayerInfoBridge> getFriends() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        PlayerInfoListData.Companion.getClass();
        return (List) dataNode.get(C265540AMb.LIZJ, arrayList);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData
    public boolean getHasMore() {
        FlexDataNode dataNode = getDataNode();
        PlayerInfoListData.Companion.getClass();
        return ((Boolean) dataNode.get(C265540AMb.LJFF, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData
    public boolean getHasPreApply() {
        FlexDataNode dataNode = getDataNode();
        PlayerInfoListData.Companion.getClass();
        return ((Boolean) dataNode.get(C265540AMb.LJIIJJI, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData
    public List<LinkmicPositionItem> getLockedPositions() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        PlayerInfoListData.Companion.getClass();
        return (List) dataNode.get(C265540AMb.LJ, arrayList);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData
    public String getNextCursor() {
        FlexDataNode dataNode = getDataNode();
        PlayerInfoListData.Companion.getClass();
        return (String) dataNode.get(C265540AMb.LJII, null);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData
    public long getNow() {
        FlexDataNode dataNode = getDataNode();
        PlayerInfoListData.Companion.getClass();
        return ((Long) dataNode.get(C265540AMb.LJIIIIZZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData
    public List<ILinkPlayerInfoBridge> getPlayerInfo() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        PlayerInfoListData.Companion.getClass();
        return (List) dataNode.get(C265540AMb.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData
    public boolean getShowPaidLinkGuide() {
        FlexDataNode dataNode = getDataNode();
        PlayerInfoListData.Companion.getClass();
        return ((Boolean) dataNode.get(C265540AMb.LJIIJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData
    public int getSortStrategy() {
        FlexDataNode dataNode = getDataNode();
        PlayerInfoListData.Companion.getClass();
        return ((Integer) dataNode.get(C265540AMb.LJIIIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData
    public long getTotalCount() {
        FlexDataNode dataNode = getDataNode();
        PlayerInfoListData.Companion.getClass();
        return ((Long) dataNode.get(C265540AMb.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData
    public void setAiGuests(List<? extends ILinkPlayerInfoBridge> list) {
        FlexDataNode dataNode = getDataNode();
        PlayerInfoListData.Companion.getClass();
        dataNode.set(C265540AMb.LIZLLL, list);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData
    public void setFriends(List<? extends ILinkPlayerInfoBridge> list) {
        FlexDataNode dataNode = getDataNode();
        PlayerInfoListData.Companion.getClass();
        dataNode.set(C265540AMb.LIZJ, list);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData
    public void setLockedPositions(List<? extends LinkmicPositionItem> list) {
        FlexDataNode dataNode = getDataNode();
        PlayerInfoListData.Companion.getClass();
        dataNode.set(C265540AMb.LJ, list);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData
    public void setNextCursor(String str) {
        FlexDataNode dataNode = getDataNode();
        PlayerInfoListData.Companion.getClass();
        dataNode.set(C265540AMb.LJII, str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData
    public void setPlayerInfo(List<? extends ILinkPlayerInfoBridge> list) {
        FlexDataNode dataNode = getDataNode();
        PlayerInfoListData.Companion.getClass();
        dataNode.set(C265540AMb.LIZIZ, list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlayerInfoListDataFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        PlayerInfoListData.Companion.getClass();
        dataNode.initWith(reader, C265540AMb.LJIIL);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData
    public void setHasMore(boolean z) {
        FlexDataNode dataNode = getDataNode();
        PlayerInfoListData.Companion.getClass();
        dataNode.set(C265540AMb.LJFF, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData
    public void setHasPreApply(boolean z) {
        FlexDataNode dataNode = getDataNode();
        PlayerInfoListData.Companion.getClass();
        dataNode.set(C265540AMb.LJIIJJI, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData
    public void setNow(long j) {
        FlexDataNode dataNode = getDataNode();
        PlayerInfoListData.Companion.getClass();
        dataNode.set(C265540AMb.LJIIIIZZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData
    public void setShowPaidLinkGuide(boolean z) {
        FlexDataNode dataNode = getDataNode();
        PlayerInfoListData.Companion.getClass();
        dataNode.set(C265540AMb.LJIIJ, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData
    public void setSortStrategy(int i) {
        FlexDataNode dataNode = getDataNode();
        PlayerInfoListData.Companion.getClass();
        dataNode.set(C265540AMb.LJIIIZ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData
    public void setTotalCount(long j) {
        FlexDataNode dataNode = getDataNode();
        PlayerInfoListData.Companion.getClass();
        dataNode.set(C265540AMb.LJI, Long.valueOf(j));
    }
}
