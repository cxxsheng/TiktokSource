package com.bytedance.android.live.core.resources;

import X.C07WH;
import X.C0AKO;
import X.C0AKP;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class LokiExtraKt_AudioGraphSerialImpl extends SerializableObjectBase<C0AKP> implements C0AKP, C07WH {
    public final float dbValue;
    public final float gain;
    public final List<String> sources;
    public final boolean useOutput;

    @Override // X.C0AKP
    public float getDbValue() {
        Float fValueOf = Float.valueOf(0.0f);
        FlexDataNode dataNode = getDataNode();
        C0AKP.LJJIL.getClass();
        return ((Float) dataNode.get(C0AKO.LIZLLL, fValueOf)).floatValue();
    }

    @Override // X.C0AKP
    public float getGain() {
        Float fValueOf = Float.valueOf(0.0f);
        FlexDataNode dataNode = getDataNode();
        C0AKP.LJJIL.getClass();
        return ((Float) dataNode.get(C0AKO.LJ, fValueOf)).floatValue();
    }

    @Override // X.C0AKP
    public List<String> getSources() {
        FlexDataNode dataNode = getDataNode();
        C0AKP.LJJIL.getClass();
        return (List) dataNode.get(C0AKO.LIZIZ, null);
    }

    @Override // X.C0AKP
    public boolean getUseOutput() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        C0AKP.LJJIL.getClass();
        return ((Boolean) dataNode.get(C0AKO.LIZJ, bool)).booleanValue();
    }
}
