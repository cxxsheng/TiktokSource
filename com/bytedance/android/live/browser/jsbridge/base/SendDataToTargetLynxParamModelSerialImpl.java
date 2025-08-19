package com.bytedance.android.live.browser.jsbridge.base;

import X.C07WH;
import X.C17TH;
import X.InterfaceC210046171l;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class SendDataToTargetLynxParamModelSerialImpl extends SerializableObjectBase<InterfaceC210046171l> implements InterfaceC210046171l, C07WH {
    public String data;
    public String from;
    public List<String> to;

    @Override // X.InterfaceC210046171l
    public String getData() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210046171l.LJJIJ.getClass();
        return (String) dataNode.get(C17TH.LIZLLL, "");
    }

    @Override // X.InterfaceC210046171l
    public String getFrom() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210046171l.LJJIJ.getClass();
        return (String) dataNode.get(C17TH.LIZIZ, "");
    }

    @Override // X.InterfaceC210046171l
    public List<String> getTo() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        InterfaceC210046171l.LJJIJ.getClass();
        return (List) dataNode.get(C17TH.LIZJ, arrayList);
    }

    public void setData(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC210046171l.LJJIJ.getClass();
        dataNode.set(C17TH.LIZLLL, value);
    }

    public void setFrom(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC210046171l.LJJIJ.getClass();
        dataNode.set(C17TH.LIZIZ, value);
    }

    public void setTo(List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC210046171l.LJJIJ.getClass();
        dataNode.set(C17TH.LIZJ, value);
    }
}
