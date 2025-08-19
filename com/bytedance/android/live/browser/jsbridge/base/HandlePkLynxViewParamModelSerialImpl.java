package com.bytedance.android.live.browser.jsbridge.base;

import X.C07WH;
import X.C17TF;
import X.InterfaceC210028170t;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class HandlePkLynxViewParamModelSerialImpl extends SerializableObjectBase<InterfaceC210028170t> implements InterfaceC210028170t, C07WH {
    public List<String> data;
    public int type;

    @Override // X.InterfaceC210028170t
    public List<String> getData() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        InterfaceC210028170t.LJJI.getClass();
        return (List) dataNode.get(C17TF.LIZJ, arrayList);
    }

    @Override // X.InterfaceC210028170t
    public int getType() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210028170t.LJJI.getClass();
        return ((Integer) dataNode.get(C17TF.LIZIZ, 0)).intValue();
    }

    public void setData(List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC210028170t.LJJI.getClass();
        dataNode.set(C17TF.LIZJ, value);
    }

    public void setType(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210028170t.LJJI.getClass();
        dataNode.set(C17TF.LIZIZ, Integer.valueOf(i));
    }
}
