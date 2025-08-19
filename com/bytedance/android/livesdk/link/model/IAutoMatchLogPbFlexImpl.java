package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AUB;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAutoMatchLogPbFlexImpl extends FlexModelBase<IAutoMatchLogPb> implements IAutoMatchLogPb, C07WH {
    public final String imprId;

    public IAutoMatchLogPbFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAutoMatchLogPb.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchLogPb
    public String getImprId() {
        FlexDataNode dataNode = getDataNode();
        IAutoMatchLogPb.Companion.getClass();
        return (String) dataNode.get(C0AUB.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAutoMatchLogPbFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IAutoMatchLogPb.Companion.getClass();
        dataNode.initWith(reader, C0AUB.LIZJ);
    }
}
