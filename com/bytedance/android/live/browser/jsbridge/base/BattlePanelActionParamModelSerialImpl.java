package com.bytedance.android.live.browser.jsbridge.base;

import X.C07WH;
import X.C21076317Ta;
import X.InterfaceC20986216xd;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class BattlePanelActionParamModelSerialImpl extends SerializableObjectBase<InterfaceC20986216xd> implements InterfaceC20986216xd, C07WH {
    public int eventName;
    public JsonObject extra;

    @Override // X.InterfaceC20986216xd
    public int getEventName() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20986216xd.LJIJJ.getClass();
        return ((Integer) dataNode.get(C21076317Ta.LIZIZ, 0)).intValue();
    }

    @Override // X.InterfaceC20986216xd
    public JsonObject getExtra() {
        JsonObject jsonObject = new JsonObject();
        FlexDataNode dataNode = getDataNode();
        InterfaceC20986216xd.LJIJJ.getClass();
        return (JsonObject) dataNode.get(C21076317Ta.LIZJ, jsonObject);
    }

    public void setEventName(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20986216xd.LJIJJ.getClass();
        dataNode.set(C21076317Ta.LIZIZ, Integer.valueOf(i));
    }

    public void setExtra(JsonObject value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC20986216xd.LJIJJ.getClass();
        dataNode.set(C21076317Ta.LIZJ, value);
    }
}
