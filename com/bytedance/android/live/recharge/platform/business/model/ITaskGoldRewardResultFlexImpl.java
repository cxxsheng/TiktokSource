package com.bytedance.android.live.recharge.platform.business.model;

import X.C07WH;
import X.C21172517ma;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ITaskGoldRewardResultFlexImpl extends FlexModelBase<ITaskGoldRewardResult> implements ITaskGoldRewardResult, C07WH {
    public final String displayText;

    public ITaskGoldRewardResultFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ITaskGoldRewardResult.class));
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.ITaskGoldRewardResult
    public String getDisplayText() {
        FlexDataNode dataNode = getDataNode();
        ITaskGoldRewardResult.Companion.getClass();
        return (String) dataNode.get(C21172517ma.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ITaskGoldRewardResultFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ITaskGoldRewardResult.Companion.getClass();
        dataNode.initWith(reader, C21172517ma.LIZJ);
    }
}
