package com.bytedance.android.live.liveinteract.wrds;

import X.C07WH;
import com.bytedance.android.live.liveinteract.wrds.RoomLinkmicMicDisplayInfo;
import com.bytedance.android.liveinteract.multianchor.model.IMicDress;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class RoomLinkmicMicDisplayInfoFlexImpl extends FlexModelBase<RoomLinkmicMicDisplayInfo> implements RoomLinkmicMicDisplayInfo, C07WH {
    public final Map<Long, IMicDress> _micDressInfo;
    public final Map<String, IMicDress> _micDressOpenInfo;
    public final long roomId;

    public RoomLinkmicMicDisplayInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(RoomLinkmicMicDisplayInfo.class));
    }

    @Override // com.bytedance.android.live.liveinteract.wrds.RoomLinkmicMicDisplayInfo
    public long getRoomId() {
        FlexDataNode dataNode = getDataNode();
        RoomLinkmicMicDisplayInfo.Companion.getClass();
        return ((Long) dataNode.get(RoomLinkmicMicDisplayInfo.Companion.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.wrds.RoomLinkmicMicDisplayInfo
    public Map<Long, IMicDress> get_micDressInfo() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        RoomLinkmicMicDisplayInfo.Companion.getClass();
        return (Map) dataNode.get(RoomLinkmicMicDisplayInfo.Companion.LIZJ, linkedHashMap);
    }

    @Override // com.bytedance.android.live.liveinteract.wrds.RoomLinkmicMicDisplayInfo
    public Map<String, IMicDress> get_micDressOpenInfo() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        RoomLinkmicMicDisplayInfo.Companion.getClass();
        return (Map) dataNode.get(RoomLinkmicMicDisplayInfo.Companion.LIZLLL, linkedHashMap);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomLinkmicMicDisplayInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        RoomLinkmicMicDisplayInfo.Companion.getClass();
        dataNode.initWith(reader, RoomLinkmicMicDisplayInfo.Companion.LJ);
    }
}
