package com.bytedance.android.live.browser.jsbridge.base;

import X.C07WH;
import X.C172R;
import X.C21077017Th;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ModifyAnchorTopOffsetParamModelSerialImpl extends SerializableObjectBase<C172R> implements C172R, C07WH {
    public int offset;

    @Override // X.C172R
    public int getOffset() {
        FlexDataNode dataNode = getDataNode();
        C172R.LJJII.getClass();
        return ((Integer) dataNode.get(C21077017Th.LIZIZ, 0)).intValue();
    }

    public void setOffset(int i) {
        FlexDataNode dataNode = getDataNode();
        C172R.LJJII.getClass();
        dataNode.set(C21077017Th.LIZIZ, Integer.valueOf(i));
    }
}
