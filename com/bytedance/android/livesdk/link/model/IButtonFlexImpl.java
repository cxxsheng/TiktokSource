package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AWB;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IButtonFlexImpl extends FlexModelBase<IButton> implements IButton, C07WH {
    public final int buttonStatus;
    public final String text;

    public IButtonFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IButton.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IButton
    public int getButtonStatus() {
        FlexDataNode dataNode = getDataNode();
        IButton.Companion.getClass();
        return ((Integer) dataNode.get(C0AWB.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IButton
    public String getText() {
        FlexDataNode dataNode = getDataNode();
        IButton.Companion.getClass();
        return (String) dataNode.get(C0AWB.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IButtonFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IButton.Companion.getClass();
        dataNode.initWith(reader, C0AWB.LIZLLL);
    }
}
