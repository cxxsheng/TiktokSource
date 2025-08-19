package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AWM;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleSelfSettingRateFlexImpl extends FlexModelBase<IBattleSelfSettingRate> implements IBattleSelfSettingRate, C07WH {
    public final long pkGiftRate;
    public final long pkLikeRate;
    public final String pkSetUid;
    public final long pkTicketRate;
    public final long pkUVRate;
    public final long pkVIPRate;
    public final long pkValueType;

    public IBattleSelfSettingRateFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleSelfSettingRate.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate
    public long getPkGiftRate() {
        FlexDataNode dataNode = getDataNode();
        IBattleSelfSettingRate.Companion.getClass();
        return ((Long) dataNode.get(C0AWM.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate
    public long getPkLikeRate() {
        FlexDataNode dataNode = getDataNode();
        IBattleSelfSettingRate.Companion.getClass();
        return ((Long) dataNode.get(C0AWM.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate
    public String getPkSetUid() {
        FlexDataNode dataNode = getDataNode();
        IBattleSelfSettingRate.Companion.getClass();
        Long l = (Long) dataNode.get(C0AWM.LJII, 0L);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate
    public long getPkTicketRate() {
        FlexDataNode dataNode = getDataNode();
        IBattleSelfSettingRate.Companion.getClass();
        return ((Long) dataNode.get(C0AWM.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate
    public long getPkUVRate() {
        FlexDataNode dataNode = getDataNode();
        IBattleSelfSettingRate.Companion.getClass();
        return ((Long) dataNode.get(C0AWM.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate
    public long getPkVIPRate() {
        FlexDataNode dataNode = getDataNode();
        IBattleSelfSettingRate.Companion.getClass();
        return ((Long) dataNode.get(C0AWM.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate
    public long getPkValueType() {
        FlexDataNode dataNode = getDataNode();
        IBattleSelfSettingRate.Companion.getClass();
        return ((Long) dataNode.get(C0AWM.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleSelfSettingRateFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleSelfSettingRate.Companion.getClass();
        dataNode.initWith(reader, C0AWM.LJIIIIZZ);
    }
}
