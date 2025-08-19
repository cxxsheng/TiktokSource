package com.bytedance.android.live.revlink.impl.config;

import X.C07WH;
import X.C17TE;
import X.InterfaceC20885816hR;
import com.bytedance.revenue.platform.api.core.List_jvmAndroidSharedKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class LiveGiftAsyncSortConfigSerialImpl extends SerializableObjectBase<InterfaceC20885816hR> implements InterfaceC20885816hR, C07WH {
    public final boolean enable;
    public final boolean enablePk;
    public final boolean enablePkReset;
    public final List<Long> pkTimeToEnd;

    public boolean getEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20885816hR.LLD.getClass();
        return ((Boolean) dataNode.get(C17TE.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20885816hR
    public boolean getEnablePk() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20885816hR.LLD.getClass();
        return ((Boolean) dataNode.get(C17TE.LIZJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20885816hR
    public boolean getEnablePkReset() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20885816hR.LLD.getClass();
        return ((Boolean) dataNode.get(C17TE.LIZLLL, bool)).booleanValue();
    }

    @Override // X.InterfaceC20885816hR
    public List<Long> getPkTimeToEnd() {
        List listKmpListOf = List_jvmAndroidSharedKt.kmpListOf(30000L);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20885816hR.LLD.getClass();
        return (List) dataNode.get(C17TE.LJ, listKmpListOf);
    }
}
