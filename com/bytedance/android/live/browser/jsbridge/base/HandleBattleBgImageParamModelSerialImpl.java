package com.bytedance.android.live.browser.jsbridge.base;

import X.C07WH;
import X.C17TO;
import X.InterfaceC210052171r;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class HandleBattleBgImageParamModelSerialImpl extends SerializableObjectBase<InterfaceC210052171r> implements InterfaceC210052171r, C07WH {
    public String bottomBgImage;
    public boolean isAnim;
    public String topBgImage;
    public String wholeBgImage;

    @Override // X.InterfaceC210052171r
    public String getBottomBgImage() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210052171r.LJJ.getClass();
        return (String) dataNode.get(C17TO.LIZJ, "");
    }

    @Override // X.InterfaceC210052171r
    public String getTopBgImage() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210052171r.LJJ.getClass();
        return (String) dataNode.get(C17TO.LIZIZ, "");
    }

    @Override // X.InterfaceC210052171r
    public String getWholeBgImage() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210052171r.LJJ.getClass();
        return (String) dataNode.get(C17TO.LIZLLL, "");
    }

    @Override // X.InterfaceC210052171r
    public boolean isAnim() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210052171r.LJJ.getClass();
        return ((Boolean) dataNode.get(C17TO.LJ, Boolean.FALSE)).booleanValue();
    }

    public void setAnim(boolean z) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210052171r.LJJ.getClass();
        dataNode.set(C17TO.LJ, Boolean.valueOf(z));
    }

    public void setBottomBgImage(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC210052171r.LJJ.getClass();
        dataNode.set(C17TO.LIZJ, value);
    }

    public void setTopBgImage(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC210052171r.LJJ.getClass();
        dataNode.set(C17TO.LIZIZ, value);
    }

    public void setWholeBgImage(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC210052171r.LJJ.getClass();
        dataNode.set(C17TO.LIZLLL, value);
    }
}
