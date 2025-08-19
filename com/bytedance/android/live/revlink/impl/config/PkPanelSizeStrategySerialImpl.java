package com.bytedance.android.live.revlink.impl.config;

import X.AnonymousClass1793;
import X.C07WH;
import X.C17TP;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class PkPanelSizeStrategySerialImpl extends SerializableObjectBase<AnonymousClass1793> implements AnonymousClass1793, C07WH {
    public final boolean enable;
    public final float ratio;

    @Override // X.AnonymousClass1793
    public boolean getEnable() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        AnonymousClass1793.LLFII.getClass();
        return ((Boolean) dataNode.get(C17TP.LIZJ, bool)).booleanValue();
    }

    @Override // X.AnonymousClass1793
    public float getRatio() {
        Float fValueOf = Float.valueOf(0.72f);
        FlexDataNode dataNode = getDataNode();
        AnonymousClass1793.LLFII.getClass();
        return ((Float) dataNode.get(C17TP.LIZIZ, fValueOf)).floatValue();
    }
}
