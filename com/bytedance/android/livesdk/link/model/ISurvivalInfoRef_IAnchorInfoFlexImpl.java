package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C260490A2q;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ISurvivalInfoRef_IAnchorInfoFlexImpl extends FlexModelBase<ISurvivalInfoRef$IAnchorInfo> implements ISurvivalInfoRef$IAnchorInfo, C07WH {
    public final int anchorStatus;

    public ISurvivalInfoRef_IAnchorInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ISurvivalInfoRef$IAnchorInfo.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ISurvivalInfoRef$IAnchorInfo
    public int getAnchorStatus() {
        FlexDataNode dataNode = getDataNode();
        ISurvivalInfoRef$IAnchorInfo.Companion.getClass();
        return ((Integer) dataNode.get(C260490A2q.LIZIZ, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ISurvivalInfoRef_IAnchorInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ISurvivalInfoRef$IAnchorInfo.Companion.getClass();
        dataNode.initWith(reader, C260490A2q.LIZJ);
    }
}
