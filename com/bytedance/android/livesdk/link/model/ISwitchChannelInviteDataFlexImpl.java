package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C2491909is;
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
public class ISwitchChannelInviteDataFlexImpl extends FlexModelBase<ISwitchChannelInviteData> implements ISwitchChannelInviteData, C07WH {
    public final boolean isFailure;
    public final Map<String, Boolean> notAllowMap;
    public final String toast;
    public final long waitSec;

    public ISwitchChannelInviteDataFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ISwitchChannelInviteData.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ISwitchChannelInviteData
    public String getToast() {
        FlexDataNode dataNode = getDataNode();
        ISwitchChannelInviteData.Companion.getClass();
        return (String) dataNode.get(C2491909is.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ISwitchChannelInviteData
    public long getWaitSec() {
        FlexDataNode dataNode = getDataNode();
        ISwitchChannelInviteData.Companion.getClass();
        return ((Long) dataNode.get(C2491909is.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ISwitchChannelInviteData
    public boolean isFailure() {
        FlexDataNode dataNode = getDataNode();
        ISwitchChannelInviteData.Companion.getClass();
        return ((Boolean) dataNode.get(C2491909is.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ISwitchChannelInviteData
    public Map<String, Boolean> getNotAllowMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        ISwitchChannelInviteData.Companion.getClass();
        Map map = (Map) dataNode.get(C2491909is.LJ, linkedHashMap);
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
    public ISwitchChannelInviteDataFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ISwitchChannelInviteData.Companion.getClass();
        dataNode.initWith(reader, C2491909is.LJFF);
    }
}
