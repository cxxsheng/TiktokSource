package com.bytedance.android.live.recharge.platform.model;

import X.C07WH;
import X.C21173617ml;
import X.C21248617yr;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.IChargeDeal;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IMainChargeDealExtensionImpl extends ModelExtensionBase<IChargeDeal, IMainChargeDeal> implements IMainChargeDeal, C07WH {
    public final IImageModel iconImage;
    public NullableCachedModelProperty<IImageModel> iconImageDelegate;

    @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal
    public final List<IChargeDeal.ICurrencyPrice> getCurrencyPrice() {
        return getFlexInstance().getCurrencyPrice();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal
    public final String getDescribe() {
        return getFlexInstance().getDescribe();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal
    public final int getDiamondCount() {
        return getFlexInstance().getDiamondCount();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal
    public final String getDiamondSignInfo() {
        return getFlexInstance().getDiamondSignInfo();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal
    public final int getDiscountPrice() {
        return getFlexInstance().getDiscountPrice();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal
    public final int getExchangePrice() {
        return getFlexInstance().getExchangePrice();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal
    public final boolean getHideGivingCount() {
        return getFlexInstance().getHideGivingCount();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal
    public final String getIapProductId() {
        return getFlexInstance().getIapProductId();
    }

    @Override // com.bytedance.android.live.recharge.platform.model.IMainChargeDeal
    public IImageModel getIconImage() {
        return this.iconImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal
    public final long getId() {
        return getFlexInstance().getId();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal
    public final int getPrice() {
        return getFlexInstance().getPrice();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal
    public final int getRewardDiamondCount() {
        return getFlexInstance().getRewardDiamondCount();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IChargeDeal
    public final boolean isCustomizedDiamond() {
        return getFlexInstance().isCustomizedDiamond();
    }

    public IMainChargeDealExtensionImpl() {
        this((IChargeDeal) ((FlexModel) C21248617yr.LIZLLL(IChargeDeal.class)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainChargeDealExtensionImpl(IChargeDeal flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IMainChargeDeal.Companion.getClass();
        this.iconImageDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C21173617ml.LIZIZ, null);
    }
}
