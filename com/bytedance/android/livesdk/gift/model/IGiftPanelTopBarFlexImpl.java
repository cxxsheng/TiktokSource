package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C2444409bD;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IGiftPanelTopBarFlexImpl extends FlexModelBase<IGiftPanelTopBar> implements IGiftPanelTopBar, C07WH {
    public final String extra;
    public final int topBarAction;

    public IGiftPanelTopBarFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGiftPanelTopBar.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPanelTopBar
    public String getExtra() {
        FlexDataNode dataNode = getDataNode();
        IGiftPanelTopBar.Companion.getClass();
        return (String) dataNode.get(C2444409bD.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPanelTopBar
    public int getTopBarAction() {
        FlexDataNode dataNode = getDataNode();
        IGiftPanelTopBar.Companion.getClass();
        return ((Integer) dataNode.get(C2444409bD.LIZJ, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGiftPanelTopBarFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IGiftPanelTopBar.Companion.getClass();
        dataNode.initWith(reader, C2444409bD.LIZLLL);
    }
}
