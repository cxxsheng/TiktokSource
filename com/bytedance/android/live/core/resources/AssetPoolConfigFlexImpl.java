package com.bytedance.android.live.core.resources;

import X.C07WH;
import X.C0AKD;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class AssetPoolConfigFlexImpl extends FlexModelBase<AssetPoolConfig> implements AssetPoolConfig, C07WH {
    public int cleanStrategy;
    public int maxSize;
    public int poolSize;

    public AssetPoolConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(AssetPoolConfig.class));
    }

    @Override // com.bytedance.android.live.core.resources.AssetPoolConfig
    public int getCleanStrategy() {
        FlexDataNode dataNode = getDataNode();
        AssetPoolConfig.Companion.getClass();
        return ((Integer) dataNode.get(C0AKD.LIZLLL, 0)).intValue();
    }

    @Override // com.bytedance.android.live.core.resources.AssetPoolConfig
    public int getMaxSize() {
        FlexDataNode dataNode = getDataNode();
        AssetPoolConfig.Companion.getClass();
        return ((Integer) dataNode.get(C0AKD.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.core.resources.AssetPoolConfig
    public int getPoolSize() {
        FlexDataNode dataNode = getDataNode();
        AssetPoolConfig.Companion.getClass();
        return ((Integer) dataNode.get(C0AKD.LIZJ, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AssetPoolConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        AssetPoolConfig.Companion.getClass();
        dataNode.initWith(reader, C0AKD.LJ);
    }

    @Override // com.bytedance.android.live.core.resources.AssetPoolConfig
    public void setCleanStrategy(int i) {
        FlexDataNode dataNode = getDataNode();
        AssetPoolConfig.Companion.getClass();
        dataNode.set(C0AKD.LIZLLL, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.core.resources.AssetPoolConfig
    public void setMaxSize(int i) {
        FlexDataNode dataNode = getDataNode();
        AssetPoolConfig.Companion.getClass();
        dataNode.set(C0AKD.LIZIZ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.core.resources.AssetPoolConfig
    public void setPoolSize(int i) {
        FlexDataNode dataNode = getDataNode();
        AssetPoolConfig.Companion.getClass();
        dataNode.set(C0AKD.LIZJ, Integer.valueOf(i));
    }
}
