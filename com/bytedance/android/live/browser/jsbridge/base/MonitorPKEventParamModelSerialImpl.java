package com.bytedance.android.live.browser.jsbridge.base;

import X.C07WH;
import X.C21076617Td;
import X.InterfaceC20930216ob;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class MonitorPKEventParamModelSerialImpl extends SerializableObjectBase<InterfaceC20930216ob> implements InterfaceC20930216ob, C07WH {
    public JsonObject eventParams;
    public int eventType;

    @Override // X.InterfaceC20930216ob
    public JsonObject getEventParams() {
        JsonObject jsonObject = new JsonObject();
        FlexDataNode dataNode = getDataNode();
        InterfaceC20930216ob.LJJIII.getClass();
        return (JsonObject) dataNode.get(C21076617Td.LIZJ, jsonObject);
    }

    @Override // X.InterfaceC20930216ob
    public int getEventType() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20930216ob.LJJIII.getClass();
        return ((Integer) dataNode.get(C21076617Td.LIZIZ, 0)).intValue();
    }

    public void setEventParams(JsonObject value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC20930216ob.LJJIII.getClass();
        dataNode.set(C21076617Td.LIZJ, value);
    }

    public void setEventType(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20930216ob.LJJIII.getClass();
        dataNode.set(C21076617Td.LIZIZ, Integer.valueOf(i));
    }
}
