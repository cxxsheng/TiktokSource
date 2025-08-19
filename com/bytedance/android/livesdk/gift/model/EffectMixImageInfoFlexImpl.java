package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C1639000sdz;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public class EffectMixImageInfoFlexImpl extends FlexModelBase<EffectMixImageInfo> implements EffectMixImageInfo, C07WH {
    public String imageKey;
    public IImageModel mixImage;
    public NullableCachedModelProperty<IImageModel> mixImageDelegate;

    @Override // com.bytedance.android.livesdk.gift.model.EffectMixImageInfo
    public IImageModel getMixImage() {
        return this.mixImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.EffectMixImageInfo
    public void setMixImage(IImageModel iImageModel) {
        this.mixImageDelegate.setValue(iImageModel);
    }

    public EffectMixImageInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(EffectMixImageInfo.class));
        EffectMixImageInfo.Companion.getClass();
        this.mixImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C1639000sdz.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.EffectMixImageInfo
    public String getImageKey() {
        FlexDataNode dataNode = getDataNode();
        EffectMixImageInfo.Companion.getClass();
        return (String) dataNode.get(C1639000sdz.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.EffectMixImageInfo
    public void setImageKey(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        EffectMixImageInfo.Companion.getClass();
        dataNode.set(C1639000sdz.LIZIZ, value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EffectMixImageInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        EffectMixImageInfo.Companion.getClass();
        this.mixImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C1639000sdz.LIZJ, null);
        getDataNode().initWith(reader, C1639000sdz.LIZLLL);
    }
}
