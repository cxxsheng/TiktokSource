package com.bytedance.android.live.profit.dress;

import X.C07WH;
import X.C21097017aP;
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
/* loaded from: classes39.dex */
public class IDressListResponseFlexImpl extends FlexModelBase<IDressListResponse> implements IDressListResponse, C07WH {
    public final List<IDressModelWrapper> dressList;
    public final String version;

    public IDressListResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IDressListResponse.class));
    }

    @Override // com.bytedance.android.live.profit.dress.IDressListResponse
    public List<IDressModelWrapper> getDressList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IDressListResponse.Companion.getClass();
        return (List) dataNode.get(C21097017aP.LIZJ, arrayList);
    }

    @Override // com.bytedance.android.live.profit.dress.IDressListResponse
    public String getVersion() {
        FlexDataNode dataNode = getDataNode();
        IDressListResponse.Companion.getClass();
        return (String) dataNode.get(C21097017aP.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IDressListResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IDressListResponse.Companion.getClass();
        dataNode.initWith(reader, C21097017aP.LIZLLL);
    }
}
