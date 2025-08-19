package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C2491209il;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ISurvivalInfoFlexImpl extends FlexModelBase<ISurvivalInfo> implements ISurvivalInfo, C07WH {
    public final Map<String, ISurvivalInfoRef$IAnchorInfo> anchorInfoMap;
    public final long stage;

    public ISurvivalInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ISurvivalInfo.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ISurvivalInfo
    public long getStage() {
        FlexDataNode dataNode = getDataNode();
        ISurvivalInfo.Companion.getClass();
        return ((Long) dataNode.get(C2491209il.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ISurvivalInfo
    public Map<String, ISurvivalInfoRef$IAnchorInfo> getAnchorInfoMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        ISurvivalInfo.Companion.getClass();
        Map map = (Map) dataNode.get(C2491209il.LIZJ, linkedHashMap);
        if (map == null) {
            return null;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap2.put(entry.getKey().toString(), entry.getValue());
        }
        return linkedHashMap2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ISurvivalInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ISurvivalInfo.Companion.getClass();
        dataNode.initWith(reader, C2491209il.LIZLLL);
    }
}
