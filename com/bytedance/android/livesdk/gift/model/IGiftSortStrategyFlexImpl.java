package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C2504609kv;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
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
public class IGiftSortStrategyFlexImpl extends FlexModelBase<IGiftSortStrategy> implements IGiftSortStrategy, C07WH {
    public final List<Long> effectedGiftIds;
    public long endTime;
    public Map<String, String> eventTrack;
    public String extra;
    public List<Long> giftIds;
    public String scene;
    public long startTime;
    public final int strategyType;
    public final List<Long> tagIds;
    public final int updateType;

    public IGiftSortStrategyFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGiftSortStrategy.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftSortStrategy
    public List<Long> getEffectedGiftIds() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IGiftSortStrategy.Companion.getClass();
        return (List) dataNode.get(C2504609kv.LJIIIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftSortStrategy
    public long getEndTime() {
        FlexDataNode dataNode = getDataNode();
        IGiftSortStrategy.Companion.getClass();
        return ((Long) dataNode.get(C2504609kv.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftSortStrategy
    public Map<String, String> getEventTrack() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IGiftSortStrategy.Companion.getClass();
        return (Map) dataNode.get(C2504609kv.LJIIJ, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftSortStrategy
    public String getExtra() {
        FlexDataNode dataNode = getDataNode();
        IGiftSortStrategy.Companion.getClass();
        return (String) dataNode.get(C2504609kv.LJI, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftSortStrategy
    public List<Long> getGiftIds() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IGiftSortStrategy.Companion.getClass();
        return (List) dataNode.get(C2504609kv.LIZJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftSortStrategy
    public String getScene() {
        FlexDataNode dataNode = getDataNode();
        IGiftSortStrategy.Companion.getClass();
        return (String) dataNode.get(C2504609kv.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftSortStrategy
    public long getStartTime() {
        FlexDataNode dataNode = getDataNode();
        IGiftSortStrategy.Companion.getClass();
        return ((Long) dataNode.get(C2504609kv.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftSortStrategy
    public int getStrategyType() {
        FlexDataNode dataNode = getDataNode();
        IGiftSortStrategy.Companion.getClass();
        return ((Integer) dataNode.get(C2504609kv.LJII, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftSortStrategy
    public List<Long> getTagIds() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IGiftSortStrategy.Companion.getClass();
        return (List) dataNode.get(C2504609kv.LIZLLL, arrayList);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftSortStrategy
    public int getUpdateType() {
        FlexDataNode dataNode = getDataNode();
        IGiftSortStrategy.Companion.getClass();
        return ((Integer) dataNode.get(C2504609kv.LJIIIIZZ, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGiftSortStrategyFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IGiftSortStrategy.Companion.getClass();
        dataNode.initWith(reader, C2504609kv.LJIIJJI);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftSortStrategy
    public void setEndTime(long j) {
        FlexDataNode dataNode = getDataNode();
        IGiftSortStrategy.Companion.getClass();
        dataNode.set(C2504609kv.LJFF, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftSortStrategy
    public void setEventTrack(Map<String, String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IGiftSortStrategy.Companion.getClass();
        dataNode.set(C2504609kv.LJIIJ, value);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftSortStrategy
    public void setExtra(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IGiftSortStrategy.Companion.getClass();
        dataNode.set(C2504609kv.LJI, value);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftSortStrategy
    public void setGiftIds(List<Long> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IGiftSortStrategy.Companion.getClass();
        dataNode.set(C2504609kv.LIZJ, value);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftSortStrategy
    public void setScene(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IGiftSortStrategy.Companion.getClass();
        dataNode.set(C2504609kv.LIZIZ, value);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftSortStrategy
    public void setStartTime(long j) {
        FlexDataNode dataNode = getDataNode();
        IGiftSortStrategy.Companion.getClass();
        dataNode.set(C2504609kv.LJ, Long.valueOf(j));
    }
}
