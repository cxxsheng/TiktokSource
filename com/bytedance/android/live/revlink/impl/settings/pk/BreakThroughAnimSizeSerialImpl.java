package com.bytedance.android.live.revlink.impl.settings.pk;

import X.C07WH;
import X.C21077817Tp;
import X.InterfaceC210266179x;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class BreakThroughAnimSizeSerialImpl extends SerializableObjectBase<InterfaceC210266179x> implements InterfaceC210266179x, C07WH {
    public final int height;
    public final int width;

    public int getHeight() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210266179x.LLILLIZIL.getClass();
        return ((Integer) dataNode.get(C21077817Tp.LIZJ, 140)).intValue();
    }

    public int getWidth() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210266179x.LLILLIZIL.getClass();
        return ((Integer) dataNode.get(C21077817Tp.LIZIZ, 140)).intValue();
    }
}
