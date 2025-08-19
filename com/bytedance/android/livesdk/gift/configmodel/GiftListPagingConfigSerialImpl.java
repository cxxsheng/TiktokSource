package com.bytedance.android.livesdk.gift.configmodel;

import X.C07WH;
import X.C21206017rz;
import X.InterfaceC1652580szt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.revenue.platform.api.core.MapKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;
import kotlin.TuplesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class GiftListPagingConfigSerialImpl extends SerializableObjectBase<InterfaceC1652580szt> implements InterfaceC1652580szt, C07WH {
    public final int autoRequestIntervalSecond;
    public final Map<String, Integer> countPerPageMap;
    public final boolean enable;
    public final boolean enableAutoRequest;

    @Override // X.InterfaceC1652580szt
    public int getAutoRequestIntervalSecond() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1652580szt.LLJJLIIIJLLLLLLLZ.getClass();
        return ((Integer) dataNode.get(C21206017rz.LJ, 15)).intValue();
    }

    public boolean getEnable() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1652580szt.LLJJLIIIJLLLLLLLZ.getClass();
        return ((Boolean) dataNode.get(C21206017rz.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC1652580szt
    public boolean getEnableAutoRequest() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1652580szt.LLJJLIIIJLLLLLLLZ.getClass();
        return ((Boolean) dataNode.get(C21206017rz.LIZLLL, bool)).booleanValue();
    }

    @Override // X.InterfaceC1652580szt
    public Map<String, Integer> getCountPerPageMap() {
        Map mapKmpMapOf = MapKt.kmpMapOf(TuplesKt.to(ProfileManager.VERSION, 100), TuplesKt.to("15", 50));
        FlexDataNode dataNode = getDataNode();
        InterfaceC1652580szt.LLJJLIIIJLLLLLLLZ.getClass();
        return (Map) dataNode.get(C21206017rz.LIZJ, mapKmpMapOf);
    }
}
