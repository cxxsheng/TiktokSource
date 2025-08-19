package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C2555709tA;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IMultiTeamInfoFlexImpl extends FlexModelBase<IMultiTeamInfo> implements IMultiTeamInfo, C07WH {
    public final List<String> anchorUidList;

    public IMultiTeamInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IMultiTeamInfo.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IMultiTeamInfo
    public List<String> getAnchorUidList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IMultiTeamInfo.Companion.getClass();
        List list = (List) dataNode.get(C2555709tA.LIZIZ, arrayList);
        if (list == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().toString());
        }
        return arrayList2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IMultiTeamInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IMultiTeamInfo.Companion.getClass();
        dataNode.initWith(reader, C2555709tA.LIZJ);
    }
}
