package com.bytedance.android.live.profit.fansclub.backend;

import X.C07WH;
import X.C17XS;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IFansclubParticipateIncentiveFlexImpl extends FlexModelBase<IFansclubParticipateIncentive> implements IFansclubParticipateIncentive, C07WH {
    public final String awardUnit;
    public final Long goldCoinsCount;

    public IFansclubParticipateIncentiveFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IFansclubParticipateIncentive.class));
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IFansclubParticipateIncentive
    public String getAwardUnit() {
        FlexDataNode dataNode = getDataNode();
        IFansclubParticipateIncentive.Companion.getClass();
        return (String) dataNode.get(C17XS.LIZJ, null);
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IFansclubParticipateIncentive
    public Long getGoldCoinsCount() {
        FlexDataNode dataNode = getDataNode();
        IFansclubParticipateIncentive.Companion.getClass();
        return (Long) dataNode.get(C17XS.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IFansclubParticipateIncentiveFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IFansclubParticipateIncentive.Companion.getClass();
        dataNode.initWith(reader, C17XS.LIZLLL);
    }
}
