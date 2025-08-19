package com.bytedance.android.live.browser.jsbridge.base;

import X.C07WH;
import X.C17TZ;
import X.InterfaceC20927616oB;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class BattleLaunchParamModelSerialImpl extends SerializableObjectBase<InterfaceC20927616oB> implements InterfaceC20927616oB, C07WH {
    public int eventName;
    public JsonObject extra;

    @Override // X.InterfaceC20927616oB
    public int getEventName() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20927616oB.LJIJI.getClass();
        return ((Integer) dataNode.get(C17TZ.LIZIZ, 0)).intValue();
    }

    @Override // X.InterfaceC20927616oB
    public JsonObject getExtra() {
        JsonObject jsonObject = new JsonObject();
        FlexDataNode dataNode = getDataNode();
        InterfaceC20927616oB.LJIJI.getClass();
        return (JsonObject) dataNode.get(C17TZ.LIZJ, jsonObject);
    }

    public void setEventName(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20927616oB.LJIJI.getClass();
        dataNode.set(C17TZ.LIZIZ, Integer.valueOf(i));
    }

    public void setExtra(JsonObject value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC20927616oB.LJIJI.getClass();
        dataNode.set(C17TZ.LIZJ, value);
    }
}
