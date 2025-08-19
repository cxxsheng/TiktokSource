package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268180AWf;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IButtonAreaFlexImpl extends FlexModelBase<IButtonArea> implements IButtonArea, C07WH {
    public final Long actType;
    public final String bgColor;
    public final String text;
    public final String textColor;

    public IButtonAreaFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IButtonArea.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IButtonArea
    public Long getActType() {
        FlexDataNode dataNode = getDataNode();
        IButtonArea.Companion.getClass();
        return (Long) dataNode.get(C268180AWf.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IButtonArea
    public String getBgColor() {
        FlexDataNode dataNode = getDataNode();
        IButtonArea.Companion.getClass();
        return (String) dataNode.get(C268180AWf.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IButtonArea
    public String getText() {
        FlexDataNode dataNode = getDataNode();
        IButtonArea.Companion.getClass();
        return (String) dataNode.get(C268180AWf.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IButtonArea
    public String getTextColor() {
        FlexDataNode dataNode = getDataNode();
        IButtonArea.Companion.getClass();
        return (String) dataNode.get(C268180AWf.LIZJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IButtonAreaFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IButtonArea.Companion.getClass();
        dataNode.initWith(reader, C268180AWf.LJFF);
    }
}
