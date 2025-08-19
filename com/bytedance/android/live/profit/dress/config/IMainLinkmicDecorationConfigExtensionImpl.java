package com.bytedance.android.live.profit.dress.config;

import X.C07WH;
import X.C21194517q8;
import X.C21248617yr;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IMainLinkmicDecorationConfigExtensionImpl extends ModelExtensionBase<ILinkmicDecorationConfig, IMainLinkmicDecorationConfig> implements IMainLinkmicDecorationConfig, C07WH {
    public final String sponsorBgColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainLinkmicDecorationConfigExtensionImpl(ILinkmicDecorationConfig flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig
    public final String getBeautyEffectId() {
        return getFlexInstance().getBeautyEffectId();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig
    public final IImageModel getHonorIcon() {
        return getFlexInstance().getHonorIcon();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig
    public final String getLinkmicDynamicEffect() {
        return getFlexInstance().getLinkmicDynamicEffect();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig
    public final String getLinkmicStaticEffect() {
        return getFlexInstance().getLinkmicStaticEffect();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig
    public final String getName() {
        return getFlexInstance().getName();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig
    public final List<Integer> getPlayType() {
        return getFlexInstance().getPlayType();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig
    public final String getPlayValueIcon() {
        return getFlexInstance().getPlayValueIcon();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig
    public final boolean getShowFlymicEffect() {
        return getFlexInstance().getShowFlymicEffect();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig
    public final ILinkmicPlayModeStarWishConfig getStarWishConfig() {
        return getFlexInstance().getStarWishConfig();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig
    public final String getValueBgColor() {
        return getFlexInstance().getValueBgColor();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig
    public final String getValueNumberColor() {
        return getFlexInstance().getValueNumberColor();
    }

    public IMainLinkmicDecorationConfigExtensionImpl() {
        this((ILinkmicDecorationConfig) ((FlexModel) C21248617yr.LIZLLL(ILinkmicDecorationConfig.class)));
    }

    @Override // com.bytedance.android.live.profit.dress.config.IMainLinkmicDecorationConfig
    public String getSponsorBgColor() {
        FlexDataNode dataNode = getDataNode();
        IMainLinkmicDecorationConfig.Companion.getClass();
        return (String) dataNode.get(C21194517q8.LIZIZ, "");
    }
}
