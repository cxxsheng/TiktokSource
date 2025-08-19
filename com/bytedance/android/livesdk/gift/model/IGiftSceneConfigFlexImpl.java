package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C0AJF;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IGiftSceneConfigFlexImpl extends FlexModelBase<IGiftSceneConfig> implements IGiftSceneConfig, C07WH {
    public final IGiftMarketingInfo giftMarketingInfo;
    public NullableCachedModelProperty<IGiftMarketingInfo> giftMarketingInfoDelegate;
    public final IImageModel icon;
    public NullableCachedModelProperty<IImageModel> iconDelegate;

    @Override // com.bytedance.android.livesdk.gift.model.IGiftSceneConfig
    public IGiftMarketingInfo getGiftMarketingInfo() {
        return this.giftMarketingInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftSceneConfig
    public IImageModel getIcon() {
        return this.iconDelegate.getValue();
    }

    public IGiftSceneConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGiftSceneConfig.class));
        IGiftSceneConfig.Companion.getClass();
        this.giftMarketingInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AJF.LIZIZ, null);
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AJF.LIZJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGiftSceneConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IGiftSceneConfig.Companion.getClass();
        this.giftMarketingInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AJF.LIZIZ, null);
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AJF.LIZJ, null);
        getDataNode().initWith(reader, C0AJF.LIZLLL);
    }
}
