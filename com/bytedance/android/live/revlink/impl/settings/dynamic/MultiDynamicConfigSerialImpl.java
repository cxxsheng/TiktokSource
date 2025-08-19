package com.bytedance.android.live.revlink.impl.settings.dynamic;

import X.C07WH;
import X.C170I;
import X.C171P;
import X.C17T7;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class MultiDynamicConfigSerialImpl extends SerializableObjectBase<C171P> implements C171P, C07WH {
    public final boolean debugMode;
    public final boolean dynamicOffset;
    public final String dynamicUrl;
    public final boolean feedHubLoadEnable;
    public final boolean feedNativeControl;
    public final boolean hubLoadEnable;
    public final boolean liveNativeControl;

    @Override // X.C171P
    public boolean getDebugMode() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        C171P.LLIIJI.getClass();
        return ((Boolean) dataNode.get(C17T7.LIZJ, bool)).booleanValue();
    }

    @Override // X.C171P
    public boolean getDynamicOffset() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        C171P.LLIIJI.getClass();
        return ((Boolean) dataNode.get(C17T7.LJI, bool)).booleanValue();
    }

    @Override // X.C171P
    public String getDynamicUrl() {
        String str = C170I.LIZIZ;
        FlexDataNode dataNode = getDataNode();
        C171P.LLIIJI.getClass();
        return (String) dataNode.get(C17T7.LJII, str);
    }

    @Override // X.C171P
    public boolean getFeedHubLoadEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        C171P.LLIIJI.getClass();
        return ((Boolean) dataNode.get(C17T7.LJ, bool)).booleanValue();
    }

    @Override // X.C171P
    public boolean getFeedNativeControl() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        C171P.LLIIJI.getClass();
        return ((Boolean) dataNode.get(C17T7.LJFF, bool)).booleanValue();
    }

    @Override // X.C171P
    public boolean getHubLoadEnable() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        C171P.LLIIJI.getClass();
        return ((Boolean) dataNode.get(C17T7.LIZIZ, bool)).booleanValue();
    }

    @Override // X.C171P
    public boolean getLiveNativeControl() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        C171P.LLIIJI.getClass();
        return ((Boolean) dataNode.get(C17T7.LIZLLL, bool)).booleanValue();
    }
}
