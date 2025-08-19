package com.bytedance.android.live.browser.jsbridge.base;

import X.AnonymousClass1723;
import X.C07WH;
import X.C17TU;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class GetAnchorPkInfoParamModelSerialImpl extends SerializableObjectBase<AnonymousClass1723> implements AnonymousClass1723, C07WH {
    public List<String> data;

    @Override // X.AnonymousClass1723
    public List<String> getData() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        AnonymousClass1723.LJIL.getClass();
        return (List) dataNode.get(C17TU.LIZIZ, arrayList);
    }

    public void setData(List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        AnonymousClass1723.LJIL.getClass();
        dataNode.set(C17TU.LIZIZ, value);
    }
}
