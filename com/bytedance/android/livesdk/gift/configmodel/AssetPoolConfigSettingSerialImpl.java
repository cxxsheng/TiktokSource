package com.bytedance.android.livesdk.gift.configmodel;

import X.C07WH;
import X.C21142217hh;
import X.InterfaceC21142017hf;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class AssetPoolConfigSettingSerialImpl extends SerializableObjectBase<InterfaceC21142017hf> implements InterfaceC21142017hf, C07WH {
    public final long onceRemoveSize;
    public final long poolExpireTime;
    public final int poolSize;
    public final int redLinePoolSize;

    @Override // X.InterfaceC21142017hf
    public long getOnceRemoveSize() {
        Long lValueOf = Long.valueOf(20480);
        FlexDataNode dataNode = getDataNode();
        InterfaceC21142017hf.LLJJIJIL.getClass();
        return ((Long) dataNode.get(C21142217hh.LIZLLL, lValueOf)).longValue();
    }

    @Override // X.InterfaceC21142017hf
    public long getPoolExpireTime() {
        Long lValueOf = Long.valueOf(60);
        FlexDataNode dataNode = getDataNode();
        InterfaceC21142017hf.LLJJIJIL.getClass();
        return ((Long) dataNode.get(C21142217hh.LJ, lValueOf)).longValue();
    }

    @Override // X.InterfaceC21142017hf
    public int getPoolSize() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21142017hf.LLJJIJIL.getClass();
        return ((Integer) dataNode.get(C21142217hh.LIZJ, 20480)).intValue();
    }

    @Override // X.InterfaceC21142017hf
    public int getRedLinePoolSize() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21142017hf.LLJJIJIL.getClass();
        return ((Integer) dataNode.get(C21142217hh.LIZIZ, 10485760)).intValue();
    }
}
