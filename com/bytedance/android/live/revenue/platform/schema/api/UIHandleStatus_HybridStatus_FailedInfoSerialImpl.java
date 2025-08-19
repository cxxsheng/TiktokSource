package com.bytedance.android.live.revenue.platform.schema.api;

import X.C07WH;
import X.C21125917f4;
import X.InterfaceC21126017f5;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class UIHandleStatus_HybridStatus_FailedInfoSerialImpl extends SerializableObjectBase<InterfaceC21126017f5> implements InterfaceC21126017f5, C07WH {
    public String message;

    public String getMessage() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21126017f5.LJLJI.getClass();
        return (String) dataNode.get(C21125917f4.LIZIZ, "");
    }

    @Override // X.InterfaceC21126017f5
    public void setMessage(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21126017f5.LJLJI.getClass();
        dataNode.set(C21125917f4.LIZIZ, value);
    }
}
