package com.bytedance.android.live.browser.jsbridge.base;

import X.C07WH;
import X.C17TX;
import X.InterfaceC210263179u;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class UsePKTaskCardParamModelSerialImpl extends SerializableObjectBase<InterfaceC210263179u> implements InterfaceC210263179u, C07WH {
    public String card_value;
    public int item_card_type;

    public String getCard_value() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210263179u.LJJIJLIJ.getClass();
        return (String) dataNode.get(C17TX.LIZJ, "");
    }

    public int getItem_card_type() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210263179u.LJJIJLIJ.getClass();
        return ((Integer) dataNode.get(C17TX.LIZIZ, 0)).intValue();
    }

    public void setCard_value(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC210263179u.LJJIJLIJ.getClass();
        dataNode.set(C17TX.LIZJ, value);
    }

    public void setItem_card_type(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210263179u.LJJIJLIJ.getClass();
        dataNode.set(C17TX.LIZIZ, Integer.valueOf(i));
    }
}
