package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C0AA4;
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
/* loaded from: classes51.dex */
public class IEffectUtilImageInfoFlexImpl extends FlexModelBase<IEffectUtilImageInfo> implements IEffectUtilImageInfo, C07WH {
    public final IImageModel mixImage;
    public NullableCachedModelProperty<IImageModel> mixImageDelegate;
    public final String placeholderKey;

    @Override // com.bytedance.android.livesdk.gift.model.IEffectUtilImageInfo
    public IImageModel getMixImage() {
        return this.mixImageDelegate.getValue();
    }

    public IEffectUtilImageInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IEffectUtilImageInfo.class));
        IEffectUtilImageInfo.Companion.getClass();
        this.mixImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AA4.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IEffectUtilImageInfo
    public String getPlaceholderKey() {
        FlexDataNode dataNode = getDataNode();
        IEffectUtilImageInfo.Companion.getClass();
        return (String) dataNode.get(C0AA4.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IEffectUtilImageInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IEffectUtilImageInfo.Companion.getClass();
        this.mixImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AA4.LIZJ, null);
        getDataNode().initWith(reader, C0AA4.LIZLLL);
    }
}
