package com.bytedance.android.livesdk.gift.configmodel;

import X.C07WH;
import X.C1638050scS;
import X.InterfaceC1638040scR;
import com.bytedance.revenue.platform.api.core.List_jvmAndroidSharedKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public class TrayComboAnimationConfigSerialImpl extends SerializableObjectBase<InterfaceC1638040scR> implements InterfaceC1638040scR, C07WH {
    public final long duration;
    public final List<Integer> keyNumbers;

    @Override // X.InterfaceC1638040scR
    public long getDuration() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1638040scR.LLJLL.getClass();
        return ((Long) dataNode.get(C1638050scS.LIZJ, 2L)).longValue();
    }

    @Override // X.InterfaceC1638040scR
    public List<Integer> getKeyNumbers() {
        List listKmpListOf = List_jvmAndroidSharedKt.kmpListOf(new Integer[0]);
        FlexDataNode dataNode = getDataNode();
        InterfaceC1638040scR.LLJLL.getClass();
        return (List) dataNode.get(C1638050scS.LIZIZ, listKmpListOf);
    }
}
