package com.bytedance.android.live.recharge.platform.business.model.diamond;

import X.C07WH;
import X.C21157317k8;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class MetricsTagsFlexImpl extends FlexModelBase<MetricsTags> implements MetricsTags, C07WH {
    public final Map<String, String> metrics;

    public MetricsTagsFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(MetricsTags.class));
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.MetricsTags
    public Map<String, String> getMetrics() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        MetricsTags.Companion.getClass();
        return (Map) dataNode.get(C21157317k8.LIZIZ, linkedHashMap);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MetricsTagsFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        MetricsTags.Companion.getClass();
        dataNode.initWith(reader, C21157317k8.LIZJ);
    }
}
