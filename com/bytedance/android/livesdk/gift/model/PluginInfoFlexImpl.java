package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C0AK9;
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
/* loaded from: classes51.dex */
public class PluginInfoFlexImpl extends FlexModelBase<PluginInfo> implements PluginInfo, C07WH {
    public Map<String, String> itemPotentialValueHint;
    public long pluginId;

    public PluginInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(PluginInfo.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.PluginInfo
    public Map<String, String> getItemPotentialValueHint() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        PluginInfo.Companion.getClass();
        return (Map) dataNode.get(C0AK9.LIZJ, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.gift.model.PluginInfo
    public long getPluginId() {
        FlexDataNode dataNode = getDataNode();
        PluginInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AK9.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.PluginInfo
    public void setItemPotentialValueHint(Map<String, String> map) {
        FlexDataNode dataNode = getDataNode();
        PluginInfo.Companion.getClass();
        dataNode.set(C0AK9.LIZJ, map);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PluginInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        PluginInfo.Companion.getClass();
        dataNode.initWith(reader, C0AK9.LIZLLL);
    }

    @Override // com.bytedance.android.livesdk.gift.model.PluginInfo
    public void setPluginId(long j) {
        FlexDataNode dataNode = getDataNode();
        PluginInfo.Companion.getClass();
        dataNode.set(C0AK9.LIZIZ, Long.valueOf(j));
    }
}
