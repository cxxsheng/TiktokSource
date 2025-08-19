package com.bytedance.android.live.profit.dress;

import X.C07WH;
import X.C21197317qa;
import com.bytedance.android.live.profit.dress.config.IAvatarBorderConfig;
import com.bytedance.android.live.profit.dress.config.IBadgeConfig;
import com.bytedance.android.live.profit.dress.config.IEnterEffectConfig;
import com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig;
import com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig;
import com.bytedance.android.live.profit.dress.config.ILinkmicRealTimeChorusConfig;
import com.bytedance.android.live.profit.dress.config.IOpenAssetConfig;
import com.bytedance.android.live.profit.dress.config.IProfileSkinConfig;
import com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin;
import com.bytedance.android.live.profit.dress.config.IRolePropConfig;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IDressModelFlexImpl extends FlexModelBase<IDressModel> implements IDressModel, C07WH {
    public final IAvatarBorderConfig avatarBorderConfig;
    public NullableCachedModelProperty<IAvatarBorderConfig> avatarBorderConfigDelegate;
    public final IBadgeConfig badgeConfig;
    public NullableCachedModelProperty<IBadgeConfig> badgeConfigDelegate;
    public final String dressId;
    public final String dressName;
    public final int dressType;
    public final IEnterEffectConfig enterEffectConfig;
    public NullableCachedModelProperty<IEnterEffectConfig> enterEffectConfigDelegate;
    public final IGuestBattleThemeElementConfig guestBattleThemeElement;
    public NullableCachedModelProperty<IGuestBattleThemeElementConfig> guestBattleThemeElementDelegate;
    public final ILinkmicDecorationConfig linkmicDecorationConfig;
    public NullableCachedModelProperty<ILinkmicDecorationConfig> linkmicDecorationConfigDelegate;
    public final ILinkmicRealTimeChorusConfig linkmicRealTimeChorusConfig;
    public NullableCachedModelProperty<ILinkmicRealTimeChorusConfig> linkmicRealTimeChorusConfigDelegate;
    public final IOpenAssetConfig openAssetConfig;
    public NullableCachedModelProperty<IOpenAssetConfig> openAssetConfigDelegate;
    public final long priority;
    public final IProfileSkinConfig profileSkinConfig;
    public NullableCachedModelProperty<IProfileSkinConfig> profileSkinConfigDelegate;
    public final IRedEnvelopeSkin redEnvelopeSkin;
    public NullableCachedModelProperty<IRedEnvelopeSkin> redEnvelopeSkinDelegate;
    public final IRolePropConfig rolePropConfig;
    public NullableCachedModelProperty<IRolePropConfig> rolePropConfigDelegate;

    @Override // com.bytedance.android.live.profit.dress.IDressModel
    public IAvatarBorderConfig getAvatarBorderConfig() {
        return this.avatarBorderConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.IDressModel
    public IBadgeConfig getBadgeConfig() {
        return this.badgeConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.IDressModel
    public IEnterEffectConfig getEnterEffectConfig() {
        return this.enterEffectConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.IDressModel
    public IGuestBattleThemeElementConfig getGuestBattleThemeElement() {
        return this.guestBattleThemeElementDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.IDressModel
    public ILinkmicDecorationConfig getLinkmicDecorationConfig() {
        return this.linkmicDecorationConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.IDressModel
    public ILinkmicRealTimeChorusConfig getLinkmicRealTimeChorusConfig() {
        return this.linkmicRealTimeChorusConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.IDressModel
    public IOpenAssetConfig getOpenAssetConfig() {
        return this.openAssetConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.IDressModel
    public IProfileSkinConfig getProfileSkinConfig() {
        return this.profileSkinConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.IDressModel
    public IRedEnvelopeSkin getRedEnvelopeSkin() {
        return this.redEnvelopeSkinDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.IDressModel
    public IRolePropConfig getRolePropConfig() {
        return this.rolePropConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.IDressModel
    public String getDressId() {
        FlexDataNode dataNode = getDataNode();
        IDressModel.Companion.getClass();
        return (String) dataNode.get(C21197317qa.LIZIZ, "");
    }

    @Override // com.bytedance.android.live.profit.dress.IDressModel
    public String getDressName() {
        FlexDataNode dataNode = getDataNode();
        IDressModel.Companion.getClass();
        return (String) dataNode.get(C21197317qa.LIZLLL, "");
    }

    @Override // com.bytedance.android.live.profit.dress.IDressModel
    public int getDressType() {
        FlexDataNode dataNode = getDataNode();
        IDressModel.Companion.getClass();
        return ((Integer) dataNode.get(C21197317qa.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.profit.dress.IDressModel
    public long getPriority() {
        FlexDataNode dataNode = getDataNode();
        IDressModel.Companion.getClass();
        return ((Long) dataNode.get(C21197317qa.LJ, 0L)).longValue();
    }

    public IDressModelFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IDressModel.class));
        IDressModel.Companion.getClass();
        this.avatarBorderConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197317qa.LJFF, null);
        this.enterEffectConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197317qa.LJI, null);
        this.badgeConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197317qa.LJII, null);
        this.profileSkinConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197317qa.LJIIIIZZ, null);
        this.guestBattleThemeElementDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197317qa.LJIIIZ, null);
        this.openAssetConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197317qa.LJIIJ, null);
        this.redEnvelopeSkinDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197317qa.LJIIJJI, null);
        this.rolePropConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197317qa.LJIIL, null);
        this.linkmicDecorationConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197317qa.LJIILIIL, null);
        this.linkmicRealTimeChorusConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197317qa.LJIILJJIL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IDressModelFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IDressModel.Companion.getClass();
        this.avatarBorderConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197317qa.LJFF, null);
        this.enterEffectConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197317qa.LJI, null);
        this.badgeConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197317qa.LJII, null);
        this.profileSkinConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197317qa.LJIIIIZZ, null);
        this.guestBattleThemeElementDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197317qa.LJIIIZ, null);
        this.openAssetConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197317qa.LJIIJ, null);
        this.redEnvelopeSkinDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197317qa.LJIIJJI, null);
        this.rolePropConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197317qa.LJIIL, null);
        this.linkmicDecorationConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197317qa.LJIILIIL, null);
        this.linkmicRealTimeChorusConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197317qa.LJIILJJIL, null);
        getDataNode().initWith(reader, C21197317qa.LJIILL);
    }
}
