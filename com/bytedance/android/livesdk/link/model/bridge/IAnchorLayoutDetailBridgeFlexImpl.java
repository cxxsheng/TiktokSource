package com.bytedance.android.livesdk.link.model.bridge;

import X.C07WH;
import X.C0AJB;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAnchorLayoutDetailBridgeFlexImpl extends FlexModelBase<IAnchorLayoutDetailBridge> implements IAnchorLayoutDetailBridge, C07WH {
    public long position;

    public IAnchorLayoutDetailBridgeFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAnchorLayoutDetailBridge.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutDetailBridge
    public long getPosition() {
        FlexDataNode dataNode = getDataNode();
        IAnchorLayoutDetailBridge.Companion.getClass();
        return ((Long) dataNode.get(C0AJB.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAnchorLayoutDetailBridgeFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IAnchorLayoutDetailBridge.Companion.getClass();
        dataNode.initWith(reader, C0AJB.LIZJ);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutDetailBridge
    public void setPosition(long j) {
        FlexDataNode dataNode = getDataNode();
        IAnchorLayoutDetailBridge.Companion.getClass();
        dataNode.set(C0AJB.LIZIZ, Long.valueOf(j));
    }
}
