package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267810AUu;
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
public class ILinkerBanContentFlexImpl extends FlexModelBase<ILinkerBanContent> implements ILinkerBanContent, C07WH {
    public final int banType;
    public final List<IBanUser> banUsers;

    public ILinkerBanContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkerBanContent.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerBanContent
    public int getBanType() {
        FlexDataNode dataNode = getDataNode();
        ILinkerBanContent.Companion.getClass();
        return ((Integer) dataNode.get(C267810AUu.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerBanContent
    public List<IBanUser> getBanUsers() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkerBanContent.Companion.getClass();
        return (List) dataNode.get(C267810AUu.LIZIZ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkerBanContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILinkerBanContent.Companion.getClass();
        dataNode.initWith(reader, C267810AUu.LIZLLL);
    }
}
