package com.bytedance.android.live.revenue.platform.trace.api;

import X.C07WH;
import X.C1643080skZ;
import X.InterfaceC1643050skW;
import X.InterfaceC1643070skY;
import com.bytedance.revenue.platform.api.core.JsonOrBytesJvm;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public class MonitorRequestSerialImpl extends SerializableObjectBase<InterfaceC1643070skY> implements InterfaceC1643070skY, C07WH {
    public JsonOrBytesJvm category;
    public JsonOrBytesJvm extra;
    public InterfaceC1643050skW meta;
    public NullableCachedModelProperty<InterfaceC1643050skW> metaDelegate;
    public JsonOrBytesJvm metric;

    @Override // X.InterfaceC1643070skY
    public InterfaceC1643050skW getMeta() {
        return this.metaDelegate.getValue();
    }

    @Override // X.InterfaceC1643070skY
    public void setMeta(InterfaceC1643050skW interfaceC1643050skW) {
        this.metaDelegate.setValue(interfaceC1643050skW);
    }

    public MonitorRequestSerialImpl() {
        InterfaceC1643070skY.LJLJLLL.getClass();
        this.metaDelegate = new NullableCachedModelProperty<>(getDataNode(), C1643080skZ.LIZIZ, null);
    }

    @Override // X.InterfaceC1643070skY
    public JsonOrBytesJvm getCategory() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643070skY.LJLJLLL.getClass();
        return (JsonOrBytesJvm) dataNode.get(C1643080skZ.LIZJ, null);
    }

    @Override // X.InterfaceC1643070skY
    public JsonOrBytesJvm getExtra() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643070skY.LJLJLLL.getClass();
        return (JsonOrBytesJvm) dataNode.get(C1643080skZ.LJ, null);
    }

    @Override // X.InterfaceC1643070skY
    public JsonOrBytesJvm getMetric() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643070skY.LJLJLLL.getClass();
        return (JsonOrBytesJvm) dataNode.get(C1643080skZ.LIZLLL, null);
    }

    @Override // X.InterfaceC1643070skY
    public void setCategory(JsonOrBytesJvm jsonOrBytesJvm) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643070skY.LJLJLLL.getClass();
        dataNode.set(C1643080skZ.LIZJ, jsonOrBytesJvm);
    }

    @Override // X.InterfaceC1643070skY
    public void setExtra(JsonOrBytesJvm jsonOrBytesJvm) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643070skY.LJLJLLL.getClass();
        dataNode.set(C1643080skZ.LJ, jsonOrBytesJvm);
    }

    @Override // X.InterfaceC1643070skY
    public void setMetric(JsonOrBytesJvm jsonOrBytesJvm) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643070skY.LJLJLLL.getClass();
        dataNode.set(C1643080skZ.LIZLLL, jsonOrBytesJvm);
    }
}
