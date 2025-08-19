package com.bytedance.android.live.liveinteract.plantform.model;

import X.C07WH;
import X.C264740AIz;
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
public class IListSearchDataFlexImpl extends FlexModelBase<IListSearchData> implements IListSearchData, C07WH {
    public final boolean hasMore;
    public final List<IListSearchUser> users;

    public IListSearchDataFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IListSearchData.class));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IListSearchData
    public boolean getHasMore() {
        FlexDataNode dataNode = getDataNode();
        IListSearchData.Companion.getClass();
        return ((Boolean) dataNode.get(C264740AIz.LIZJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IListSearchData
    public List<IListSearchUser> getUsers() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IListSearchData.Companion.getClass();
        return (List) dataNode.get(C264740AIz.LIZIZ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IListSearchDataFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IListSearchData.Companion.getClass();
        dataNode.initWith(reader, C264740AIz.LIZLLL);
    }
}
