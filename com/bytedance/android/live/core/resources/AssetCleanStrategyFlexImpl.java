package com.bytedance.android.live.core.resources;

import X.C07WH;
import X.C0AKM;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class AssetCleanStrategyFlexImpl extends FlexModelBase<AssetCleanStrategy> implements AssetCleanStrategy, C07WH {
    public final String assetType;
    public final int cleanType;
    public final long keepAliveTime;

    public AssetCleanStrategyFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(AssetCleanStrategy.class));
    }

    @Override // com.bytedance.android.live.core.resources.AssetCleanStrategy
    public String getAssetType() {
        FlexDataNode dataNode = getDataNode();
        AssetCleanStrategy.Companion.getClass();
        return (String) dataNode.get(C0AKM.LIZJ, "");
    }

    @Override // com.bytedance.android.live.core.resources.AssetCleanStrategy
    public int getCleanType() {
        FlexDataNode dataNode = getDataNode();
        AssetCleanStrategy.Companion.getClass();
        return ((Integer) dataNode.get(C0AKM.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.core.resources.AssetCleanStrategy
    public long getKeepAliveTime() {
        FlexDataNode dataNode = getDataNode();
        AssetCleanStrategy.Companion.getClass();
        return ((Long) dataNode.get(C0AKM.LIZLLL, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AssetCleanStrategyFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        AssetCleanStrategy.Companion.getClass();
        dataNode.initWith(reader, C0AKM.LJ);
    }
}
