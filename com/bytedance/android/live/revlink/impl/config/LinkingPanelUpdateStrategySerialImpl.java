package com.bytedance.android.live.revlink.impl.config;

import X.C07WH;
import X.C17U4;
import X.InterfaceC210083172w;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class LinkingPanelUpdateStrategySerialImpl extends SerializableObjectBase<InterfaceC210083172w> implements InterfaceC210083172w, C07WH {
    public final int count;
    public final boolean enable;
    public final boolean enableOnCLick;
    public final boolean enableRecOpt;
    public final long interval;
    public final long validInterval;
    public final int validRecCount;

    @Override // X.InterfaceC210083172w
    public int getCount() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210083172w.LL.getClass();
        return ((Integer) dataNode.get(C17U4.LIZJ, 3)).intValue();
    }

    @Override // X.InterfaceC210083172w
    public boolean getEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC210083172w.LL.getClass();
        return ((Boolean) dataNode.get(C17U4.LJII, bool)).booleanValue();
    }

    @Override // X.InterfaceC210083172w
    public boolean getEnableOnCLick() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC210083172w.LL.getClass();
        return ((Boolean) dataNode.get(C17U4.LJI, bool)).booleanValue();
    }

    @Override // X.InterfaceC210083172w
    public boolean getEnableRecOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC210083172w.LL.getClass();
        return ((Boolean) dataNode.get(C17U4.LJFF, bool)).booleanValue();
    }

    @Override // X.InterfaceC210083172w
    public long getInterval() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210083172w.LL.getClass();
        return ((Long) dataNode.get(C17U4.LIZIZ, 15000L)).longValue();
    }

    @Override // X.InterfaceC210083172w
    public long getValidInterval() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210083172w.LL.getClass();
        return ((Long) dataNode.get(C17U4.LIZLLL, 15000L)).longValue();
    }

    @Override // X.InterfaceC210083172w
    public int getValidRecCount() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210083172w.LL.getClass();
        return ((Integer) dataNode.get(C17U4.LJ, 15)).intValue();
    }
}
