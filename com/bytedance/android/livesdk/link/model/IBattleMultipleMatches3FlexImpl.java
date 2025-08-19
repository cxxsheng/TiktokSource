package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C2495609jT;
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
public class IBattleMultipleMatches3FlexImpl extends FlexModelBase<IBattleMultipleMatches3> implements IBattleMultipleMatches3, C07WH {
    public final boolean end;
    public final Map<String, IBattleMultipleMatchesUserInfo> userInfoMap;

    public IBattleMultipleMatches3FlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleMultipleMatches3.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMultipleMatches3
    public boolean getEnd() {
        FlexDataNode dataNode = getDataNode();
        IBattleMultipleMatches3.Companion.getClass();
        return ((Boolean) dataNode.get(C2495609jT.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMultipleMatches3
    public Map<String, IBattleMultipleMatchesUserInfo> getUserInfoMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IBattleMultipleMatches3.Companion.getClass();
        Map map = (Map) dataNode.get(C2495609jT.LIZJ, linkedHashMap);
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
    public IBattleMultipleMatches3FlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleMultipleMatches3.Companion.getClass();
        dataNode.initWith(reader, C2495609jT.LIZLLL);
    }
}
