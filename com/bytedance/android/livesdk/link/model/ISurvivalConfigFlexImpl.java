package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AW3;
import com.bytedance.android.livesdk.link.model.ISurvivalConfig;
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
public class ISurvivalConfigFlexImpl extends FlexModelBase<ISurvivalConfig> implements ISurvivalConfig, C07WH {
    public String outAnimationUrl;
    public final List<ISurvivalConfig.IStage> stages;

    public ISurvivalConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ISurvivalConfig.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ISurvivalConfig
    public String getOutAnimationUrl() {
        FlexDataNode dataNode = getDataNode();
        ISurvivalConfig.Companion.getClass();
        return (String) dataNode.get(C0AW3.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ISurvivalConfig
    public List<ISurvivalConfig.IStage> getStages() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ISurvivalConfig.Companion.getClass();
        return (List) dataNode.get(C0AW3.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.ISurvivalConfig
    public void setOutAnimationUrl(String str) {
        FlexDataNode dataNode = getDataNode();
        ISurvivalConfig.Companion.getClass();
        dataNode.set(C0AW3.LIZJ, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ISurvivalConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ISurvivalConfig.Companion.getClass();
        dataNode.initWith(reader, C0AW3.LIZLLL);
    }
}
