package com.bytedance.android.live.browser.jsbridge.base;

import X.C07WH;
import X.C17TG;
import X.InterfaceC210065172e;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ObserveRevenueInteractDataParamModelSerialImpl extends SerializableObjectBase<InterfaceC210065172e> implements InterfaceC210065172e, C07WH {
    public List<String> tags;
    public int type;

    @Override // X.InterfaceC210065172e
    public List<String> getTags() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        InterfaceC210065172e.LJJIIJZLJL.getClass();
        return (List) dataNode.get(C17TG.LIZJ, arrayList);
    }

    @Override // X.InterfaceC210065172e
    public int getType() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210065172e.LJJIIJZLJL.getClass();
        return ((Integer) dataNode.get(C17TG.LIZIZ, 0)).intValue();
    }

    public void setTags(List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC210065172e.LJJIIJZLJL.getClass();
        dataNode.set(C17TG.LIZJ, value);
    }

    public void setType(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210065172e.LJJIIJZLJL.getClass();
        dataNode.set(C17TG.LIZIZ, Integer.valueOf(i));
    }
}
