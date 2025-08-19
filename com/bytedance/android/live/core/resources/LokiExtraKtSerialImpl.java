package com.bytedance.android.live.core.resources;

import X.C07WH;
import X.C0AJ3;
import X.C0AKP;
import X.C0AKQ;
import X.C0AKR;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class LokiExtraKtSerialImpl extends SerializableObjectBase<C0AKR> implements C0AKR, C07WH {
    public final C0AKP audioGraph;
    public NullableCachedModelProperty<C0AKP> audioGraphDelegate;
    public final long duration;
    public final int fitMode;
    public final int fps;
    public final String giftType;
    public String modelNames;
    public final boolean needScreenShot;
    public List<String> requirements;
    public final boolean shouldMultiFrame;
    public final C0AJ3 size;
    public NullableCachedModelProperty<C0AJ3> sizeDelegate;
    public final String viewOverlay;

    @Override // X.C0AKR
    public C0AKP getAudioGraph() {
        return this.audioGraphDelegate.getValue();
    }

    public C0AJ3 getSize() {
        return this.sizeDelegate.getValue();
    }

    @Override // X.C0AKR
    public long getDuration() {
        FlexDataNode dataNode = getDataNode();
        C0AKR.LJJJ.getClass();
        return ((Long) dataNode.get(C0AKQ.LJIIJ, 0L)).longValue();
    }

    public int getFitMode() {
        FlexDataNode dataNode = getDataNode();
        C0AKR.LJJJ.getClass();
        return ((Integer) dataNode.get(C0AKQ.LJ, 0)).intValue();
    }

    public int getFps() {
        FlexDataNode dataNode = getDataNode();
        C0AKR.LJJJ.getClass();
        return ((Integer) dataNode.get(C0AKQ.LIZLLL, 0)).intValue();
    }

    @Override // X.C0AKR
    public String getGiftType() {
        FlexDataNode dataNode = getDataNode();
        C0AKR.LJJJ.getClass();
        return (String) dataNode.get(C0AKQ.LJIIIZ, null);
    }

    @Override // X.C0AKR
    public String getModelNames() {
        FlexDataNode dataNode = getDataNode();
        C0AKR.LJJJ.getClass();
        return (String) dataNode.get(C0AKQ.LJFF, null);
    }

    public boolean getNeedScreenShot() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        C0AKR.LJJJ.getClass();
        return ((Boolean) dataNode.get(C0AKQ.LIZIZ, bool)).booleanValue();
    }

    @Override // X.C0AKR
    public List<String> getRequirements() {
        FlexDataNode dataNode = getDataNode();
        C0AKR.LJJJ.getClass();
        return (List) dataNode.get(C0AKQ.LJI, null);
    }

    @Override // X.C0AKR
    public boolean getShouldMultiFrame() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        C0AKR.LJJJ.getClass();
        return ((Boolean) dataNode.get(C0AKQ.LJII, bool)).booleanValue();
    }

    public String getViewOverlay() {
        FlexDataNode dataNode = getDataNode();
        C0AKR.LJJJ.getClass();
        return (String) dataNode.get(C0AKQ.LJIIIIZZ, null);
    }

    public LokiExtraKtSerialImpl() {
        C0AKR.LJJJ.getClass();
        this.sizeDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AKQ.LIZJ, null);
        this.audioGraphDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AKQ.LJIIJJI, null);
    }

    public void setModelNames(String str) {
        FlexDataNode dataNode = getDataNode();
        C0AKR.LJJJ.getClass();
        dataNode.set(C0AKQ.LJFF, str);
    }

    public void setRequirements(List<String> list) {
        FlexDataNode dataNode = getDataNode();
        C0AKR.LJJJ.getClass();
        dataNode.set(C0AKQ.LJI, list);
    }
}
