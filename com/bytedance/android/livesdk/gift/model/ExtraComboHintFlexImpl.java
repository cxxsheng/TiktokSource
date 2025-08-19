package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C264770AJc;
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
public class ExtraComboHintFlexImpl extends FlexModelBase<ExtraComboHint> implements ExtraComboHint, C07WH {
    public final List<ExtraComboHintData> comboHintData;
    public final int comboHintScene;

    public ExtraComboHintFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ExtraComboHint.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.ExtraComboHint
    public List<ExtraComboHintData> getComboHintData() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ExtraComboHint.Companion.getClass();
        return (List) dataNode.get(C264770AJc.LIZJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.gift.model.ExtraComboHint
    public int getComboHintScene() {
        FlexDataNode dataNode = getDataNode();
        ExtraComboHint.Companion.getClass();
        return ((Integer) dataNode.get(C264770AJc.LIZIZ, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtraComboHintFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ExtraComboHint.Companion.getClass();
        dataNode.initWith(reader, C264770AJc.LIZLLL);
    }
}
