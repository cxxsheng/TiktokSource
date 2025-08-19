package com.bytedance.android.live.revenue.common.settings;

import X.C07WH;
import X.C2424409Vf;
import X.InterfaceC2424509Vg;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class RevenueFoldFixConfigSerialImpl extends SerializableObjectBase<InterfaceC2424509Vg> implements InterfaceC2424509Vg, C07WH {
    public final boolean enableGiftPanelFoldFix;
    public final boolean enablePkMultiFoldFix;
    public final boolean enablePrivilegeFoldFix;

    @Override // X.InterfaceC2424509Vg
    public boolean getEnableGiftPanelFoldFix() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC2424509Vg.LJJLIIJ.getClass();
        return ((Boolean) dataNode.get(C2424409Vf.LIZJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC2424509Vg
    public boolean getEnablePkMultiFoldFix() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC2424509Vg.LJJLIIJ.getClass();
        return ((Boolean) dataNode.get(C2424409Vf.LIZIZ, bool)).booleanValue();
    }

    public boolean getEnablePrivilegeFoldFix() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC2424509Vg.LJJLIIJ.getClass();
        return ((Boolean) dataNode.get(C2424409Vf.LIZLLL, bool)).booleanValue();
    }
}
