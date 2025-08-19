package com.bytedance.android.livedress.impl.jsb;

import X.C07WH;
import X.C21100017at;
import X.InterfaceC21100617az;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class GetDressInfoDataSerialImpl extends SerializableObjectBase<InterfaceC21100617az> implements InterfaceC21100617az, C07WH {
    public JsonObject dressInfo;
    public String dressInfoString;

    public JsonObject getDressInfo() {
        JsonObject jsonObject = new JsonObject();
        FlexDataNode dataNode = getDataNode();
        InterfaceC21100617az.LLIZLLLIL.getClass();
        return (JsonObject) dataNode.get(C21100017at.LIZIZ, jsonObject);
    }

    public String getDressInfoString() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21100617az.LLIZLLLIL.getClass();
        return (String) dataNode.get(C21100017at.LIZJ, "");
    }

    @Override // X.InterfaceC21100617az
    public void setDressInfo(JsonObject value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21100617az.LLIZLLLIL.getClass();
        dataNode.set(C21100017at.LIZIZ, value);
    }

    @Override // X.InterfaceC21100617az
    public void setDressInfoString(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21100617az.LLIZLLLIL.getClass();
        dataNode.set(C21100017at.LIZJ, value);
    }
}
