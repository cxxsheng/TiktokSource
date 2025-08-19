package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C1640790sgs;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public class ExtraEffectInfoFlexImpl extends FlexModelBase<ExtraEffectInfo> implements ExtraEffectInfo, C07WH {
    public final long assetId;
    public final int displayFrom;

    public ExtraEffectInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ExtraEffectInfo.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.ExtraEffectInfo
    public long getAssetId() {
        FlexDataNode dataNode = getDataNode();
        ExtraEffectInfo.Companion.getClass();
        return ((Long) dataNode.get(C1640790sgs.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.ExtraEffectInfo
    public int getDisplayFrom() {
        FlexDataNode dataNode = getDataNode();
        ExtraEffectInfo.Companion.getClass();
        return ((Integer) dataNode.get(C1640790sgs.LIZJ, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtraEffectInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ExtraEffectInfo.Companion.getClass();
        dataNode.initWith(reader, C1640790sgs.LIZLLL);
    }
}
