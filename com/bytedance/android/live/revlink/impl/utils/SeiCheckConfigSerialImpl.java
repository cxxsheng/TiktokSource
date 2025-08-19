package com.bytedance.android.live.revlink.impl.utils;

import X.C07WH;
import X.C21077917Tq;
import X.InterfaceC20886416hX;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class SeiCheckConfigSerialImpl extends SerializableObjectBase<InterfaceC20886416hX> implements InterfaceC20886416hX, C07WH {
    public final long anchorVersion;
    public final long delay;

    @Override // X.InterfaceC20886416hX
    public long getAnchorVersion() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20886416hX.LLILLL.getClass();
        return ((Long) dataNode.get(C21077917Tq.LIZJ, 2850L)).longValue();
    }

    @Override // X.InterfaceC20886416hX
    public long getDelay() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20886416hX.LLILLL.getClass();
        return ((Long) dataNode.get(C21077917Tq.LIZIZ, 3L)).longValue();
    }
}
