package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267980AVl;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IProfitGameConfigFlexImpl extends FlexModelBase<IProfitGameConfig> implements IProfitGameConfig, C07WH {
    public String gameAppId;
    public String gameExtra;

    public IProfitGameConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IProfitGameConfig.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameConfig
    public String getGameAppId() {
        FlexDataNode dataNode = getDataNode();
        IProfitGameConfig.Companion.getClass();
        return (String) dataNode.get(C267980AVl.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameConfig
    public String getGameExtra() {
        FlexDataNode dataNode = getDataNode();
        IProfitGameConfig.Companion.getClass();
        return (String) dataNode.get(C267980AVl.LIZJ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IProfitGameConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IProfitGameConfig.Companion.getClass();
        dataNode.initWith(reader, C267980AVl.LIZLLL);
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameConfig
    public void setGameAppId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IProfitGameConfig.Companion.getClass();
        dataNode.set(C267980AVl.LIZIZ, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameConfig
    public void setGameExtra(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IProfitGameConfig.Companion.getClass();
        dataNode.set(C267980AVl.LIZJ, value);
    }
}
