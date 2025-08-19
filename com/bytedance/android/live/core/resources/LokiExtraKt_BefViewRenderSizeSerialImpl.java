package com.bytedance.android.live.core.resources;

import X.C07WH;
import X.C0AJ2;
import X.C0AJ3;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class LokiExtraKt_BefViewRenderSizeSerialImpl extends SerializableObjectBase<C0AJ3> implements C0AJ3, C07WH {
    public final int h;
    public final int w;

    public int getH() {
        FlexDataNode dataNode = getDataNode();
        C0AJ3.LJJIZ.getClass();
        return ((Integer) dataNode.get(C0AJ2.LIZJ, 0)).intValue();
    }

    public int getW() {
        FlexDataNode dataNode = getDataNode();
        C0AJ3.LJJIZ.getClass();
        return ((Integer) dataNode.get(C0AJ2.LIZIZ, 0)).intValue();
    }
}
