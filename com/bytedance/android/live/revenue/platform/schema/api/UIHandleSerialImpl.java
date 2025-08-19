package com.bytedance.android.live.revenue.platform.schema.api;

import X.C07WH;
import X.C21125217ex;
import X.InterfaceC21125117ew;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class UIHandleSerialImpl extends SerializableObjectBase<InterfaceC21125117ew> implements InterfaceC21125117ew, C07WH {
    public String id;

    @Override // X.InterfaceC21125117ew
    public String getId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21125117ew.LJLILLLLZI.getClass();
        return (String) dataNode.get(C21125217ex.LIZIZ, "");
    }

    @Override // X.InterfaceC21125117ew
    public void setId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21125117ew.LJLILLLLZI.getClass();
        dataNode.set(C21125217ex.LIZIZ, value);
    }
}
