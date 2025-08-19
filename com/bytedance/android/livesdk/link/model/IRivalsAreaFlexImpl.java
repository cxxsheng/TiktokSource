package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVZ;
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
public class IRivalsAreaFlexImpl extends FlexModelBase<IRivalsArea> implements IRivalsArea, C07WH {
    public final String imprId;
    public final String name;
    public final List<IBattleRival> rivals;

    public IRivalsAreaFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IRivalsArea.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsArea
    public String getImprId() {
        FlexDataNode dataNode = getDataNode();
        IRivalsArea.Companion.getClass();
        return (String) dataNode.get(C0AVZ.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsArea
    public String getName() {
        FlexDataNode dataNode = getDataNode();
        IRivalsArea.Companion.getClass();
        return (String) dataNode.get(C0AVZ.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsArea
    public List<IBattleRival> getRivals() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IRivalsArea.Companion.getClass();
        return (List) dataNode.get(C0AVZ.LIZJ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IRivalsAreaFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IRivalsArea.Companion.getClass();
        dataNode.initWith(reader, C0AVZ.LJ);
    }
}
