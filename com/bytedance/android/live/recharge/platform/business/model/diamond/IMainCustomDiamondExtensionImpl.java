package com.bytedance.android.live.recharge.platform.business.model.diamond;

import X.C07WH;
import X.C21173517mk;
import X.C21248617yr;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IMainCustomDiamondExtensionImpl extends ModelExtensionBase<ICustomDiamond, IMainCustomDiamond> implements IMainCustomDiamond, C07WH {
    public final IImageModel iconImage;
    public NullableCachedModelProperty<IImageModel> iconImageDelegate;

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.ICustomDiamond
    public final String getCouponId() {
        return getFlexInstance().getCouponId();
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.ICustomDiamond
    public final String getDescribe() {
        return getFlexInstance().getDescribe();
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.ICustomDiamond
    public final float getDiamondCountRate() {
        return getFlexInstance().getDiamondCountRate();
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.IMainCustomDiamond
    public IImageModel getIconImage() {
        return this.iconImageDelegate.getValue();
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.ICustomDiamond
    public final long getId() {
        return getFlexInstance().getId();
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.ICustomDiamond
    public final int getMaxPrice() {
        return getFlexInstance().getMaxPrice();
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.ICustomDiamond
    public final int getMinPrice() {
        return getFlexInstance().getMinPrice();
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.ICustomDiamond
    public final int getRewardDiamondCount() {
        return getFlexInstance().getRewardDiamondCount();
    }

    public IMainCustomDiamondExtensionImpl() {
        this((ICustomDiamond) ((FlexModel) C21248617yr.LIZLLL(ICustomDiamond.class)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainCustomDiamondExtensionImpl(ICustomDiamond flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IMainCustomDiamond.Companion.getClass();
        this.iconImageDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C21173517mk.LIZIZ, null);
    }
}
