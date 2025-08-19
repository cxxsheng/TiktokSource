package com.bytedance.android.live.profit.dress.config;

import X.C07WH;
import X.C21198117qi;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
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
/* loaded from: classes39.dex */
public class ILinkmicDecorationConfigFlexImpl extends FlexModelBase<ILinkmicDecorationConfig> implements ILinkmicDecorationConfig, C07WH {
    public final String beautyEffectId;
    public final IImageModel honorIcon;
    public CachedModelProperty<IImageModel> honorIconDelegate;
    public final String linkmicDynamicEffect;
    public final String linkmicStaticEffect;
    public final String name;
    public final List<Integer> playType;
    public final String playValueIcon;
    public final boolean showFlymicEffect;
    public final ILinkmicPlayModeStarWishConfig starWishConfig;
    public NullableCachedModelProperty<ILinkmicPlayModeStarWishConfig> starWishConfigDelegate;
    public final String valueBgColor;
    public final String valueNumberColor;

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig
    public IImageModel getHonorIcon() {
        return this.honorIconDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig
    public ILinkmicPlayModeStarWishConfig getStarWishConfig() {
        return this.starWishConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig
    public String getBeautyEffectId() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicDecorationConfig.Companion.getClass();
        return (String) dataNode.get(C21198117qi.LJ, "");
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig
    public String getLinkmicDynamicEffect() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicDecorationConfig.Companion.getClass();
        return (String) dataNode.get(C21198117qi.LIZLLL, "");
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig
    public String getLinkmicStaticEffect() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicDecorationConfig.Companion.getClass();
        return (String) dataNode.get(C21198117qi.LJFF, "");
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig
    public String getName() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicDecorationConfig.Companion.getClass();
        return (String) dataNode.get(C21198117qi.LIZIZ, "");
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig
    public List<Integer> getPlayType() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkmicDecorationConfig.Companion.getClass();
        List<Integer> list = (List) dataNode.get(C21198117qi.LJIIJ, arrayList);
        if (list == null) {
            return null;
        }
        return list;
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig
    public String getPlayValueIcon() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicDecorationConfig.Companion.getClass();
        return (String) dataNode.get(C21198117qi.LIZJ, "");
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig
    public boolean getShowFlymicEffect() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicDecorationConfig.Companion.getClass();
        return ((Boolean) dataNode.get(C21198117qi.LJI, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig
    public String getValueBgColor() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicDecorationConfig.Companion.getClass();
        return (String) dataNode.get(C21198117qi.LJII, "");
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig
    public String getValueNumberColor() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicDecorationConfig.Companion.getClass();
        return (String) dataNode.get(C21198117qi.LJIIIIZZ, "");
    }

    public ILinkmicDecorationConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkmicDecorationConfig.class));
        ILinkmicDecorationConfig.Companion.getClass();
        this.honorIconDelegate = new CachedModelProperty<>(getDataNode(), C21198117qi.LJIIIZ, null);
        this.starWishConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198117qi.LJIIJJI, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkmicDecorationConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkmicDecorationConfig.Companion.getClass();
        this.honorIconDelegate = new CachedModelProperty<>(getDataNode(), C21198117qi.LJIIIZ, null);
        this.starWishConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198117qi.LJIIJJI, null);
        getDataNode().initWith(reader, C21198117qi.LJIIL);
    }
}
