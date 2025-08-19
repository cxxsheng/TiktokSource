package com.bytedance.android.live.recharge.platform.model;

import X.C07WH;
import X.C17ZS;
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
/* loaded from: classes39.dex */
public class DiamondExtraListResultFlexImpl extends FlexModelBase<DiamondExtraListResult> implements DiamondExtraListResult, C07WH {
    public final List<DiamondExtraInfo> diamondExtraList;

    public DiamondExtraListResultFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(DiamondExtraListResult.class));
    }

    @Override // com.bytedance.android.live.recharge.platform.model.DiamondExtraListResult
    public List<DiamondExtraInfo> getDiamondExtraList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        DiamondExtraListResult.Companion.getClass();
        return (List) dataNode.get(C17ZS.LIZIZ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiamondExtraListResultFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        DiamondExtraListResult.Companion.getClass();
        dataNode.initWith(reader, C17ZS.LIZJ);
    }
}
