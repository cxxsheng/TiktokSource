package com.bytedance.android.live.revenue.platform.load.api;

import X.C07WH;
import X.C21125517f0;
import X.InterfaceC21126217f7;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class LazyLoadResponseSerialImpl extends SerializableObjectBase<InterfaceC21126217f7> implements InterfaceC21126217f7, C07WH {
    public final String message;

    public String getMessage() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21126217f7.LJL.getClass();
        return (String) dataNode.get(C21125517f0.LIZIZ, "");
    }
}
