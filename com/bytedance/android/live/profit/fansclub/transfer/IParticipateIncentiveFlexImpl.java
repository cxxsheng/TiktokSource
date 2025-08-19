package com.bytedance.android.live.profit.fansclub.transfer;

import X.C07WH;
import X.C17XQ;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IParticipateIncentiveFlexImpl extends FlexModelBase<IParticipateIncentive> implements IParticipateIncentive, C07WH {
    public final String awardUnit;
    public final long goldCoinsCount;

    public IParticipateIncentiveFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IParticipateIncentive.class));
    }

    @Override // com.bytedance.android.live.profit.fansclub.transfer.IParticipateIncentive
    public String getAwardUnit() {
        FlexDataNode dataNode = getDataNode();
        IParticipateIncentive.Companion.getClass();
        return (String) dataNode.get(C17XQ.LIZJ, null);
    }

    @Override // com.bytedance.android.live.profit.fansclub.transfer.IParticipateIncentive
    public long getGoldCoinsCount() {
        FlexDataNode dataNode = getDataNode();
        IParticipateIncentive.Companion.getClass();
        return ((Long) dataNode.get(C17XQ.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IParticipateIncentiveFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IParticipateIncentive.Companion.getClass();
        dataNode.initWith(reader, C17XQ.LIZLLL);
    }
}
