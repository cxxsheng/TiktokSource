package com.bytedance.android.live.liveinteract.plantform.model;

import X.C07WH;
import X.C0AAO;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class KTVComponentMediaInfoFlexImpl extends FlexModelBase<KTVComponentMediaInfo> implements KTVComponentMediaInfo, C07WH {
    public final String liveCoreExtInfo;

    public KTVComponentMediaInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(KTVComponentMediaInfo.class));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.KTVComponentMediaInfo
    public String getLiveCoreExtInfo() {
        FlexDataNode dataNode = getDataNode();
        KTVComponentMediaInfo.Companion.getClass();
        return (String) dataNode.get(C0AAO.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KTVComponentMediaInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        KTVComponentMediaInfo.Companion.getClass();
        dataNode.initWith(reader, C0AAO.LIZJ);
    }
}
