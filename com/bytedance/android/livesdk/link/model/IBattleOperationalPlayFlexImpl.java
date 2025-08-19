package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AUK;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleOperationalPlayFlexImpl extends FlexModelBase<IBattleOperationalPlay> implements IBattleOperationalPlay, C07WH {
    public IBattleOperationalPlayFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleOperationalPlay.class));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleOperationalPlayFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleOperationalPlay.Companion.getClass();
        dataNode.initWith(reader, C0AUK.LIZIZ);
    }
}
