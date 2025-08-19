package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267920AVf;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IScoreElementFlexImpl extends FlexModelBase<IScoreElement> implements IScoreElement, C07WH {
    public long valueKind;
    public String valueName;

    public IScoreElementFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IScoreElement.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IScoreElement
    public long getValueKind() {
        FlexDataNode dataNode = getDataNode();
        IScoreElement.Companion.getClass();
        return ((Long) dataNode.get(C267920AVf.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IScoreElement
    public String getValueName() {
        FlexDataNode dataNode = getDataNode();
        IScoreElement.Companion.getClass();
        return (String) dataNode.get(C267920AVf.LIZJ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IScoreElementFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IScoreElement.Companion.getClass();
        dataNode.initWith(reader, C267920AVf.LIZLLL);
    }

    @Override // com.bytedance.android.livesdk.link.model.IScoreElement
    public void setValueKind(long j) {
        FlexDataNode dataNode = getDataNode();
        IScoreElement.Companion.getClass();
        dataNode.set(C267920AVf.LIZIZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.IScoreElement
    public void setValueName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IScoreElement.Companion.getClass();
        dataNode.set(C267920AVf.LIZJ, value);
    }
}
