package com.bytedance.android.live.revenue.platform.network.api;

import X.C07WH;
import X.C1633190sUc;
import X.InterfaceC1633180sUb;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public class IDynamicHostNetworkService_JsonPostBodySerialImpl extends SerializableObjectBase<InterfaceC1633180sUb> implements InterfaceC1633180sUb, C07WH {
    public String content;

    @Override // X.InterfaceC1633180sUb
    public String getContent() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1633180sUb.LJLIIIL.getClass();
        return (String) dataNode.get(C1633190sUc.LIZIZ, "");
    }

    public void setContent(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC1633180sUb.LJLIIIL.getClass();
        dataNode.set(C1633190sUc.LIZIZ, value);
    }
}
