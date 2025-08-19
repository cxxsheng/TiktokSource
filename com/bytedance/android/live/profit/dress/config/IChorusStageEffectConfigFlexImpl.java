package com.bytedance.android.live.profit.dress.config;

import X.C07WH;
import X.C0AAU;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IChorusStageEffectConfigFlexImpl extends FlexModelBase<IChorusStageEffectConfig> implements IChorusStageEffectConfig, C07WH {
    public final List<IImageModel> advanImageList;
    public IImageModel basicImage;
    public NullableCachedModelProperty<IImageModel> basicImageDelegate;

    @Override // com.bytedance.android.live.profit.dress.config.IChorusStageEffectConfig
    public IImageModel getBasicImage() {
        return this.basicImageDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IChorusStageEffectConfig
    public void setBasicImage(IImageModel iImageModel) {
        this.basicImageDelegate.setValue(iImageModel);
    }

    public IChorusStageEffectConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IChorusStageEffectConfig.class));
        IChorusStageEffectConfig.Companion.getClass();
        this.basicImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AAU.LIZIZ, null);
    }

    @Override // com.bytedance.android.live.profit.dress.config.IChorusStageEffectConfig
    public List<IImageModel> getAdvanImageList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IChorusStageEffectConfig.Companion.getClass();
        return (List) dataNode.get(C0AAU.LIZJ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IChorusStageEffectConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IChorusStageEffectConfig.Companion.getClass();
        this.basicImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AAU.LIZIZ, null);
        getDataNode().initWith(reader, C0AAU.LIZLLL);
    }
}
