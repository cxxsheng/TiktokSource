package com.bytedance.android.live.profit.dress.config;

import X.C07WH;
import X.C21197717qe;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig;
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
/* loaded from: classes39.dex */
public class IGuestBattleThemeElementConfigFlexImpl extends FlexModelBase<IGuestBattleThemeElementConfig> implements IGuestBattleThemeElementConfig, C07WH {
    public final long allowListId;
    public final IImageModel bannerBackground;
    public NullableCachedModelProperty<IImageModel> bannerBackgroundDelegate;
    public final IGuestBattleThemeElementConfig.IGuestBattleFirstConfig firstConfig;
    public NullableCachedModelProperty<IGuestBattleThemeElementConfig.IGuestBattleFirstConfig> firstConfigDelegate;
    public final boolean globalEnable;
    public final IImageModel playRuleImage;
    public NullableCachedModelProperty<IImageModel> playRuleImageDelegate;
    public final IImageModel rankListCrownBackground;
    public NullableCachedModelProperty<IImageModel> rankListCrownBackgroundDelegate;
    public final IImageModel roomBackground;
    public NullableCachedModelProperty<IImageModel> roomBackgroundDelegate;
    public final List<Long> scenes;
    public final IGuestBattleThemeElementConfig.IGuestBattlePlayerConfig secondPlaceConfig;
    public NullableCachedModelProperty<IGuestBattleThemeElementConfig.IGuestBattlePlayerConfig> secondPlaceConfigDelegate;
    public final IGuestBattleThemeElementConfig.IGuestBattleStragglerConfig stragglerConfig;
    public NullableCachedModelProperty<IGuestBattleThemeElementConfig.IGuestBattleStragglerConfig> stragglerConfigDelegate;
    public final IGuestBattleThemeElementConfig.IGuestBattlePlayerConfig thirdPlaceConfig;
    public NullableCachedModelProperty<IGuestBattleThemeElementConfig.IGuestBattlePlayerConfig> thirdPlaceConfigDelegate;

    @Override // com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig
    public IImageModel getBannerBackground() {
        return this.bannerBackgroundDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig
    public IGuestBattleThemeElementConfig.IGuestBattleFirstConfig getFirstConfig() {
        return this.firstConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig
    public IImageModel getPlayRuleImage() {
        return this.playRuleImageDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig
    public IImageModel getRankListCrownBackground() {
        return this.rankListCrownBackgroundDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig
    public IImageModel getRoomBackground() {
        return this.roomBackgroundDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig
    public IGuestBattleThemeElementConfig.IGuestBattlePlayerConfig getSecondPlaceConfig() {
        return this.secondPlaceConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig
    public IGuestBattleThemeElementConfig.IGuestBattleStragglerConfig getStragglerConfig() {
        return this.stragglerConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig
    public IGuestBattleThemeElementConfig.IGuestBattlePlayerConfig getThirdPlaceConfig() {
        return this.thirdPlaceConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig
    public long getAllowListId() {
        FlexDataNode dataNode = getDataNode();
        IGuestBattleThemeElementConfig.Companion.getClass();
        return ((Long) dataNode.get(C21197717qe.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig
    public boolean getGlobalEnable() {
        FlexDataNode dataNode = getDataNode();
        IGuestBattleThemeElementConfig.Companion.getClass();
        return ((Boolean) dataNode.get(C21197717qe.LJIIIIZZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig
    public List<Long> getScenes() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IGuestBattleThemeElementConfig.Companion.getClass();
        List<Long> list = (List) dataNode.get(C21197717qe.LIZIZ, arrayList);
        if (list == null) {
            return null;
        }
        return list;
    }

    public IGuestBattleThemeElementConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGuestBattleThemeElementConfig.class));
        IGuestBattleThemeElementConfig.Companion.getClass();
        this.firstConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197717qe.LIZLLL, null);
        this.stragglerConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197717qe.LJ, null);
        this.bannerBackgroundDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197717qe.LJFF, null);
        this.rankListCrownBackgroundDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197717qe.LJI, null);
        this.roomBackgroundDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197717qe.LJII, null);
        this.playRuleImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197717qe.LJIIIZ, null);
        this.secondPlaceConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197717qe.LJIIJ, null);
        this.thirdPlaceConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197717qe.LJIIJJI, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGuestBattleThemeElementConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IGuestBattleThemeElementConfig.Companion.getClass();
        this.firstConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197717qe.LIZLLL, null);
        this.stragglerConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197717qe.LJ, null);
        this.bannerBackgroundDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197717qe.LJFF, null);
        this.rankListCrownBackgroundDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197717qe.LJI, null);
        this.roomBackgroundDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197717qe.LJII, null);
        this.playRuleImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197717qe.LJIIIZ, null);
        this.secondPlaceConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197717qe.LJIIJ, null);
        this.thirdPlaceConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197717qe.LJIIJJI, null);
        getDataNode().initWith(reader, C21197717qe.LJIIL);
    }
}
