package com.bytedance.android.livesdk.config;

import X.C07WH;
import X.C0ATM;
import X.InterfaceC1621620sBx;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class AssetManualCleanCacheConfigSerialImpl extends SerializableObjectBase<InterfaceC1621620sBx> implements InterfaceC1621620sBx, C07WH {
    public final long cleanGapIntervalSecond;
    public final boolean enable;
    public final int enterRoomWaitPushDurationSecond;
    public final long expireDurationSecond;
    public final int maxLoadingDurationSecond;
    public final int maxPushHintCount;
    public final int maxRoomMemberCount;
    public final int minAppStorageUsagePercentage;
    public final int minAssetCacheSize;

    @Override // X.InterfaceC1621620sBx
    public long getCleanGapIntervalSecond() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1621620sBx.LLJILJILJ.getClass();
        return ((Long) dataNode.get(C0ATM.LJII, 604800L)).longValue();
    }

    @Override // X.InterfaceC1621620sBx
    public boolean getEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1621620sBx.LLJILJILJ.getClass();
        return ((Boolean) dataNode.get(C0ATM.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC1621620sBx
    public int getEnterRoomWaitPushDurationSecond() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1621620sBx.LLJILJILJ.getClass();
        return ((Integer) dataNode.get(C0ATM.LJIIIZ, 10)).intValue();
    }

    @Override // X.InterfaceC1621620sBx
    public long getExpireDurationSecond() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1621620sBx.LLJILJILJ.getClass();
        return ((Long) dataNode.get(C0ATM.LIZJ, 604800L)).longValue();
    }

    @Override // X.InterfaceC1621620sBx
    public int getMaxLoadingDurationSecond() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1621620sBx.LLJILJILJ.getClass();
        return ((Integer) dataNode.get(C0ATM.LJI, 6)).intValue();
    }

    @Override // X.InterfaceC1621620sBx
    public int getMaxPushHintCount() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1621620sBx.LLJILJILJ.getClass();
        return ((Integer) dataNode.get(C0ATM.LJIIIIZZ, 100)).intValue();
    }

    @Override // X.InterfaceC1621620sBx
    public int getMaxRoomMemberCount() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1621620sBx.LLJILJILJ.getClass();
        return ((Integer) dataNode.get(C0ATM.LIZLLL, 100)).intValue();
    }

    @Override // X.InterfaceC1621620sBx
    public int getMinAppStorageUsagePercentage() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1621620sBx.LLJILJILJ.getClass();
        return ((Integer) dataNode.get(C0ATM.LJFF, 30)).intValue();
    }

    @Override // X.InterfaceC1621620sBx
    public int getMinAssetCacheSize() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1621620sBx.LLJILJILJ.getClass();
        return ((Integer) dataNode.get(C0ATM.LJ, 100)).intValue();
    }
}
