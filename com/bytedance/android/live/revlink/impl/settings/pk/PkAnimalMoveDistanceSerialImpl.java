package com.bytedance.android.live.revlink.impl.settings.pk;

import X.C07WH;
import X.C17T6;
import X.InterfaceC210267179y;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class PkAnimalMoveDistanceSerialImpl extends SerializableObjectBase<InterfaceC210267179y> implements InterfaceC210267179y, C07WH {
    public final float multiPkStart;
    public final float multiPkend;
    public final float pkEnd;
    public final float pkStart;

    public float getMultiPkStart() {
        Float fValueOf = Float.valueOf(48.0f);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210267179y.LLILLJJLI.getClass();
        return ((Float) dataNode.get(C17T6.LIZLLL, fValueOf)).floatValue();
    }

    public float getMultiPkend() {
        Float fValueOf = Float.valueOf(48.0f);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210267179y.LLILLJJLI.getClass();
        return ((Float) dataNode.get(C17T6.LJ, fValueOf)).floatValue();
    }

    public float getPkEnd() {
        Float fValueOf = Float.valueOf(70.0f);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210267179y.LLILLJJLI.getClass();
        return ((Float) dataNode.get(C17T6.LIZJ, fValueOf)).floatValue();
    }

    public float getPkStart() {
        Float fValueOf = Float.valueOf(20.0f);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210267179y.LLILLJJLI.getClass();
        return ((Float) dataNode.get(C17T6.LIZIZ, fValueOf)).floatValue();
    }
}
