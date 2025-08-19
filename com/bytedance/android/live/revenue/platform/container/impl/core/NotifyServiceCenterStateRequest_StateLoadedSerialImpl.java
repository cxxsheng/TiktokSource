package com.bytedance.android.live.revenue.platform.container.impl.core;

import X.C07WH;
import X.C21122717eY;
import X.InterfaceC21122617eX;
import X.InterfaceC21123317ee;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class NotifyServiceCenterStateRequest_StateLoadedSerialImpl extends SerializableObjectBase<InterfaceC21122617eX> implements InterfaceC21122617eX, C07WH {
    public List<? extends InterfaceC21123317ee> services;

    @Override // X.InterfaceC21122617eX
    public List<InterfaceC21123317ee> getServices() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        InterfaceC21122617eX.LJJLL.getClass();
        return (List) dataNode.get(C21122717eY.LIZIZ, arrayList);
    }

    @Override // X.InterfaceC21122617eX
    public void setServices(List<? extends InterfaceC21123317ee> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21122617eX.LJJLL.getClass();
        dataNode.set(C21122717eY.LIZIZ, value);
    }
}
