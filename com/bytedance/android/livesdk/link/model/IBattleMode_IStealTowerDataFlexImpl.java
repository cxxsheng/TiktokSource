package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AUC;
import com.bytedance.android.livesdk.link.model.IBattleMode;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleMode_IStealTowerDataFlexImpl extends FlexModelBase<IBattleMode.IStealTowerData> implements IBattleMode.IStealTowerData, C07WH {
    public final long triggerTime;

    public IBattleMode_IStealTowerDataFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleMode.IStealTowerData.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMode.IStealTowerData
    public long getTriggerTime() {
        FlexDataNode dataNode = getDataNode();
        IBattleMode.IStealTowerData.Companion.getClass();
        return ((Long) dataNode.get(C0AUC.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleMode_IStealTowerDataFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleMode.IStealTowerData.Companion.getClass();
        dataNode.initWith(reader, C0AUC.LIZJ);
    }
}
