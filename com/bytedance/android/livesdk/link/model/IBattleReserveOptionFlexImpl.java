package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268020AVp;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleReserveOptionFlexImpl extends FlexModelBase<IBattleReserveOption> implements IBattleReserveOption, C07WH {
    public final long reserveOptionId;
    public final String text;

    public IBattleReserveOptionFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleReserveOption.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveOption
    public long getReserveOptionId() {
        FlexDataNode dataNode = getDataNode();
        IBattleReserveOption.Companion.getClass();
        return ((Long) dataNode.get(C268020AVp.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveOption
    public String getText() {
        FlexDataNode dataNode = getDataNode();
        IBattleReserveOption.Companion.getClass();
        return (String) dataNode.get(C268020AVp.LIZJ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleReserveOptionFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleReserveOption.Companion.getClass();
        dataNode.initWith(reader, C268020AVp.LIZLLL);
    }
}
