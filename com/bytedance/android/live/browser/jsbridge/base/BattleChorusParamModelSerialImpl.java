package com.bytedance.android.live.browser.jsbridge.base;

import X.C07WH;
import X.C171W;
import X.C21076917Tg;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class BattleChorusParamModelSerialImpl extends SerializableObjectBase<C171W> implements C171W, C07WH {
    public int type;

    @Override // X.C171W
    public int getType() {
        FlexDataNode dataNode = getDataNode();
        C171W.LJIJ.getClass();
        return ((Integer) dataNode.get(C21076917Tg.LIZIZ, 0)).intValue();
    }

    public void setType(int i) {
        FlexDataNode dataNode = getDataNode();
        C171W.LJIJ.getClass();
        dataNode.set(C21076917Tg.LIZIZ, Integer.valueOf(i));
    }
}
