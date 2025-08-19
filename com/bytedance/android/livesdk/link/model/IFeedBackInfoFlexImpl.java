package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268260AWn;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IFeedBackInfoFlexImpl extends FlexModelBase<IFeedBackInfo> implements IFeedBackInfo, C07WH {
    public final Long feedbackId;
    public final IFeedBackQuestion question;
    public CachedModelProperty<IFeedBackQuestion> questionDelegate;
    public final Long updateTime;

    @Override // com.bytedance.android.livesdk.link.model.IFeedBackInfo
    public IFeedBackQuestion getQuestion() {
        return this.questionDelegate.getValue();
    }

    public IFeedBackInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IFeedBackInfo.class));
        IFeedBackInfo.Companion.getClass();
        this.questionDelegate = new CachedModelProperty<>(getDataNode(), C268260AWn.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IFeedBackInfo
    public Long getFeedbackId() {
        FlexDataNode dataNode = getDataNode();
        IFeedBackInfo.Companion.getClass();
        return (Long) dataNode.get(C268260AWn.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IFeedBackInfo
    public Long getUpdateTime() {
        FlexDataNode dataNode = getDataNode();
        IFeedBackInfo.Companion.getClass();
        return (Long) dataNode.get(C268260AWn.LIZJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IFeedBackInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IFeedBackInfo.Companion.getClass();
        this.questionDelegate = new CachedModelProperty<>(getDataNode(), C268260AWn.LIZLLL, null);
        getDataNode().initWith(reader, C268260AWn.LJ);
    }
}
