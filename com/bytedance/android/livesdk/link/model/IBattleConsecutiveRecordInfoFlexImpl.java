package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVE;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleConsecutiveRecordInfoFlexImpl extends FlexModelBase<IBattleConsecutiveRecordInfo> implements IBattleConsecutiveRecordInfo, C07WH {
    public final int battleResultType;
    public final long consecutiveCount;

    public IBattleConsecutiveRecordInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleConsecutiveRecordInfo.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConsecutiveRecordInfo
    public int getBattleResultType() {
        FlexDataNode dataNode = getDataNode();
        IBattleConsecutiveRecordInfo.Companion.getClass();
        return ((Integer) dataNode.get(C0AVE.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConsecutiveRecordInfo
    public long getConsecutiveCount() {
        FlexDataNode dataNode = getDataNode();
        IBattleConsecutiveRecordInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AVE.LIZJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleConsecutiveRecordInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleConsecutiveRecordInfo.Companion.getClass();
        dataNode.initWith(reader, C0AVE.LIZLLL);
    }
}
