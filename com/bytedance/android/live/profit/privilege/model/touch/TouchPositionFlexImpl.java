package com.bytedance.android.live.profit.privilege.model.touch;

import X.C07WH;
import X.C262940ACb;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class TouchPositionFlexImpl extends FlexModelBase<TouchPosition> implements TouchPosition, C07WH {
    public Map<String, String> bizExtra;
    public TouchPositionDetail detail;
    public NullableCachedModelProperty<TouchPositionDetail> detailDelegate;
    public TouchPositionMeta meta;
    public NullableCachedModelProperty<TouchPositionMeta> metaDelegate;

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPosition
    public TouchPositionDetail getDetail() {
        return this.detailDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPosition
    public TouchPositionMeta getMeta() {
        return this.metaDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPosition
    public void setDetail(TouchPositionDetail touchPositionDetail) {
        this.detailDelegate.setValue(touchPositionDetail);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPosition
    public void setMeta(TouchPositionMeta touchPositionMeta) {
        this.metaDelegate.setValue(touchPositionMeta);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPosition
    public Map<String, String> getBizExtra() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        TouchPosition.Companion.getClass();
        return (Map) dataNode.get(C262940ACb.LIZLLL, linkedHashMap);
    }

    public TouchPositionFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(TouchPosition.class));
        TouchPosition.Companion.getClass();
        this.metaDelegate = new NullableCachedModelProperty<>(getDataNode(), C262940ACb.LIZIZ, null);
        this.detailDelegate = new NullableCachedModelProperty<>(getDataNode(), C262940ACb.LIZJ, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPosition
    public void setBizExtra(Map<String, String> map) {
        FlexDataNode dataNode = getDataNode();
        TouchPosition.Companion.getClass();
        dataNode.set(C262940ACb.LIZLLL, map);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TouchPositionFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        TouchPosition.Companion.getClass();
        this.metaDelegate = new NullableCachedModelProperty<>(getDataNode(), C262940ACb.LIZIZ, null);
        this.detailDelegate = new NullableCachedModelProperty<>(getDataNode(), C262940ACb.LIZJ, null);
        getDataNode().initWith(reader, C262940ACb.LJ);
    }
}
