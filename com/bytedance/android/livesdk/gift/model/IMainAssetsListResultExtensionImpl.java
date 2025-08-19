package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.live.core.resources.AssetPoolConfig;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IMainAssetsListResultExtensionImpl extends ModelExtensionBase<AssetsListResult, IMainAssetsListResult> implements IMainAssetsListResult, C07WH {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainAssetsListResultExtensionImpl(AssetsListResult flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.gift.model.AssetsListResult
    public final Map<String, AssetPoolConfig> getAssetPools() {
        return getFlexInstance().getAssetPools();
    }

    @Override // com.bytedance.android.livesdk.gift.model.AssetsListResult
    public final List<IAssetsModel> getAssets() {
        return getFlexInstance().getAssets();
    }

    @Override // com.bytedance.android.livesdk.gift.model.AssetsListResult
    public final List<Long> getDeleteAssets() {
        return getFlexInstance().getDeleteAssets();
    }

    @Override // com.bytedance.android.livesdk.gift.model.AssetsListResult
    public final boolean getEnableEffectListV2() {
        return getFlexInstance().getEnableEffectListV2();
    }

    @Override // com.bytedance.android.livesdk.gift.model.AssetsListResult
    public final IImageTemplate getImageTemplate() {
        return getFlexInstance().getImageTemplate();
    }

    @Override // com.bytedance.android.livesdk.gift.model.AssetsListResult
    public final List<Long> getZipSweepMarkAssets() {
        return getFlexInstance().getZipSweepMarkAssets();
    }

    @Override // com.bytedance.android.livesdk.gift.model.AssetsListResult
    public final void setAssets(List<? extends IAssetsModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        getFlexInstance().setAssets(list);
    }

    @Override // com.bytedance.android.livesdk.gift.model.AssetsListResult
    public final void setDeleteAssets(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        getFlexInstance().setDeleteAssets(list);
    }

    @Override // com.bytedance.android.livesdk.gift.model.AssetsListResult
    public final void setEnableEffectListV2(boolean z) {
        getFlexInstance().setEnableEffectListV2(z);
    }

    @Override // com.bytedance.android.livesdk.gift.model.AssetsListResult
    public final void setImageTemplate(IImageTemplate iImageTemplate) {
        Intrinsics.checkNotNullParameter(iImageTemplate, "<set-?>");
        getFlexInstance().setImageTemplate(iImageTemplate);
    }

    @Override // com.bytedance.android.livesdk.gift.model.AssetsListResult
    public final void setZipSweepMarkAssets(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        getFlexInstance().setZipSweepMarkAssets(list);
    }

    public IMainAssetsListResultExtensionImpl() {
        this((AssetsListResult) ((FlexModel) C21248617yr.LIZLLL(AssetsListResult.class)));
    }
}
