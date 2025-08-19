package com.bytedance.android.live.revenue.platform.schema.api;

import X.C07WH;
import X.C21125617f1;
import X.InterfaceC21126117f6;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class HybridComponentConfigSerialImpl extends SerializableObjectBase<InterfaceC21126117f6> implements InterfaceC21126117f6, C07WH {
    public String aioRouterKey;

    @Override // X.InterfaceC21126117f6
    public String getAioRouterKey() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21126117f6.LJLIIL.getClass();
        return (String) dataNode.get(C21125617f1.LIZIZ, "");
    }

    public void setAioRouterKey(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21126117f6.LJLIIL.getClass();
        dataNode.set(C21125617f1.LIZIZ, value);
    }
}
