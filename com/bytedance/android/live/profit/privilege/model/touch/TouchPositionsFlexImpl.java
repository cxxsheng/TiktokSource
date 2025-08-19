package com.bytedance.android.live.profit.privilege.model.touch;

import X.C07WH;
import X.C262950ACc;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class TouchPositionsFlexImpl extends FlexModelBase<TouchPositions> implements TouchPositions, C07WH {
    public List<? extends TouchPosition> data;

    public TouchPositionsFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(TouchPositions.class));
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPositions
    public List<TouchPosition> getData() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        TouchPositions.Companion.getClass();
        return (List) dataNode.get(C262950ACc.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPositions
    public void setData(List<? extends TouchPosition> list) {
        FlexDataNode dataNode = getDataNode();
        TouchPositions.Companion.getClass();
        dataNode.set(C262950ACc.LIZIZ, list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TouchPositionsFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        TouchPositions.Companion.getClass();
        dataNode.initWith(reader, C262950ACc.LIZJ);
    }
}
