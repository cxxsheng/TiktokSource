package com.bytedance.android.livesdk.link.model.bridge;

import X.C07WH;
import X.C0AJC;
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
public class IAnchorLayoutInfoBridgeFlexImpl extends FlexModelBase<IAnchorLayoutInfoBridge> implements IAnchorLayoutInfoBridge, C07WH {
    public final boolean isOrientation;
    public final Map<String, IAnchorLayoutDetailBridge> layoutDetails;
    public final int range;
    public final int uiLayout;

    public IAnchorLayoutInfoBridgeFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAnchorLayoutInfoBridge.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutInfoBridge
    public Map<String, IAnchorLayoutDetailBridge> getLayoutDetails() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IAnchorLayoutInfoBridge.Companion.getClass();
        return (Map) dataNode.get(C0AJC.LJ, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutInfoBridge
    public int getRange() {
        FlexDataNode dataNode = getDataNode();
        IAnchorLayoutInfoBridge.Companion.getClass();
        return ((Integer) dataNode.get(C0AJC.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutInfoBridge
    public int getUiLayout() {
        FlexDataNode dataNode = getDataNode();
        IAnchorLayoutInfoBridge.Companion.getClass();
        return ((Integer) dataNode.get(C0AJC.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutInfoBridge
    public boolean isOrientation() {
        FlexDataNode dataNode = getDataNode();
        IAnchorLayoutInfoBridge.Companion.getClass();
        return ((Boolean) dataNode.get(C0AJC.LIZLLL, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAnchorLayoutInfoBridgeFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IAnchorLayoutInfoBridge.Companion.getClass();
        dataNode.initWith(reader, C0AJC.LJFF);
    }
}
