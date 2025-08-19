package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AWD;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IReserveRecordResponseFlexImpl extends FlexModelBase<IReserveRecordResponse> implements IReserveRecordResponse, C07WH {
    public final boolean isEnd;
    public final String nextOffSetId;
    public final List<IReserveRecord> recordList;

    public IReserveRecordResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IReserveRecordResponse.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IReserveRecordResponse
    public String getNextOffSetId() {
        FlexDataNode dataNode = getDataNode();
        IReserveRecordResponse.Companion.getClass();
        return (String) dataNode.get(C0AWD.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IReserveRecordResponse
    public List<IReserveRecord> getRecordList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IReserveRecordResponse.Companion.getClass();
        return (List) dataNode.get(C0AWD.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IReserveRecordResponse
    public boolean isEnd() {
        FlexDataNode dataNode = getDataNode();
        IReserveRecordResponse.Companion.getClass();
        return ((Boolean) dataNode.get(C0AWD.LIZLLL, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IReserveRecordResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IReserveRecordResponse.Companion.getClass();
        dataNode.initWith(reader, C0AWD.LJ);
    }
}
