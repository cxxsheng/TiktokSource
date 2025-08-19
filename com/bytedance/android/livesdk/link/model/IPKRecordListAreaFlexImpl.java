package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVX;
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
public class IPKRecordListAreaFlexImpl extends FlexModelBase<IPKRecordListArea> implements IPKRecordListArea, C07WH {
    public final String name;
    public final List<IPKRecord> records;

    public IPKRecordListAreaFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPKRecordListArea.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IPKRecordListArea
    public String getName() {
        FlexDataNode dataNode = getDataNode();
        IPKRecordListArea.Companion.getClass();
        return (String) dataNode.get(C0AVX.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IPKRecordListArea
    public List<IPKRecord> getRecords() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IPKRecordListArea.Companion.getClass();
        return (List) dataNode.get(C0AVX.LIZJ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPKRecordListAreaFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IPKRecordListArea.Companion.getClass();
        dataNode.initWith(reader, C0AVX.LIZLLL);
    }
}
