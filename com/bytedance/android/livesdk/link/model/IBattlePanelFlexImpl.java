package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AW0;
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
public class IBattlePanelFlexImpl extends FlexModelBase<IBattlePanel> implements IBattlePanel, C07WH {
    public final IImageModel backImg;
    public NullableCachedModelProperty<IImageModel> backImgDelegate;
    public final int battlePanelType;
    public final IPanelBtn button;
    public NullableCachedModelProperty<IPanelBtn> buttonDelegate;
    public ICustomConfig customConfig;
    public NullableCachedModelProperty<ICustomConfig> customConfigDelegate;
    public final String forbiddenText;
    public final IProfitGameConfig gameConfig;
    public NullableCachedModelProperty<IProfitGameConfig> gameConfigDelegate;
    public final Boolean isForbidden;
    public final IBattleSelfData selfData;
    public NullableCachedModelProperty<IBattleSelfData> selfDataDelegate;
    public final long selfDataIndex;
    public final IBattleShellConfig shellConfig;
    public NullableCachedModelProperty<IBattleShellConfig> shellConfigDelegate;
    public ISpecifyGiftConfig specifyGiftConfig;
    public NullableCachedModelProperty<ISpecifyGiftConfig> specifyGiftConfigDelegate;
    public final String tagText;
    public final IPanelTitle title;
    public NullableCachedModelProperty<IPanelTitle> titleDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IBattlePanel
    public IImageModel getBackImg() {
        return this.backImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePanel
    public IPanelBtn getButton() {
        return this.buttonDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePanel
    public ICustomConfig getCustomConfig() {
        return this.customConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePanel
    public IProfitGameConfig getGameConfig() {
        return this.gameConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePanel
    public IBattleSelfData getSelfData() {
        return this.selfDataDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePanel
    public IBattleShellConfig getShellConfig() {
        return this.shellConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePanel
    public ISpecifyGiftConfig getSpecifyGiftConfig() {
        return this.specifyGiftConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePanel
    public IPanelTitle getTitle() {
        return this.titleDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePanel
    public void setCustomConfig(ICustomConfig iCustomConfig) {
        this.customConfigDelegate.setValue(iCustomConfig);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePanel
    public void setSpecifyGiftConfig(ISpecifyGiftConfig iSpecifyGiftConfig) {
        this.specifyGiftConfigDelegate.setValue(iSpecifyGiftConfig);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePanel
    public int getBattlePanelType() {
        FlexDataNode dataNode = getDataNode();
        IBattlePanel.Companion.getClass();
        return ((Integer) dataNode.get(C0AW0.LJI, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePanel
    public String getForbiddenText() {
        FlexDataNode dataNode = getDataNode();
        IBattlePanel.Companion.getClass();
        return (String) dataNode.get(C0AW0.LJIIIIZZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePanel
    public long getSelfDataIndex() {
        FlexDataNode dataNode = getDataNode();
        IBattlePanel.Companion.getClass();
        return ((Long) dataNode.get(C0AW0.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePanel
    public String getTagText() {
        FlexDataNode dataNode = getDataNode();
        IBattlePanel.Companion.getClass();
        return (String) dataNode.get(C0AW0.LJIIIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePanel
    public Boolean isForbidden() {
        FlexDataNode dataNode = getDataNode();
        IBattlePanel.Companion.getClass();
        return (Boolean) dataNode.get(C0AW0.LJII, null);
    }

    public IBattlePanelFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattlePanel.class));
        IBattlePanel.Companion.getClass();
        this.titleDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW0.LIZIZ, null);
        this.buttonDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW0.LIZJ, null);
        this.selfDataDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW0.LJ, null);
        this.shellConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW0.LJFF, null);
        this.specifyGiftConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW0.LJIIJ, null);
        this.customConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW0.LJIIJJI, null);
        this.backImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW0.LJIIL, null);
        this.gameConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW0.LJIILIIL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattlePanelFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattlePanel.Companion.getClass();
        this.titleDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW0.LIZIZ, null);
        this.buttonDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW0.LIZJ, null);
        this.selfDataDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW0.LJ, null);
        this.shellConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW0.LJFF, null);
        this.specifyGiftConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW0.LJIIJ, null);
        this.customConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW0.LJIIJJI, null);
        this.backImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW0.LJIIL, null);
        this.gameConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW0.LJIILIIL, null);
        getDataNode().initWith(reader, C0AW0.LJIILJJIL);
    }
}
