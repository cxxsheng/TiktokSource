package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267760AUp;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IRivalsTipBarFlexImpl extends FlexModelBase<IRivalsTipBar> implements IRivalsTipBar, C07WH {
    public final IPkBarActionLinkmic action;
    public NullableCachedModelProperty<IPkBarActionLinkmic> actionDelegate;
    public final long countDown;
    public final String infoContent;
    public final String schemaUrl;

    @Override // com.bytedance.android.livesdk.link.model.IRivalsTipBar
    public IPkBarActionLinkmic getAction() {
        return this.actionDelegate.getValue();
    }

    public IRivalsTipBarFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IRivalsTipBar.class));
        IRivalsTipBar.Companion.getClass();
        this.actionDelegate = new NullableCachedModelProperty<>(getDataNode(), C267760AUp.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsTipBar
    public long getCountDown() {
        FlexDataNode dataNode = getDataNode();
        IRivalsTipBar.Companion.getClass();
        return ((Long) dataNode.get(C267760AUp.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsTipBar
    public String getInfoContent() {
        FlexDataNode dataNode = getDataNode();
        IRivalsTipBar.Companion.getClass();
        return (String) dataNode.get(C267760AUp.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsTipBar
    public String getSchemaUrl() {
        FlexDataNode dataNode = getDataNode();
        IRivalsTipBar.Companion.getClass();
        return (String) dataNode.get(C267760AUp.LJ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IRivalsTipBarFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IRivalsTipBar.Companion.getClass();
        this.actionDelegate = new NullableCachedModelProperty<>(getDataNode(), C267760AUp.LIZIZ, null);
        getDataNode().initWith(reader, C267760AUp.LJFF);
    }
}
