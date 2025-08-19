package com.bytedance.android.live.browser.jsbridge.base;

import X.C07WH;
import X.C21076517Tc;
import X.InterfaceC20933716pA;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class NotifyPKEventParamModelSerialImpl extends SerializableObjectBase<InterfaceC20933716pA> implements InterfaceC20933716pA, C07WH {
    public int eventName;
    public JsonObject extra;

    @Override // X.InterfaceC20933716pA
    public int getEventName() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20933716pA.LJJIIJ.getClass();
        return ((Integer) dataNode.get(C21076517Tc.LIZIZ, 0)).intValue();
    }

    @Override // X.InterfaceC20933716pA
    public JsonObject getExtra() {
        JsonObject jsonObject = new JsonObject();
        FlexDataNode dataNode = getDataNode();
        InterfaceC20933716pA.LJJIIJ.getClass();
        return (JsonObject) dataNode.get(C21076517Tc.LIZJ, jsonObject);
    }

    public void setEventName(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20933716pA.LJJIIJ.getClass();
        dataNode.set(C21076517Tc.LIZIZ, Integer.valueOf(i));
    }

    public void setExtra(JsonObject value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC20933716pA.LJJIIJ.getClass();
        dataNode.set(C21076517Tc.LIZJ, value);
    }
}
