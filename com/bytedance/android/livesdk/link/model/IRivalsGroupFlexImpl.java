package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267850AUy;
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
public class IRivalsGroupFlexImpl extends FlexModelBase<IRivalsGroup> implements IRivalsGroup, C07WH {
    public final String name;
    public final List<IBattleRival> rivals;

    public IRivalsGroupFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IRivalsGroup.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsGroup
    public String getName() {
        FlexDataNode dataNode = getDataNode();
        IRivalsGroup.Companion.getClass();
        return (String) dataNode.get(C267850AUy.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsGroup
    public List<IBattleRival> getRivals() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IRivalsGroup.Companion.getClass();
        return (List) dataNode.get(C267850AUy.LIZJ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IRivalsGroupFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IRivalsGroup.Companion.getClass();
        dataNode.initWith(reader, C267850AUy.LIZLLL);
    }
}
