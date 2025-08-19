package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C264780AJd;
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
/* loaded from: classes51.dex */
public class ComboHintInfoFlexImpl extends FlexModelBase<ComboHintInfo> implements ComboHintInfo, C07WH {
    public final int buttonStyle;
    public final List<ExtraComboHint> comboHintList;

    public ComboHintInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ComboHintInfo.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.ComboHintInfo
    public int getButtonStyle() {
        FlexDataNode dataNode = getDataNode();
        ComboHintInfo.Companion.getClass();
        return ((Integer) dataNode.get(C264780AJd.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.ComboHintInfo
    public List<ExtraComboHint> getComboHintList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ComboHintInfo.Companion.getClass();
        return (List) dataNode.get(C264780AJd.LIZIZ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ComboHintInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ComboHintInfo.Companion.getClass();
        dataNode.initWith(reader, C264780AJd.LIZLLL);
    }
}
