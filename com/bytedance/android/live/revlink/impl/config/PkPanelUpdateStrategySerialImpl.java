package com.bytedance.android.live.revlink.impl.config;

import X.C07WH;
import X.C17UK;
import X.InterfaceC210179176o;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class PkPanelUpdateStrategySerialImpl extends SerializableObjectBase<InterfaceC210179176o> implements InterfaceC210179176o, C07WH {
    public final long asyncDelayTime;
    public final int asyncItemCount;
    public final int count;
    public final long delay;
    public final boolean enable;
    public final int enableListOpt;
    public final boolean enableReqOpt;
    public final long interval;
    public final long listUpdateTimeOut;
    public final int openPanelCount;
    public final int openPanelOverCount;
    public final int panelCount;
    public final long panelInterval;
    public final long validActInterval;
    public final long validOtherInterval;
    public final int validRecCount;
    public final long validRecInterval;

    @Override // X.InterfaceC210179176o
    public long getAsyncDelayTime() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210179176o.LLFZ.getClass();
        return ((Long) dataNode.get(C17UK.LJIIIIZZ, 7000L)).longValue();
    }

    @Override // X.InterfaceC210179176o
    public int getAsyncItemCount() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210179176o.LLFZ.getClass();
        return ((Integer) dataNode.get(C17UK.LJII, 20)).intValue();
    }

    @Override // X.InterfaceC210179176o
    public int getCount() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210179176o.LLFZ.getClass();
        return ((Integer) dataNode.get(C17UK.LIZLLL, 5)).intValue();
    }

    @Override // X.InterfaceC210179176o
    public long getDelay() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210179176o.LLFZ.getClass();
        return ((Long) dataNode.get(C17UK.LIZJ, 5000L)).longValue();
    }

    @Override // X.InterfaceC210179176o
    public boolean getEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC210179176o.LLFZ.getClass();
        return ((Boolean) dataNode.get(C17UK.LJIILJJIL, bool)).booleanValue();
    }

    @Override // X.InterfaceC210179176o
    public int getEnableListOpt() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210179176o.LLFZ.getClass();
        return ((Integer) dataNode.get(C17UK.LJIIL, 1)).intValue();
    }

    @Override // X.InterfaceC210179176o
    public boolean getEnableReqOpt() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC210179176o.LLFZ.getClass();
        return ((Boolean) dataNode.get(C17UK.LJIILL, bool)).booleanValue();
    }

    @Override // X.InterfaceC210179176o
    public long getInterval() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210179176o.LLFZ.getClass();
        return ((Long) dataNode.get(C17UK.LIZIZ, 70000L)).longValue();
    }

    @Override // X.InterfaceC210179176o
    public long getListUpdateTimeOut() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210179176o.LLFZ.getClass();
        return ((Long) dataNode.get(C17UK.LJIILIIL, 200L)).longValue();
    }

    @Override // X.InterfaceC210179176o
    public int getOpenPanelCount() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210179176o.LLFZ.getClass();
        return ((Integer) dataNode.get(C17UK.LJIILLIIL, -1)).intValue();
    }

    @Override // X.InterfaceC210179176o
    public int getOpenPanelOverCount() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210179176o.LLFZ.getClass();
        return ((Integer) dataNode.get(C17UK.LJIIZILJ, -1)).intValue();
    }

    @Override // X.InterfaceC210179176o
    public int getPanelCount() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210179176o.LLFZ.getClass();
        return ((Integer) dataNode.get(C17UK.LJFF, 2)).intValue();
    }

    @Override // X.InterfaceC210179176o
    public long getPanelInterval() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210179176o.LLFZ.getClass();
        return ((Long) dataNode.get(C17UK.LJ, 50000L)).longValue();
    }

    @Override // X.InterfaceC210179176o
    public long getValidActInterval() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210179176o.LLFZ.getClass();
        return ((Long) dataNode.get(C17UK.LJIIIZ, 0L)).longValue();
    }

    @Override // X.InterfaceC210179176o
    public long getValidOtherInterval() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210179176o.LLFZ.getClass();
        return ((Long) dataNode.get(C17UK.LJIIJJI, 60000L)).longValue();
    }

    @Override // X.InterfaceC210179176o
    public int getValidRecCount() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210179176o.LLFZ.getClass();
        return ((Integer) dataNode.get(C17UK.LJIIJ, 15)).intValue();
    }

    @Override // X.InterfaceC210179176o
    public long getValidRecInterval() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210179176o.LLFZ.getClass();
        return ((Long) dataNode.get(C17UK.LJI, 60000L)).longValue();
    }
}
