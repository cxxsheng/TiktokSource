package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C2508009lT;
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
public class IBattleEffectInfoFlexImpl extends FlexModelBase<IBattleEffectInfo> implements IBattleEffectInfo, C07WH {
    public final Map<String, IAnchorEffect> anchorEffectMap;

    public IBattleEffectInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleEffectInfo.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleEffectInfo
    public Map<String, IAnchorEffect> getAnchorEffectMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IBattleEffectInfo.Companion.getClass();
        Map map = (Map) dataNode.get(C2508009lT.LIZIZ, linkedHashMap);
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
    public IBattleEffectInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleEffectInfo.Companion.getClass();
        dataNode.initWith(reader, C2508009lT.LIZJ);
    }
}
