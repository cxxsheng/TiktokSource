package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AUL;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IPKResultPointsDescriptionFlexImpl extends FlexModelBase<IPKResultPointsDescription> implements IPKResultPointsDescription, C07WH {
    public Long point;
    public String pointDesc;
    public String pointStr;

    public IPKResultPointsDescriptionFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPKResultPointsDescription.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IPKResultPointsDescription
    public Long getPoint() {
        FlexDataNode dataNode = getDataNode();
        IPKResultPointsDescription.Companion.getClass();
        return (Long) dataNode.get(C0AUL.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IPKResultPointsDescription
    public String getPointDesc() {
        FlexDataNode dataNode = getDataNode();
        IPKResultPointsDescription.Companion.getClass();
        return (String) dataNode.get(C0AUL.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IPKResultPointsDescription
    public String getPointStr() {
        FlexDataNode dataNode = getDataNode();
        IPKResultPointsDescription.Companion.getClass();
        return (String) dataNode.get(C0AUL.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IPKResultPointsDescription
    public void setPoint(Long l) {
        FlexDataNode dataNode = getDataNode();
        IPKResultPointsDescription.Companion.getClass();
        dataNode.set(C0AUL.LIZJ, l);
    }

    @Override // com.bytedance.android.livesdk.link.model.IPKResultPointsDescription
    public void setPointDesc(String str) {
        FlexDataNode dataNode = getDataNode();
        IPKResultPointsDescription.Companion.getClass();
        dataNode.set(C0AUL.LIZIZ, str);
    }

    @Override // com.bytedance.android.livesdk.link.model.IPKResultPointsDescription
    public void setPointStr(String str) {
        FlexDataNode dataNode = getDataNode();
        IPKResultPointsDescription.Companion.getClass();
        dataNode.set(C0AUL.LIZLLL, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPKResultPointsDescriptionFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IPKResultPointsDescription.Companion.getClass();
        dataNode.initWith(reader, C0AUL.LJ);
    }
}
