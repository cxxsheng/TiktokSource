package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268190AWg;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ICountDownFlexImpl extends FlexModelBase<ICountDown> implements ICountDown, C07WH {
    public final String endText;
    public final String text;
    public final Long timestamp;

    public ICountDownFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ICountDown.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ICountDown
    public String getEndText() {
        FlexDataNode dataNode = getDataNode();
        ICountDown.Companion.getClass();
        return (String) dataNode.get(C268190AWg.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ICountDown
    public String getText() {
        FlexDataNode dataNode = getDataNode();
        ICountDown.Companion.getClass();
        return (String) dataNode.get(C268190AWg.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ICountDown
    public Long getTimestamp() {
        FlexDataNode dataNode = getDataNode();
        ICountDown.Companion.getClass();
        return (Long) dataNode.get(C268190AWg.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ICountDownFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ICountDown.Companion.getClass();
        dataNode.initWith(reader, C268190AWg.LJ);
    }
}
