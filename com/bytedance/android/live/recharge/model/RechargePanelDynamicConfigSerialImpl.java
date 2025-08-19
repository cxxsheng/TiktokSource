package com.bytedance.android.live.recharge.model;

import X.C07WH;
import X.C21147517iY;
import X.InterfaceC21147217iV;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class RechargePanelDynamicConfigSerialImpl extends SerializableObjectBase<InterfaceC21147217iV> implements InterfaceC21147217iV, C07WH {
    public int cacheReqEntrance;
    public long cacheTimeLimit;
    public boolean enable;
    public boolean enableCache;
    public boolean enableRefreshCacheAfterRechargeSuccess;
    public boolean enableRefreshCacheOnEnterPanel;
    public String scheme;

    @Override // X.InterfaceC21147217iV
    public int getCacheReqEntrance() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21147217iV.LJJLI.getClass();
        return ((Integer) dataNode.get(C21147517iY.LJFF, 0)).intValue();
    }

    @Override // X.InterfaceC21147217iV
    public long getCacheTimeLimit() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21147217iV.LJJLI.getClass();
        return ((Long) dataNode.get(C21147517iY.LJ, 0L)).longValue();
    }

    @Override // X.InterfaceC21147217iV
    public boolean getEnable() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21147217iV.LJJLI.getClass();
        return ((Boolean) dataNode.get(C21147517iY.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // X.InterfaceC21147217iV
    public boolean getEnableCache() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21147217iV.LJJLI.getClass();
        return ((Boolean) dataNode.get(C21147517iY.LIZLLL, Boolean.FALSE)).booleanValue();
    }

    @Override // X.InterfaceC21147217iV
    public boolean getEnableRefreshCacheAfterRechargeSuccess() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21147217iV.LJJLI.getClass();
        return ((Boolean) dataNode.get(C21147517iY.LJII, Boolean.FALSE)).booleanValue();
    }

    @Override // X.InterfaceC21147217iV
    public boolean getEnableRefreshCacheOnEnterPanel() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21147217iV.LJJLI.getClass();
        return ((Boolean) dataNode.get(C21147517iY.LJI, Boolean.FALSE)).booleanValue();
    }

    @Override // X.InterfaceC21147217iV
    public String getScheme() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21147217iV.LJJLI.getClass();
        return (String) dataNode.get(C21147517iY.LIZJ, "");
    }

    public void setCacheReqEntrance(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21147217iV.LJJLI.getClass();
        dataNode.set(C21147517iY.LJFF, Integer.valueOf(i));
    }

    public void setCacheTimeLimit(long j) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21147217iV.LJJLI.getClass();
        dataNode.set(C21147517iY.LJ, Long.valueOf(j));
    }

    public void setEnable(boolean z) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21147217iV.LJJLI.getClass();
        dataNode.set(C21147517iY.LIZIZ, Boolean.valueOf(z));
    }

    public void setEnableCache(boolean z) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21147217iV.LJJLI.getClass();
        dataNode.set(C21147517iY.LIZLLL, Boolean.valueOf(z));
    }

    public void setEnableRefreshCacheAfterRechargeSuccess(boolean z) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21147217iV.LJJLI.getClass();
        dataNode.set(C21147517iY.LJII, Boolean.valueOf(z));
    }

    public void setEnableRefreshCacheOnEnterPanel(boolean z) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21147217iV.LJJLI.getClass();
        dataNode.set(C21147517iY.LJI, Boolean.valueOf(z));
    }

    public void setScheme(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21147217iV.LJJLI.getClass();
        dataNode.set(C21147517iY.LIZJ, value);
    }
}
