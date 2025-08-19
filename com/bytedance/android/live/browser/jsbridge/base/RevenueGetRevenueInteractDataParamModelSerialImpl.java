package com.bytedance.android.live.browser.jsbridge.base;

import X.C07WH;
import X.C17TV;
import X.InterfaceC210066172f;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class RevenueGetRevenueInteractDataParamModelSerialImpl extends SerializableObjectBase<InterfaceC210066172f> implements InterfaceC210066172f, C07WH {
    public List<String> tags;

    @Override // X.InterfaceC210066172f
    public List<String> getTags() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        InterfaceC210066172f.LJJIIZI.getClass();
        return (List) dataNode.get(C17TV.LIZIZ, arrayList);
    }

    public void setTags(List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC210066172f.LJJIIZI.getClass();
        dataNode.set(C17TV.LIZIZ, value);
    }
}
