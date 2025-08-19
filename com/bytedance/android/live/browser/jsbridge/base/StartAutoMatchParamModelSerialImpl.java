package com.bytedance.android.live.browser.jsbridge.base;

import X.C07WH;
import X.C17TR;
import X.InterfaceC210071172k;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class StartAutoMatchParamModelSerialImpl extends SerializableObjectBase<InterfaceC210071172k> implements InterfaceC210071172k, C07WH {
    public String activityType;
    public String extra;
    public int matchStyleType;
    public int matchType;
    public int scene;
    public String source;

    @Override // X.InterfaceC210071172k
    public String getActivityType() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210071172k.LJJIJIL.getClass();
        return (String) dataNode.get(C17TR.LJ, "");
    }

    @Override // X.InterfaceC210071172k
    public String getExtra() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210071172k.LJJIJIL.getClass();
        return (String) dataNode.get(C17TR.LJI, "");
    }

    @Override // X.InterfaceC210071172k
    public int getMatchStyleType() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210071172k.LJJIJIL.getClass();
        return ((Integer) dataNode.get(C17TR.LIZJ, 0)).intValue();
    }

    @Override // X.InterfaceC210071172k
    public int getMatchType() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210071172k.LJJIJIL.getClass();
        return ((Integer) dataNode.get(C17TR.LIZIZ, 0)).intValue();
    }

    @Override // X.InterfaceC210071172k
    public int getScene() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210071172k.LJJIJIL.getClass();
        return ((Integer) dataNode.get(C17TR.LIZLLL, 0)).intValue();
    }

    @Override // X.InterfaceC210071172k
    public String getSource() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210071172k.LJJIJIL.getClass();
        return (String) dataNode.get(C17TR.LJFF, "");
    }

    public void setActivityType(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC210071172k.LJJIJIL.getClass();
        dataNode.set(C17TR.LJ, value);
    }

    public void setExtra(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC210071172k.LJJIJIL.getClass();
        dataNode.set(C17TR.LJI, value);
    }

    public void setMatchStyleType(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210071172k.LJJIJIL.getClass();
        dataNode.set(C17TR.LIZJ, Integer.valueOf(i));
    }

    public void setMatchType(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210071172k.LJJIJIL.getClass();
        dataNode.set(C17TR.LIZIZ, Integer.valueOf(i));
    }

    public void setScene(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210071172k.LJJIJIL.getClass();
        dataNode.set(C17TR.LIZLLL, Integer.valueOf(i));
    }

    public void setSource(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC210071172k.LJJIJIL.getClass();
        dataNode.set(C17TR.LJFF, value);
    }
}
