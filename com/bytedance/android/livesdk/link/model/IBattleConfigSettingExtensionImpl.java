package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AW1;
import X.C21248617yr;
import com.bytedance.android.livesdk.link.model.bridge.IBattleConfigSettingBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleConfigSettingExtensionImpl extends ModelExtensionBase<IBattleConfigSettingBridge, IBattleConfigSetting> implements IBattleConfigSetting, C07WH {
    public String activityId;
    public int activityMode;
    public final IBreakthroughConfig breakthroughConfig;
    public NullableCachedModelProperty<IBreakthroughConfig> breakthroughConfigDelegate;
    public ICustomConfig customConfig;
    public NullableCachedModelProperty<ICustomConfig> customConfigDelegate;
    public final String fromAnchorID;
    public int modType;
    public int playMode;
    public final ISeasonConfig seasonConfig;
    public NullableCachedModelProperty<ISeasonConfig> seasonConfigDelegate;
    public IBattleSelfData selfData;
    public NullableCachedModelProperty<IBattleSelfData> selfDataDelegate;
    public final IBattleSelfSettingRate selfSettingRate;
    public NullableCachedModelProperty<IBattleSelfSettingRate> selfSettingRateDelegate;
    public IBattleShellConfig shellConfig;
    public NullableCachedModelProperty<IBattleShellConfig> shellConfigDelegate;
    public ISpecifyGiftConfig specifyGiftConfig;
    public NullableCachedModelProperty<ISpecifyGiftConfig> specifyGiftConfigDelegate;
    public final ISurvivalConfig survivalConfig;
    public NullableCachedModelProperty<ISurvivalConfig> survivalConfigDelegate;
    public int teamMode;
    public IVoteSetting voteData;
    public NullableCachedModelProperty<IVoteSetting> voteDataDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IBattleConfigSetting
    public IBreakthroughConfig getBreakthroughConfig() {
        return this.breakthroughConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConfigSetting
    public ICustomConfig getCustomConfig() {
        return this.customConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConfigSetting
    public ISeasonConfig getSeasonConfig() {
        return this.seasonConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConfigSetting
    public IBattleSelfData getSelfData() {
        return this.selfDataDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConfigSetting
    public IBattleSelfSettingRate getSelfSettingRate() {
        return this.selfSettingRateDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConfigSetting
    public IBattleShellConfig getShellConfig() {
        return this.shellConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConfigSetting
    public ISpecifyGiftConfig getSpecifyGiftConfig() {
        return this.specifyGiftConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConfigSetting
    public ISurvivalConfig getSurvivalConfig() {
        return this.survivalConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConfigSetting
    public IVoteSetting getVoteData() {
        return this.voteDataDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConfigSetting
    public void setCustomConfig(ICustomConfig iCustomConfig) {
        this.customConfigDelegate.setValue(iCustomConfig);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConfigSetting
    public void setSelfData(IBattleSelfData iBattleSelfData) {
        this.selfDataDelegate.setValue(iBattleSelfData);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConfigSetting
    public void setShellConfig(IBattleShellConfig iBattleShellConfig) {
        this.shellConfigDelegate.setValue(iBattleShellConfig);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConfigSetting
    public void setSpecifyGiftConfig(ISpecifyGiftConfig iSpecifyGiftConfig) {
        this.specifyGiftConfigDelegate.setValue(iSpecifyGiftConfig);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConfigSetting
    public void setVoteData(IVoteSetting iVoteSetting) {
        this.voteDataDelegate.setValue(iVoteSetting);
    }

    public IBattleConfigSettingExtensionImpl() {
        this((IBattleConfigSettingBridge) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSettingBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConfigSetting
    public String getActivityId() {
        FlexDataNode dataNode = getDataNode();
        IBattleConfigSetting.Companion.getClass();
        return (String) dataNode.get(C0AW1.LJFF, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConfigSetting
    public int getActivityMode() {
        FlexDataNode dataNode = getDataNode();
        IBattleConfigSetting.Companion.getClass();
        return ((Integer) dataNode.get(C0AW1.LJIIL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConfigSetting
    public String getFromAnchorID() {
        FlexDataNode dataNode = getDataNode();
        IBattleConfigSetting.Companion.getClass();
        Long l = (Long) dataNode.get(C0AW1.LJIILL, 0L);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConfigSetting
    public int getModType() {
        FlexDataNode dataNode = getDataNode();
        IBattleConfigSetting.Companion.getClass();
        return ((Integer) dataNode.get(C0AW1.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConfigSetting
    public int getPlayMode() {
        FlexDataNode dataNode = getDataNode();
        IBattleConfigSetting.Companion.getClass();
        return ((Integer) dataNode.get(C0AW1.LJIIJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConfigSetting
    public int getTeamMode() {
        FlexDataNode dataNode = getDataNode();
        IBattleConfigSetting.Companion.getClass();
        return ((Integer) dataNode.get(C0AW1.LJIIJJI, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConfigSetting
    public void setActivityId(String str) {
        FlexDataNode dataNode = getDataNode();
        IBattleConfigSetting.Companion.getClass();
        dataNode.set(C0AW1.LJFF, str);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConfigSetting
    public void setActivityMode(int i) {
        FlexDataNode dataNode = getDataNode();
        IBattleConfigSetting.Companion.getClass();
        dataNode.set(C0AW1.LJIIL, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConfigSetting
    public void setModType(int i) {
        FlexDataNode dataNode = getDataNode();
        IBattleConfigSetting.Companion.getClass();
        dataNode.set(C0AW1.LIZIZ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConfigSetting
    public void setPlayMode(int i) {
        FlexDataNode dataNode = getDataNode();
        IBattleConfigSetting.Companion.getClass();
        dataNode.set(C0AW1.LJIIJ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleConfigSetting
    public void setTeamMode(int i) {
        FlexDataNode dataNode = getDataNode();
        IBattleConfigSetting.Companion.getClass();
        dataNode.set(C0AW1.LJIIJJI, Integer.valueOf(i));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IBattleConfigSettingExtensionImpl(IBattleConfigSettingBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IBattleConfigSetting.Companion.getClass();
        this.selfDataDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0AW1.LIZJ, null);
        this.voteDataDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0AW1.LIZLLL, null);
        this.selfSettingRateDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0AW1.LJ, null);
        this.shellConfigDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0AW1.LJI, null);
        this.specifyGiftConfigDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0AW1.LJII, null);
        this.breakthroughConfigDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0AW1.LJIIIIZZ, null);
        this.survivalConfigDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0AW1.LJIIIZ, null);
        this.seasonConfigDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0AW1.LJIILIIL, null);
        this.customConfigDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0AW1.LJIILJJIL, null);
    }
}
