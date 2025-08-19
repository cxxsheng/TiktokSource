package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C1641220shZ;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public class SendTogetherInfoFlexImpl extends FlexModelBase<SendTogetherInfo> implements SendTogetherInfo, C07WH {
    public final long endTime;
    public final String id;
    public final long startTime;

    public SendTogetherInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(SendTogetherInfo.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.SendTogetherInfo
    public long getEndTime() {
        FlexDataNode dataNode = getDataNode();
        SendTogetherInfo.Companion.getClass();
        return ((Long) dataNode.get(C1641220shZ.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.SendTogetherInfo
    public String getId() {
        FlexDataNode dataNode = getDataNode();
        SendTogetherInfo.Companion.getClass();
        return (String) dataNode.get(C1641220shZ.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.SendTogetherInfo
    public long getStartTime() {
        FlexDataNode dataNode = getDataNode();
        SendTogetherInfo.Companion.getClass();
        return ((Long) dataNode.get(C1641220shZ.LIZJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SendTogetherInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        SendTogetherInfo.Companion.getClass();
        dataNode.initWith(reader, C1641220shZ.LJ);
    }
}
