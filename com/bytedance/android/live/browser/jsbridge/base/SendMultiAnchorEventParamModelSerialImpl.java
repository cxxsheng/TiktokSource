package com.bytedance.android.live.browser.jsbridge.base;

import X.C07WH;
import X.C21076417Tb;
import X.InterfaceC20935016pN;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class SendMultiAnchorEventParamModelSerialImpl extends SerializableObjectBase<InterfaceC20935016pN> implements InterfaceC20935016pN, C07WH {
    public JsonObject data;
    public int event;

    @Override // X.InterfaceC20935016pN
    public JsonObject getData() {
        JsonObject jsonObject = new JsonObject();
        FlexDataNode dataNode = getDataNode();
        InterfaceC20935016pN.LJJIJIIJI.getClass();
        return (JsonObject) dataNode.get(C21076417Tb.LIZJ, jsonObject);
    }

    @Override // X.InterfaceC20935016pN
    public int getEvent() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20935016pN.LJJIJIIJI.getClass();
        return ((Integer) dataNode.get(C21076417Tb.LIZIZ, 0)).intValue();
    }

    public void setData(JsonObject value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC20935016pN.LJJIJIIJI.getClass();
        dataNode.set(C21076417Tb.LIZJ, value);
    }

    public void setEvent(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20935016pN.LJJIJIIJI.getClass();
        dataNode.set(C21076417Tb.LIZIZ, Integer.valueOf(i));
    }
}
