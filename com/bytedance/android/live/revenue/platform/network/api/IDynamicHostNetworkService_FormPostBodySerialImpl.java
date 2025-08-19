package com.bytedance.android.live.revenue.platform.network.api;

import X.C07WH;
import X.C0AA7;
import X.C0AA8;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IDynamicHostNetworkService_FormPostBodySerialImpl extends SerializableObjectBase<C0AA8> implements C0AA8, C07WH {
    public Map<String, String> content;

    @Override // X.C0AA8
    public Map<String, String> getContent() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        C0AA8.LJLI.getClass();
        return (Map) dataNode.get(C0AA7.LIZIZ, linkedHashMap);
    }

    public void setContent(Map<String, String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        C0AA8.LJLI.getClass();
        dataNode.set(C0AA7.LIZIZ, value);
    }
}
