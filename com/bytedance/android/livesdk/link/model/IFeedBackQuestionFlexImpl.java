package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268270AWo;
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
public class IFeedBackQuestionFlexImpl extends FlexModelBase<IFeedBackQuestion> implements IFeedBackQuestion, C07WH {
    public final List<IFeedBackInfoOption> options;
    public final Long questionId;
    public final String questionKey;
    public final String questionText;
    public final long type;

    public IFeedBackQuestionFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IFeedBackQuestion.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IFeedBackQuestion
    public List<IFeedBackInfoOption> getOptions() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IFeedBackQuestion.Companion.getClass();
        return (List) dataNode.get(C268270AWo.LJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IFeedBackQuestion
    public Long getQuestionId() {
        FlexDataNode dataNode = getDataNode();
        IFeedBackQuestion.Companion.getClass();
        return (Long) dataNode.get(C268270AWo.LJFF, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IFeedBackQuestion
    public String getQuestionKey() {
        FlexDataNode dataNode = getDataNode();
        IFeedBackQuestion.Companion.getClass();
        return (String) dataNode.get(C268270AWo.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IFeedBackQuestion
    public String getQuestionText() {
        FlexDataNode dataNode = getDataNode();
        IFeedBackQuestion.Companion.getClass();
        return (String) dataNode.get(C268270AWo.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IFeedBackQuestion
    public long getType() {
        FlexDataNode dataNode = getDataNode();
        IFeedBackQuestion.Companion.getClass();
        return ((Long) dataNode.get(C268270AWo.LIZLLL, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IFeedBackQuestionFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IFeedBackQuestion.Companion.getClass();
        dataNode.initWith(reader, C268270AWo.LJI);
    }
}
