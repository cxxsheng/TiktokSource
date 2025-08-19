package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AU5;
import com.bytedance.android.livesdk.link.model.IBattleMode;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleModeFlexImpl extends FlexModelBase<IBattleMode> implements IBattleMode, C07WH {
    public final int mode;
    public final IBattleMode.IStealTowerData stealTowerData;
    public NullableCachedModelProperty<IBattleMode.IStealTowerData> stealTowerDataDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IBattleMode
    public IBattleMode.IStealTowerData getStealTowerData() {
        return this.stealTowerDataDelegate.getValue();
    }

    public IBattleModeFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleMode.class));
        IBattleMode.Companion.getClass();
        this.stealTowerDataDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AU5.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMode
    public int getMode() {
        FlexDataNode dataNode = getDataNode();
        IBattleMode.Companion.getClass();
        return ((Integer) dataNode.get(C0AU5.LIZIZ, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleModeFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleMode.Companion.getClass();
        this.stealTowerDataDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AU5.LIZJ, null);
        getDataNode().initWith(reader, C0AU5.LIZLLL);
    }
}
