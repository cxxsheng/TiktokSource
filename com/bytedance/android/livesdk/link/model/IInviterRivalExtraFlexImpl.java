package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AWZ;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IInviterRivalExtraFlexImpl extends FlexModelBase<IInviterRivalExtra> implements IInviterRivalExtra, C07WH {
    public final String label;
    public final String text;
    public final long textType;

    public IInviterRivalExtraFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IInviterRivalExtra.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IInviterRivalExtra
    public String getLabel() {
        FlexDataNode dataNode = getDataNode();
        IInviterRivalExtra.Companion.getClass();
        return (String) dataNode.get(C0AWZ.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IInviterRivalExtra
    public String getText() {
        FlexDataNode dataNode = getDataNode();
        IInviterRivalExtra.Companion.getClass();
        return (String) dataNode.get(C0AWZ.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IInviterRivalExtra
    public long getTextType() {
        FlexDataNode dataNode = getDataNode();
        IInviterRivalExtra.Companion.getClass();
        return ((Long) dataNode.get(C0AWZ.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IInviterRivalExtraFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IInviterRivalExtra.Companion.getClass();
        dataNode.initWith(reader, C0AWZ.LJ);
    }
}
