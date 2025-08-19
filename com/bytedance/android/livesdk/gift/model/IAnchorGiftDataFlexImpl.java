package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C0AK7;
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
public class IAnchorGiftDataFlexImpl extends FlexModelBase<IAnchorGiftData> implements IAnchorGiftData, C07WH {
    public IImageModel anchorDiyOriginImg;
    public NullableCachedModelProperty<IImageModel> anchorDiyOriginImgDelegate;

    @Override // com.bytedance.android.livesdk.gift.model.IAnchorGiftData
    public IImageModel getAnchorDiyOriginImg() {
        return this.anchorDiyOriginImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IAnchorGiftData
    public void setAnchorDiyOriginImg(IImageModel iImageModel) {
        this.anchorDiyOriginImgDelegate.setValue(iImageModel);
    }

    public IAnchorGiftDataFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAnchorGiftData.class));
        IAnchorGiftData.Companion.getClass();
        this.anchorDiyOriginImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AK7.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAnchorGiftDataFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IAnchorGiftData.Companion.getClass();
        this.anchorDiyOriginImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AK7.LIZIZ, null);
        getDataNode().initWith(reader, C0AK7.LIZJ);
    }
}
