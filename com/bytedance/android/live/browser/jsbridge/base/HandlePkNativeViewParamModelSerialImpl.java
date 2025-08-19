package com.bytedance.android.live.browser.jsbridge.base;

import X.C07WH;
import X.C172Z;
import X.C17TD;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class HandlePkNativeViewParamModelSerialImpl extends SerializableObjectBase<C172Z> implements C172Z, C07WH {
    public List<String> data;
    public int play_widget_type;
    public int type;

    @Override // X.C172Z
    public List<String> getData() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        C172Z.LJJIFFI.getClass();
        return (List) dataNode.get(C17TD.LIZJ, arrayList);
    }

    @Override // X.C172Z
    public int getPlay_widget_type() {
        FlexDataNode dataNode = getDataNode();
        C172Z.LJJIFFI.getClass();
        return ((Integer) dataNode.get(C17TD.LIZLLL, 0)).intValue();
    }

    @Override // X.C172Z
    public int getType() {
        FlexDataNode dataNode = getDataNode();
        C172Z.LJJIFFI.getClass();
        return ((Integer) dataNode.get(C17TD.LIZIZ, 0)).intValue();
    }

    public void setData(List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        C172Z.LJJIFFI.getClass();
        dataNode.set(C17TD.LIZJ, value);
    }

    public void setPlay_widget_type(int i) {
        FlexDataNode dataNode = getDataNode();
        C172Z.LJJIFFI.getClass();
        dataNode.set(C17TD.LIZLLL, Integer.valueOf(i));
    }

    public void setType(int i) {
        FlexDataNode dataNode = getDataNode();
        C172Z.LJJIFFI.getClass();
        dataNode.set(C17TD.LIZIZ, Integer.valueOf(i));
    }
}
