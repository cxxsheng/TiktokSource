package com.bytedance.android.livesdk.config;

import X.C07WH;
import X.C264350AHm;
import X.InterfaceC264390AHq;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class LiveGiftCleanOptConfigSerialImpl extends SerializableObjectBase<InterfaceC264390AHq> implements InterfaceC264390AHq, C07WH {
    public final boolean enable;
    public final boolean enableChangeUseTime;

    @Override // X.InterfaceC264390AHq
    public boolean getEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC264390AHq.LLJILLL.getClass();
        return ((Boolean) dataNode.get(C264350AHm.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC264390AHq
    public boolean getEnableChangeUseTime() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC264390AHq.LLJILLL.getClass();
        return ((Boolean) dataNode.get(C264350AHm.LIZJ, bool)).booleanValue();
    }
}
