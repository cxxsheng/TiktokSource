package com.bytedance.android.live.profit.dress.config;

import X.C07WH;
import X.C21194817qB;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IPlayerDecorationFlexImpl extends FlexModelBase<IPlayerDecoration> implements IPlayerDecoration, C07WH {
    public final String laggingDecoration;
    public final String laggingLastDecoration;
    public final String leadingDecoration;
    public final String leadingLastDecoration;

    public IPlayerDecorationFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPlayerDecoration.class));
    }

    @Override // com.bytedance.android.live.profit.dress.config.IPlayerDecoration
    public String getLaggingDecoration() {
        FlexDataNode dataNode = getDataNode();
        IPlayerDecoration.Companion.getClass();
        return (String) dataNode.get(C21194817qB.LIZJ, null);
    }

    @Override // com.bytedance.android.live.profit.dress.config.IPlayerDecoration
    public String getLaggingLastDecoration() {
        FlexDataNode dataNode = getDataNode();
        IPlayerDecoration.Companion.getClass();
        return (String) dataNode.get(C21194817qB.LJ, null);
    }

    @Override // com.bytedance.android.live.profit.dress.config.IPlayerDecoration
    public String getLeadingDecoration() {
        FlexDataNode dataNode = getDataNode();
        IPlayerDecoration.Companion.getClass();
        return (String) dataNode.get(C21194817qB.LIZIZ, null);
    }

    @Override // com.bytedance.android.live.profit.dress.config.IPlayerDecoration
    public String getLeadingLastDecoration() {
        FlexDataNode dataNode = getDataNode();
        IPlayerDecoration.Companion.getClass();
        return (String) dataNode.get(C21194817qB.LIZLLL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPlayerDecorationFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IPlayerDecoration.Companion.getClass();
        dataNode.initWith(reader, C21194817qB.LJFF);
    }
}
