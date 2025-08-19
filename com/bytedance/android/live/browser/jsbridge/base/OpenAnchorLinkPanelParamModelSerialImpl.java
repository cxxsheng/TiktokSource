package com.bytedance.android.live.browser.jsbridge.base;

import X.C07WH;
import X.C172V;
import X.C21077117Ti;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class OpenAnchorLinkPanelParamModelSerialImpl extends SerializableObjectBase<C172V> implements C172V, C07WH {
    public int panel_type;

    @Override // X.C172V
    public int getPanel_type() {
        FlexDataNode dataNode = getDataNode();
        C172V.LJJIIZ.getClass();
        return ((Integer) dataNode.get(C21077117Ti.LIZIZ, 0)).intValue();
    }

    public void setPanel_type(int i) {
        FlexDataNode dataNode = getDataNode();
        C172V.LJJIIZ.getClass();
        dataNode.set(C21077117Ti.LIZIZ, Integer.valueOf(i));
    }
}
