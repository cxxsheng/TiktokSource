package com.bytedance.android.live.profit.dress.config;

import X.C07WH;
import X.C21194617q9;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IBadgeConfigFlexImpl extends FlexModelBase<IBadgeConfig> implements IBadgeConfig, C07WH {
    public IBadgeConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBadgeConfig.class));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBadgeConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBadgeConfig.Companion.getClass();
        dataNode.initWith(reader, C21194617q9.LIZIZ);
    }
}
