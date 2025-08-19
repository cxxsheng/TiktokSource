package com.bytedance.android.live.browser.jsbridge.base;

import X.C07WH;
import X.C172G;
import X.C17TT;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class GetAnchorLinkInfoParamModelSerialImpl extends SerializableObjectBase<C172G> implements C172G, C07WH {
    public List<String> data;

    @Override // X.C172G
    public List<String> getData() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        C172G.LJIJJLI.getClass();
        return (List) dataNode.get(C17TT.LIZIZ, arrayList);
    }

    public void setData(List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        C172G.LJIJJLI.getClass();
        dataNode.set(C17TT.LIZIZ, value);
    }
}
