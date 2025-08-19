package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVF;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleRecordsResponseFlexImpl extends FlexModelBase<IBattleRecordsResponse> implements IBattleRecordsResponse, C07WH {
    public final IBattleConsecutiveRecordInfo battleConsecutiveRecordInfo;
    public NullableCachedModelProperty<IBattleConsecutiveRecordInfo> battleConsecutiveRecordInfoDelegate;
    public final List<IBattleRecord> battleRecordList;
    public final String noRecordTip;
    public final Long offset;

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecordsResponse
    public IBattleConsecutiveRecordInfo getBattleConsecutiveRecordInfo() {
        return this.battleConsecutiveRecordInfoDelegate.getValue();
    }

    public IBattleRecordsResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleRecordsResponse.class));
        IBattleRecordsResponse.Companion.getClass();
        this.battleConsecutiveRecordInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVF.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecordsResponse
    public List<IBattleRecord> getBattleRecordList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleRecordsResponse.Companion.getClass();
        return (List) dataNode.get(C0AVF.LIZJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecordsResponse
    public String getNoRecordTip() {
        FlexDataNode dataNode = getDataNode();
        IBattleRecordsResponse.Companion.getClass();
        return (String) dataNode.get(C0AVF.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecordsResponse
    public Long getOffset() {
        FlexDataNode dataNode = getDataNode();
        IBattleRecordsResponse.Companion.getClass();
        return (Long) dataNode.get(C0AVF.LJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleRecordsResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleRecordsResponse.Companion.getClass();
        this.battleConsecutiveRecordInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVF.LIZIZ, null);
        getDataNode().initWith(reader, C0AVF.LJFF);
    }
}
