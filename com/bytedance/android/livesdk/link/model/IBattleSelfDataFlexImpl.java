package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AWO;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleSelfDataFlexImpl extends FlexModelBase<IBattleSelfData> implements IBattleSelfData, C07WH {
    public final long pkCustomDuration;
    public final long pkGiftValueLevel;
    public final long pkLikeLevel;
    public final long pkTicketLevel;
    public final long pkUVLevel;
    public final long pkVIPLevel;
    public final int pkValueType;

    public IBattleSelfDataFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleSelfData.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSelfData
    public long getPkCustomDuration() {
        FlexDataNode dataNode = getDataNode();
        IBattleSelfData.Companion.getClass();
        return ((Long) dataNode.get(C0AWO.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSelfData
    public long getPkGiftValueLevel() {
        FlexDataNode dataNode = getDataNode();
        IBattleSelfData.Companion.getClass();
        return ((Long) dataNode.get(C0AWO.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSelfData
    public long getPkLikeLevel() {
        FlexDataNode dataNode = getDataNode();
        IBattleSelfData.Companion.getClass();
        return ((Long) dataNode.get(C0AWO.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSelfData
    public long getPkTicketLevel() {
        FlexDataNode dataNode = getDataNode();
        IBattleSelfData.Companion.getClass();
        return ((Long) dataNode.get(C0AWO.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSelfData
    public long getPkUVLevel() {
        FlexDataNode dataNode = getDataNode();
        IBattleSelfData.Companion.getClass();
        return ((Long) dataNode.get(C0AWO.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSelfData
    public long getPkVIPLevel() {
        FlexDataNode dataNode = getDataNode();
        IBattleSelfData.Companion.getClass();
        return ((Long) dataNode.get(C0AWO.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSelfData
    public int getPkValueType() {
        FlexDataNode dataNode = getDataNode();
        IBattleSelfData.Companion.getClass();
        return ((Integer) dataNode.get(C0AWO.LJII, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleSelfDataFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleSelfData.Companion.getClass();
        dataNode.initWith(reader, C0AWO.LJIIIIZZ);
    }
}
