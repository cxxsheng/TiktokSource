package com.bytedance.android.livesdk.gift.configmodel;

import X.C07WH;
import X.C1643420sl7;
import X.InterfaceC1643410sl6;
import com.bytedance.revenue.platform.api.core.List_jvmAndroidSharedKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public class NewGiftShowNowConfigSerialImpl extends SerializableObjectBase<InterfaceC1643410sl6> implements InterfaceC1643410sl6, C07WH {
    public final boolean enable;
    public final List<Integer> notSupportAssetType;
    public final List<Long> notSupportGiftId;
    public final List<Integer> notSupportGiftType;

    @Override // X.InterfaceC1643410sl6
    public boolean getEnable() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643410sl6.LLJLIL.getClass();
        return ((Boolean) dataNode.get(C1643420sl7.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC1643410sl6
    public List<Long> getNotSupportGiftId() {
        List listKmpListOf = List_jvmAndroidSharedKt.kmpListOf(new Long[0]);
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643410sl6.LLJLIL.getClass();
        return (List) dataNode.get(C1643420sl7.LJ, listKmpListOf);
    }

    @Override // X.InterfaceC1643410sl6
    public List<Integer> getNotSupportAssetType() {
        List listKmpListOf = List_jvmAndroidSharedKt.kmpListOf(15);
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643410sl6.LLJLIL.getClass();
        return (List) dataNode.get(C1643420sl7.LIZLLL, listKmpListOf);
    }

    @Override // X.InterfaceC1643410sl6
    public List<Integer> getNotSupportGiftType() {
        List listKmpListOf = List_jvmAndroidSharedKt.kmpListOf(13);
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643410sl6.LLJLIL.getClass();
        return (List) dataNode.get(C1643420sl7.LIZJ, listKmpListOf);
    }
}
