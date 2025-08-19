package com.bytedance.android.live.profit.privilege.model.touch;

import X.C07WH;
import X.C262960ACd;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ListTouchPositionResponseFlexImpl extends FlexModelBase<ListTouchPositionResponse> implements ListTouchPositionResponse, C07WH {
    public Map<Long, ? extends TouchPositions> touchPositionMap;
    public List<? extends TouchPosition> touchPositions;
    public String touchPositionsStr;

    public ListTouchPositionResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ListTouchPositionResponse.class));
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.ListTouchPositionResponse
    public Map<Long, TouchPositions> getTouchPositionMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        ListTouchPositionResponse.Companion.getClass();
        Map<Long, TouchPositions> map = (Map) dataNode.get(C262960ACd.LIZLLL, linkedHashMap);
        if (map == null) {
            return null;
        }
        return map;
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.ListTouchPositionResponse
    public List<TouchPosition> getTouchPositions() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ListTouchPositionResponse.Companion.getClass();
        return (List) dataNode.get(C262960ACd.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.ListTouchPositionResponse
    public String getTouchPositionsStr() {
        FlexDataNode dataNode = getDataNode();
        ListTouchPositionResponse.Companion.getClass();
        return (String) dataNode.get(C262960ACd.LIZJ, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.ListTouchPositionResponse
    public void setTouchPositions(List<? extends TouchPosition> list) {
        FlexDataNode dataNode = getDataNode();
        ListTouchPositionResponse.Companion.getClass();
        dataNode.set(C262960ACd.LIZIZ, list);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.ListTouchPositionResponse
    public void setTouchPositionsStr(String str) {
        FlexDataNode dataNode = getDataNode();
        ListTouchPositionResponse.Companion.getClass();
        dataNode.set(C262960ACd.LIZJ, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ListTouchPositionResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ListTouchPositionResponse.Companion.getClass();
        dataNode.initWith(reader, C262960ACd.LJ);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.ListTouchPositionResponse
    public void setTouchPositionMap(Map<Long, ? extends TouchPositions> map) {
        if (map == null) {
            map = null;
        }
        FlexDataNode dataNode = getDataNode();
        ListTouchPositionResponse.Companion.getClass();
        dataNode.set(C262960ACd.LIZLLL, map);
    }
}
