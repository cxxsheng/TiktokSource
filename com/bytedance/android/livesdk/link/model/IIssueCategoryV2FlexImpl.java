package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AWE;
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
public class IIssueCategoryV2FlexImpl extends FlexModelBase<IIssueCategoryV2> implements IIssueCategoryV2, C07WH {
    public final int feedBackType;
    public final String issueContent;
    public final long reportSerialId;
    public final List<IIssueCategoryV2> subCategories;
    public final int subCategoryInputType;

    public IIssueCategoryV2FlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IIssueCategoryV2.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IIssueCategoryV2
    public int getFeedBackType() {
        FlexDataNode dataNode = getDataNode();
        IIssueCategoryV2.Companion.getClass();
        return ((Integer) dataNode.get(C0AWE.LJFF, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IIssueCategoryV2
    public String getIssueContent() {
        FlexDataNode dataNode = getDataNode();
        IIssueCategoryV2.Companion.getClass();
        return (String) dataNode.get(C0AWE.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IIssueCategoryV2
    public long getReportSerialId() {
        FlexDataNode dataNode = getDataNode();
        IIssueCategoryV2.Companion.getClass();
        return ((Long) dataNode.get(C0AWE.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IIssueCategoryV2
    public List<IIssueCategoryV2> getSubCategories() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IIssueCategoryV2.Companion.getClass();
        return (List) dataNode.get(C0AWE.LJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IIssueCategoryV2
    public int getSubCategoryInputType() {
        FlexDataNode dataNode = getDataNode();
        IIssueCategoryV2.Companion.getClass();
        return ((Integer) dataNode.get(C0AWE.LIZLLL, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IIssueCategoryV2FlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IIssueCategoryV2.Companion.getClass();
        dataNode.initWith(reader, C0AWE.LJI);
    }
}
