package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268310AWs;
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
public class ILinkRecordsResponseFlexImpl extends FlexModelBase<ILinkRecordsResponse> implements ILinkRecordsResponse, C07WH {
    public final Boolean hasMoreQueryResult;
    public final String nextQueryIndex;
    public final List<ILinkRecord> records;

    public ILinkRecordsResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkRecordsResponse.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkRecordsResponse
    public Boolean getHasMoreQueryResult() {
        FlexDataNode dataNode = getDataNode();
        ILinkRecordsResponse.Companion.getClass();
        return (Boolean) dataNode.get(C268310AWs.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkRecordsResponse
    public String getNextQueryIndex() {
        FlexDataNode dataNode = getDataNode();
        ILinkRecordsResponse.Companion.getClass();
        return (String) dataNode.get(C268310AWs.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkRecordsResponse
    public List<ILinkRecord> getRecords() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkRecordsResponse.Companion.getClass();
        return (List) dataNode.get(C268310AWs.LIZIZ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkRecordsResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILinkRecordsResponse.Companion.getClass();
        dataNode.initWith(reader, C268310AWs.LJ);
    }
}
