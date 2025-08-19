package com.bytedance.android.livesdk.gift.configmodel;

import X.C07WH;
import X.C21206117s0;
import X.InterfaceC1652530szo;
import com.bytedance.revenue.platform.api.core.MapKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;
import kotlin.Pair;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class AssetDownloadConfigSerialImpl extends SerializableObjectBase<InterfaceC1652530szo> implements InterfaceC1652530szo, C07WH {
    public final int downloadInterval;
    public final boolean downloadShowGiftEnable;
    public final Map<Integer, Integer> downloadSpecialRowConfig;
    public final int downloadSpecialRowDefaultSize;
    public final boolean downloadSpecialRowGiftEnable;

    @Override // X.InterfaceC1652530szo
    public int getDownloadInterval() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1652530szo.LLJJIJI.getClass();
        return ((Integer) dataNode.get(C21206117s0.LJFF, 1000)).intValue();
    }

    @Override // X.InterfaceC1652530szo
    public boolean getDownloadShowGiftEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1652530szo.LLJJIJI.getClass();
        return ((Boolean) dataNode.get(C21206117s0.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC1652530szo
    public Map<Integer, Integer> getDownloadSpecialRowConfig() {
        Map mapKmpMapOf = MapKt.kmpMapOf(new Pair[0]);
        FlexDataNode dataNode = getDataNode();
        InterfaceC1652530szo.LLJJIJI.getClass();
        return (Map) dataNode.get(C21206117s0.LIZLLL, mapKmpMapOf);
    }

    @Override // X.InterfaceC1652530szo
    public int getDownloadSpecialRowDefaultSize() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1652530szo.LLJJIJI.getClass();
        return ((Integer) dataNode.get(C21206117s0.LJ, 32)).intValue();
    }

    @Override // X.InterfaceC1652530szo
    public boolean getDownloadSpecialRowGiftEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1652530szo.LLJJIJI.getClass();
        return ((Boolean) dataNode.get(C21206117s0.LIZJ, bool)).booleanValue();
    }
}
