package com.bytedance.android.livesdk.gift.configmodel;

import X.C07WH;
import X.C21142317hi;
import X.InterfaceC21142417hj;
import com.bytedance.revenue.platform.api.core.List_jvmAndroidSharedKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class DeviceStorageSettingSerialImpl extends SerializableObjectBase<InterfaceC21142417hj> implements InterfaceC21142417hj, C07WH {
    public final boolean enable;
    public final List<Long> rankArray;
    public final long refreshInterval;

    @Override // X.InterfaceC21142417hj
    public boolean getEnable() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21142417hj.LLJJJJJIL.getClass();
        return ((Boolean) dataNode.get(C21142317hi.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC21142417hj
    public long getRefreshInterval() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21142417hj.LLJJJJJIL.getClass();
        return ((Long) dataNode.get(C21142317hi.LIZLLL, 0L)).longValue();
    }

    @Override // X.InterfaceC21142417hj
    public List<Long> getRankArray() {
        List listKmpListOf = List_jvmAndroidSharedKt.kmpListOf(100L, 500L, 50000L);
        FlexDataNode dataNode = getDataNode();
        InterfaceC21142417hj.LLJJJJJIL.getClass();
        return (List) dataNode.get(C21142317hi.LIZJ, listKmpListOf);
    }
}
