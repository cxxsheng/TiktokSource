package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AXK;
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
/* loaded from: classes51.dex */
public class IBattleDataSettingFlexImpl extends FlexModelBase<IBattleDataSetting> implements IBattleDataSetting, C07WH {
    public final long _bloodDisplayDuration;
    public final String activityType;
    public final String bannerUrl;
    public final IBattleBarConfig barConfig;
    public NullableCachedModelProperty<IBattleBarConfig> barConfigDelegate;
    public final String battleConfig;
    public final IBattleConfigSetting battleConfigSetting;
    public NullableCachedModelProperty<IBattleConfigSetting> battleConfigSettingDelegate;
    public final long battleId;
    public final int battleType;
    public final long channelId;
    public final String disconnectToastContent;
    public final boolean displayLastResult;
    public final long duration;
    public final long finished;
    public final IBattleBarConfig hotsoonBarConfig;
    public NullableCachedModelProperty<IBattleBarConfig> hotsoonBarConfigDelegate;
    public final String hotsoonNotifySchemeUrl;
    public final String initiatorId;
    public final int inviteType;
    public final String lynxData;
    public final long matchType;
    public final int mode;
    public final boolean needCloseLinkmic;
    public final String notifySchemeUrl;
    public final int optimizeVersion;
    public final List<Integer> playTags;
    public final IBattleTitleConfig punishConfig;
    public NullableCachedModelProperty<IBattleTitleConfig> punishConfigDelegate;
    public long punishDuration;
    public final boolean punishOptimizeOn;
    public final long punishStartTimeMs;
    public final long startTimeMs;
    public final long statusDisplayDuration;
    public final long stealTowerDuration;
    public final String theme;
    public final IBattleTitleConfig titleConfig;
    public NullableCachedModelProperty<IBattleTitleConfig> titleConfigDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting, X.InterfaceC20910516lQ
    public IBattleBarConfig getBarConfig() {
        return this.barConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting, X.InterfaceC20910516lQ
    public IBattleConfigSetting getBattleConfigSetting() {
        return this.battleConfigSettingDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting
    public IBattleBarConfig getHotsoonBarConfig() {
        return this.hotsoonBarConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting, X.InterfaceC20910516lQ
    public IBattleTitleConfig getPunishConfig() {
        return this.punishConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting, X.InterfaceC20910516lQ
    public IBattleTitleConfig getTitleConfig() {
        return this.titleConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting
    public String getActivityType() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return (String) dataNode.get(C0AXK.LJJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting
    public String getBannerUrl() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return (String) dataNode.get(C0AXK.LJIIIIZZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting
    public String getBattleConfig() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return (String) dataNode.get(C0AXK.LJIIIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting, X.InterfaceC20910516lQ
    public long getBattleId() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AXK.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting, X.InterfaceC20910516lQ
    public int getBattleType() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return ((Integer) dataNode.get(C0AXK.LJJIII, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting, X.InterfaceC20910516lQ
    public long getChannelId() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AXK.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting
    public String getDisconnectToastContent() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return (String) dataNode.get(C0AXK.LJIJJLI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting, X.InterfaceC20910516lQ
    public boolean getDisplayLastResult() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return ((Boolean) dataNode.get(C0AXK.LJJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting, X.InterfaceC20910516lQ
    public long getDuration() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AXK.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting
    public long getFinished() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AXK.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting
    public String getHotsoonNotifySchemeUrl() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return (String) dataNode.get(C0AXK.LJIIL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting
    public String getInitiatorId() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        Long l = (Long) dataNode.get(C0AXK.LJJIJIIJI, null);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting, X.InterfaceC20910516lQ
    public int getInviteType() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return ((Integer) dataNode.get(C0AXK.LJJIFFI, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting, X.InterfaceC20910516lQ
    public String getLynxData() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return (String) dataNode.get(C0AXK.LJJIJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting, X.InterfaceC20910516lQ
    public long getMatchType() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AXK.LJII, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting, X.InterfaceC20910516lQ
    public int getMode() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return ((Integer) dataNode.get(C0AXK.LJIIJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting, X.InterfaceC20910516lQ
    public boolean getNeedCloseLinkmic() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return ((Boolean) dataNode.get(C0AXK.LJIL, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting
    public String getNotifySchemeUrl() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return (String) dataNode.get(C0AXK.LJIIJJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting
    public int getOptimizeVersion() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return ((Integer) dataNode.get(C0AXK.LJIIZILJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting
    public List<Integer> getPlayTags() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        List<Integer> list = (List) dataNode.get(C0AXK.LJJIIZ, arrayList);
        if (list == null) {
            return null;
        }
        return list;
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting, X.InterfaceC20910516lQ
    public long getPunishDuration() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AXK.LJIILL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting, X.InterfaceC20910516lQ
    public boolean getPunishOptimizeOn() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return ((Boolean) dataNode.get(C0AXK.LJIJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting, X.InterfaceC20910516lQ
    public long getPunishStartTimeMs() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AXK.LJIILLIIL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting, X.InterfaceC20910516lQ
    public long getStartTimeMs() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AXK.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting, X.InterfaceC20910516lQ
    public long getStatusDisplayDuration() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AXK.LJIJJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting, X.InterfaceC20910516lQ
    public long getStealTowerDuration() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AXK.LJJIIZI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting, X.InterfaceC20910516lQ
    public String getTheme() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return (String) dataNode.get(C0AXK.LJFF, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting, X.InterfaceC20910516lQ
    public long get_bloodDisplayDuration() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AXK.LJIJI, 0L)).longValue();
    }

    public IBattleDataSettingFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleDataSetting.class));
        IBattleDataSetting.Companion.getClass();
        this.titleConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXK.LJIILIIL, null);
        this.punishConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXK.LJIILJJIL, null);
        this.battleConfigSettingDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXK.LJJII, null);
        this.barConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXK.LJJIIJ, null);
        this.hotsoonBarConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXK.LJJIIJZLJL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataSetting, X.InterfaceC20910516lQ
    public void setPunishDuration(long j) {
        FlexDataNode dataNode = getDataNode();
        IBattleDataSetting.Companion.getClass();
        dataNode.set(C0AXK.LJIILL, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleDataSettingFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleDataSetting.Companion.getClass();
        this.titleConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXK.LJIILIIL, null);
        this.punishConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXK.LJIILJJIL, null);
        this.battleConfigSettingDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXK.LJJII, null);
        this.barConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXK.LJJIIJ, null);
        this.hotsoonBarConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXK.LJJIIJZLJL, null);
        getDataNode().initWith(reader, C0AXK.LJJIJIIJIL);
    }
}
