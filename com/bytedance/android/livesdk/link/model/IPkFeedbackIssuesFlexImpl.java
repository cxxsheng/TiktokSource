package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AU7;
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
public class IPkFeedbackIssuesFlexImpl extends FlexModelBase<IPkFeedbackIssues> implements IPkFeedbackIssues, C07WH {
    public final List<IIssueCategoryV2> issuesList;

    public IPkFeedbackIssuesFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPkFeedbackIssues.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkFeedbackIssues
    public List<IIssueCategoryV2> getIssuesList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IPkFeedbackIssues.Companion.getClass();
        return (List) dataNode.get(C0AU7.LIZIZ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPkFeedbackIssuesFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IPkFeedbackIssues.Companion.getClass();
        dataNode.initWith(reader, C0AU7.LIZJ);
    }
}
