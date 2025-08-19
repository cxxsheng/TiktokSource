package com.bytedance.android.live.browser.jsbridge.base;

import X.C07WH;
import X.C172X;
import X.C17TW;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class SetTeamTaskRunningParamModelSerialImpl extends SerializableObjectBase<C172X> implements C172X, C07WH {
    public boolean is_running;
    public String pk_expand_type;

    @Override // X.C172X
    public String getPk_expand_type() {
        FlexDataNode dataNode = getDataNode();
        C172X.LJJIJIIJIL.getClass();
        return (String) dataNode.get(C17TW.LIZJ, "");
    }

    @Override // X.C172X
    public boolean is_running() {
        FlexDataNode dataNode = getDataNode();
        C172X.LJJIJIIJIL.getClass();
        return ((Boolean) dataNode.get(C17TW.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    public void setPk_expand_type(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        C172X.LJJIJIIJIL.getClass();
        dataNode.set(C17TW.LIZJ, value);
    }

    public void set_running(boolean z) {
        FlexDataNode dataNode = getDataNode();
        C172X.LJJIJIIJIL.getClass();
        dataNode.set(C17TW.LIZIZ, Boolean.valueOf(z));
    }
}
