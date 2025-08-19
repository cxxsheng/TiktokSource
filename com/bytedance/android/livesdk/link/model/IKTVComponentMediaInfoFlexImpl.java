package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AAR;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IKTVComponentMediaInfoFlexImpl extends FlexModelBase<IKTVComponentMediaInfo> implements IKTVComponentMediaInfo, C07WH {
    public String liveCoreExtInfo;

    public IKTVComponentMediaInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IKTVComponentMediaInfo.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IKTVComponentMediaInfo
    public String getLiveCoreExtInfo() {
        FlexDataNode dataNode = getDataNode();
        IKTVComponentMediaInfo.Companion.getClass();
        return (String) dataNode.get(C0AAR.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IKTVComponentMediaInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IKTVComponentMediaInfo.Companion.getClass();
        dataNode.initWith(reader, C0AAR.LIZJ);
    }

    @Override // com.bytedance.android.livesdk.link.model.IKTVComponentMediaInfo
    public void setLiveCoreExtInfo(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IKTVComponentMediaInfo.Companion.getClass();
        dataNode.set(C0AAR.LIZIZ, value);
    }
}
