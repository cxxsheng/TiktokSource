package com.bytedance.android.live.browser.jsbridge.base;

import X.C07WH;
import X.C21076717Te;
import X.InterfaceC20910616lR;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class TrackPKEventParamModelSerialImpl extends SerializableObjectBase<InterfaceC20910616lR> implements InterfaceC20910616lR, C07WH {
    public String eventKey;
    public JsonObject extra;

    @Override // X.InterfaceC20910616lR
    public String getEventKey() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20910616lR.LJJIJL.getClass();
        return (String) dataNode.get(C21076717Te.LIZIZ, "");
    }

    @Override // X.InterfaceC20910616lR
    public JsonObject getExtra() {
        JsonObject jsonObject = new JsonObject();
        FlexDataNode dataNode = getDataNode();
        InterfaceC20910616lR.LJJIJL.getClass();
        return (JsonObject) dataNode.get(C21076717Te.LIZJ, jsonObject);
    }

    public void setEventKey(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC20910616lR.LJJIJL.getClass();
        dataNode.set(C21076717Te.LIZIZ, value);
    }

    public void setExtra(JsonObject value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC20910616lR.LJJIJL.getClass();
        dataNode.set(C21076717Te.LIZJ, value);
    }
}
