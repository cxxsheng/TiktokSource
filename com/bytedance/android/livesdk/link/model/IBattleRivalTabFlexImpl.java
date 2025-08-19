package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267990AVm;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleRivalTabFlexImpl extends FlexModelBase<IBattleRivalTab> implements IBattleRivalTab, C07WH {
    public final String name;
    public final String title;

    public IBattleRivalTabFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleRivalTab.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRivalTab
    public String getName() {
        FlexDataNode dataNode = getDataNode();
        IBattleRivalTab.Companion.getClass();
        return (String) dataNode.get(C267990AVm.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRivalTab
    public String getTitle() {
        FlexDataNode dataNode = getDataNode();
        IBattleRivalTab.Companion.getClass();
        return (String) dataNode.get(C267990AVm.LIZJ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleRivalTabFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleRivalTab.Companion.getClass();
        dataNode.initWith(reader, C267990AVm.LIZLLL);
    }
}
