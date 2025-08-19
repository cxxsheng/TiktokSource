package com.bytedance.android.live.profit.dress.config;

import X.C07WH;
import X.C21195317qG;
import com.bytedance.android.live.api.IImageModel;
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
public class ILinkmicRealTimeChorusStageFlexImpl extends FlexModelBase<ILinkmicRealTimeChorusStage> implements ILinkmicRealTimeChorusStage, C07WH {
    public final IImageModel bgImage;
    public NullableCachedModelProperty<IImageModel> bgImageDelegate;
    public final IImageModel closeEffectImage;
    public NullableCachedModelProperty<IImageModel> closeEffectImageDelegate;
    public final IImageModel enterBtnImage;
    public NullableCachedModelProperty<IImageModel> enterBtnImageDelegate;
    public final IChorusEvaluateEffectConfig evaluateConfig;
    public NullableCachedModelProperty<IChorusEvaluateEffectConfig> evaluateConfigDelegate;
    public final IImageModel joinChorusBtnImage;
    public NullableCachedModelProperty<IImageModel> joinChorusBtnImageDelegate;
    public final IImageModel leadSingerIconImage;
    public NullableCachedModelProperty<IImageModel> leadSingerIconImageDelegate;
    public final IChorusMidiConfig midiConfig;
    public NullableCachedModelProperty<IChorusMidiConfig> midiConfigDelegate;
    public final IImageModel shareBgImage;
    public NullableCachedModelProperty<IImageModel> shareBgImageDelegate;
    public final IImageModel songTitleBgImage;
    public NullableCachedModelProperty<IImageModel> songTitleBgImageDelegate;
    public final IChorusStageEffectConfig stageEffectConfig;
    public NullableCachedModelProperty<IChorusStageEffectConfig> stageEffectConfigDelegate;
    public final String themeColor;
    public final List<IImageModel> voiceWaveImages;

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicRealTimeChorusStage
    public IImageModel getBgImage() {
        return this.bgImageDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicRealTimeChorusStage
    public IImageModel getCloseEffectImage() {
        return this.closeEffectImageDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicRealTimeChorusStage
    public IImageModel getEnterBtnImage() {
        return this.enterBtnImageDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicRealTimeChorusStage
    public IChorusEvaluateEffectConfig getEvaluateConfig() {
        return this.evaluateConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicRealTimeChorusStage
    public IImageModel getJoinChorusBtnImage() {
        return this.joinChorusBtnImageDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicRealTimeChorusStage
    public IImageModel getLeadSingerIconImage() {
        return this.leadSingerIconImageDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicRealTimeChorusStage
    public IChorusMidiConfig getMidiConfig() {
        return this.midiConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicRealTimeChorusStage
    public IImageModel getShareBgImage() {
        return this.shareBgImageDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicRealTimeChorusStage
    public IImageModel getSongTitleBgImage() {
        return this.songTitleBgImageDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicRealTimeChorusStage
    public IChorusStageEffectConfig getStageEffectConfig() {
        return this.stageEffectConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicRealTimeChorusStage
    public String getThemeColor() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicRealTimeChorusStage.Companion.getClass();
        return (String) dataNode.get(C21195317qG.LJIIJ, null);
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicRealTimeChorusStage
    public List<IImageModel> getVoiceWaveImages() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkmicRealTimeChorusStage.Companion.getClass();
        return (List) dataNode.get(C21195317qG.LJI, arrayList);
    }

    public ILinkmicRealTimeChorusStageFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkmicRealTimeChorusStage.class));
        ILinkmicRealTimeChorusStage.Companion.getClass();
        this.midiConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195317qG.LIZIZ, null);
        this.songTitleBgImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195317qG.LIZJ, null);
        this.joinChorusBtnImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195317qG.LIZLLL, null);
        this.closeEffectImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195317qG.LJ, null);
        this.evaluateConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195317qG.LJFF, null);
        this.stageEffectConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195317qG.LJII, null);
        this.shareBgImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195317qG.LJIIIIZZ, null);
        this.bgImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195317qG.LJIIIZ, null);
        this.leadSingerIconImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195317qG.LJIIJJI, null);
        this.enterBtnImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195317qG.LJIIL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkmicRealTimeChorusStageFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkmicRealTimeChorusStage.Companion.getClass();
        this.midiConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195317qG.LIZIZ, null);
        this.songTitleBgImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195317qG.LIZJ, null);
        this.joinChorusBtnImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195317qG.LIZLLL, null);
        this.closeEffectImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195317qG.LJ, null);
        this.evaluateConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195317qG.LJFF, null);
        this.stageEffectConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195317qG.LJII, null);
        this.shareBgImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195317qG.LJIIIIZZ, null);
        this.bgImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195317qG.LJIIIZ, null);
        this.leadSingerIconImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195317qG.LJIIJJI, null);
        this.enterBtnImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195317qG.LJIIL, null);
        getDataNode().initWith(reader, C21195317qG.LJIILIIL);
    }
}
