package com.bytedance.android.live.recharge.model;

import X.C07WH;
import X.C21147317iW;
import X.InterfaceC21147417iX;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class NoPasswordFansConfigSerialImpl extends SerializableObjectBase<InterfaceC21147417iX> implements InterfaceC21147417iX, C07WH {
    public List<Long> giftIds;
    public int type;

    @Override // X.InterfaceC21147417iX
    public List<Long> getGiftIds() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        InterfaceC21147417iX.LJJL.getClass();
        return (List) dataNode.get(C21147317iW.LIZJ, arrayList);
    }

    @Override // X.InterfaceC21147417iX
    public int getType() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21147417iX.LJJL.getClass();
        return ((Integer) dataNode.get(C21147317iW.LIZIZ, 0)).intValue();
    }

    @Override // X.InterfaceC21147417iX
    public void setGiftIds(List<Long> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21147417iX.LJJL.getClass();
        dataNode.set(C21147317iW.LIZJ, value);
    }

    @Override // X.InterfaceC21147417iX
    public void setType(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21147417iX.LJJL.getClass();
        dataNode.set(C21147317iW.LIZIZ, Integer.valueOf(i));
    }
}
