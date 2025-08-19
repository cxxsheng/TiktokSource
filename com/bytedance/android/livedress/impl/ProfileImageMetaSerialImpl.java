package com.bytedance.android.livedress.impl;

import X.C07WH;
import X.C21099717aq;
import X.InterfaceC21099617ap;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ProfileImageMetaSerialImpl extends SerializableObjectBase<InterfaceC21099617ap> implements InterfaceC21099617ap, C07WH {
    public int height;
    public int width;

    @Override // X.InterfaceC21099617ap
    public int getHeight() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21099617ap.LLIZ.getClass();
        return ((Integer) dataNode.get(C21099717aq.LIZJ, 0)).intValue();
    }

    @Override // X.InterfaceC21099617ap
    public int getWidth() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21099617ap.LLIZ.getClass();
        return ((Integer) dataNode.get(C21099717aq.LIZIZ, 0)).intValue();
    }

    public void setHeight(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21099617ap.LLIZ.getClass();
        dataNode.set(C21099717aq.LIZJ, Integer.valueOf(i));
    }

    public void setWidth(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21099617ap.LLIZ.getClass();
        dataNode.set(C21099717aq.LIZIZ, Integer.valueOf(i));
    }
}
