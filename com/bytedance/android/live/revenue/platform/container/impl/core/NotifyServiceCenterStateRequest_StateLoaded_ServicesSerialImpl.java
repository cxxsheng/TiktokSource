package com.bytedance.android.live.revenue.platform.container.impl.core;

import X.C07WH;
import X.C21123017eb;
import X.InterfaceC21123317ee;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class NotifyServiceCenterStateRequest_StateLoaded_ServicesSerialImpl extends SerializableObjectBase<InterfaceC21123317ee> implements InterfaceC21123317ee, C07WH {
    public String interfaceId;

    @Override // X.InterfaceC21123317ee
    public String getInterfaceId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21123317ee.LJJLJLI.getClass();
        return (String) dataNode.get(C21123017eb.LIZIZ, "");
    }

    public void setInterfaceId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21123317ee.LJJLJLI.getClass();
        dataNode.set(C21123017eb.LIZIZ, value);
    }
}
