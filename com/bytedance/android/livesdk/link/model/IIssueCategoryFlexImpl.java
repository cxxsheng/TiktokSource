package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0ADB;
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
public class IIssueCategoryFlexImpl extends FlexModelBase<IIssueCategory> implements IIssueCategory, C07WH {
    public final String category;
    public final List<String> issues;

    public IIssueCategoryFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IIssueCategory.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IIssueCategory
    public String getCategory() {
        FlexDataNode dataNode = getDataNode();
        IIssueCategory.Companion.getClass();
        return (String) dataNode.get(C0ADB.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IIssueCategory
    public List<String> getIssues() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IIssueCategory.Companion.getClass();
        return (List) dataNode.get(C0ADB.LIZJ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IIssueCategoryFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IIssueCategory.Companion.getClass();
        dataNode.initWith(reader, C0ADB.LIZLLL);
    }
}
