package com.bytedance.android.livesdk.configmodel;

import X.C07WH;
import X.C17TI;
import X.InterfaceC20886016hT;
import com.bytedance.revenue.platform.api.core.List_jvmAndroidSharedKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class LiveSceneGiftSyncConfigSerialImpl extends SerializableObjectBase<InterfaceC20886016hT> implements InterfaceC20886016hT, C07WH {
    public final boolean featureEnable;
    public final List<Long> pkTimeToEnd;
    public final boolean resetGiftAfterPk;

    @Override // X.InterfaceC20886016hT
    public boolean getFeatureEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20886016hT.LLJJ.getClass();
        return ((Boolean) dataNode.get(C17TI.LIZLLL, bool)).booleanValue();
    }

    @Override // X.InterfaceC20886016hT
    public List<Long> getPkTimeToEnd() {
        List listKmpListOf = List_jvmAndroidSharedKt.kmpListOf(new Long[0]);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20886016hT.LLJJ.getClass();
        return (List) dataNode.get(C17TI.LIZIZ, listKmpListOf);
    }

    @Override // X.InterfaceC20886016hT
    public boolean getResetGiftAfterPk() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20886016hT.LLJJ.getClass();
        return ((Boolean) dataNode.get(C17TI.LIZJ, bool)).booleanValue();
    }
}
