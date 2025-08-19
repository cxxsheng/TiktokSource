package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AXJ;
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
public class IBattleMessageSettingFlexImpl extends FlexModelBase<IBattleMessageSetting> implements IBattleMessageSetting, C07WH {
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

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting, X.InterfaceC20910516lQ
    public IBattleBarConfig getBarConfig() {
        return this.barConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting, X.InterfaceC20910516lQ
    public IBattleConfigSetting getBattleConfigSetting() {
        return this.battleConfigSettingDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting
    public IBattleBarConfig getHotsoonBarConfig() {
        return this.hotsoonBarConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting, X.InterfaceC20910516lQ
    public IBattleTitleConfig getPunishConfig() {
        return this.punishConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting, X.InterfaceC20910516lQ
    public IBattleTitleConfig getTitleConfig() {
        return this.titleConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting
    public String getActivityType() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        return (String) dataNode.get(C0AXJ.LJJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting
    public String getBannerUrl() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        return (String) dataNode.get(C0AXJ.LJII, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting
    public String getBattleConfig() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        return (String) dataNode.get(C0AXJ.LJIIIIZZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting, X.InterfaceC20910516lQ
    public long getBattleId() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AXJ.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting, X.InterfaceC20910516lQ
    public int getBattleType() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        return ((Integer) dataNode.get(C0AXJ.LJJII, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting, X.InterfaceC20910516lQ
    public long getChannelId() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AXJ.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting
    public String getDisconnectToastContent() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        return (String) dataNode.get(C0AXJ.LJIJJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting, X.InterfaceC20910516lQ
    public boolean getDisplayLastResult() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        return ((Boolean) dataNode.get(C0AXJ.LJIL, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting, X.InterfaceC20910516lQ
    public long getDuration() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AXJ.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting
    public String getHotsoonNotifySchemeUrl() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        return (String) dataNode.get(C0AXJ.LJIIJJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting
    public String getInitiatorId() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        Long l = (Long) dataNode.get(C0AXJ.LJJIJ, null);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting, X.InterfaceC20910516lQ
    public int getInviteType() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        return ((Integer) dataNode.get(C0AXJ.LJJI, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting, X.InterfaceC20910516lQ
    public String getLynxData() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        return (String) dataNode.get(C0AXJ.LJJIIZI, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting, X.InterfaceC20910516lQ
    public long getMatchType() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AXJ.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting, X.InterfaceC20910516lQ
    public int getMode() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        return ((Integer) dataNode.get(C0AXJ.LJIIIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting, X.InterfaceC20910516lQ
    public boolean getNeedCloseLinkmic() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        return ((Boolean) dataNode.get(C0AXJ.LJIJJLI, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting
    public String getNotifySchemeUrl() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        return (String) dataNode.get(C0AXJ.LJIIJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting
    public int getOptimizeVersion() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        return ((Integer) dataNode.get(C0AXJ.LJIILLIIL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting
    public List<Integer> getPlayTags() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        List<Integer> list = (List) dataNode.get(C0AXJ.LJJIIJZLJL, arrayList);
        if (list == null) {
            return null;
        }
        return list;
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting, X.InterfaceC20910516lQ
    public long getPunishDuration() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AXJ.LJIILJJIL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting, X.InterfaceC20910516lQ
    public boolean getPunishOptimizeOn() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        return ((Boolean) dataNode.get(C0AXJ.LJIIZILJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting, X.InterfaceC20910516lQ
    public long getPunishStartTimeMs() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AXJ.LJIILL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting, X.InterfaceC20910516lQ
    public long getStartTimeMs() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AXJ.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting, X.InterfaceC20910516lQ
    public long getStatusDisplayDuration() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AXJ.LJIJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting, X.InterfaceC20910516lQ
    public long getStealTowerDuration() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AXJ.LJJIIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting, X.InterfaceC20910516lQ
    public String getTheme() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        return (String) dataNode.get(C0AXJ.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting, X.InterfaceC20910516lQ
    public long get_bloodDisplayDuration() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AXJ.LJIJ, 0L)).longValue();
    }

    public IBattleMessageSettingFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleMessageSetting.class));
        IBattleMessageSetting.Companion.getClass();
        this.titleConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXJ.LJIIL, null);
        this.punishConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXJ.LJIILIIL, null);
        this.battleConfigSettingDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXJ.LJJIFFI, null);
        this.barConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXJ.LJJIII, null);
        this.hotsoonBarConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXJ.LJJIIJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageSetting, X.InterfaceC20910516lQ
    public void setPunishDuration(long j) {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageSetting.Companion.getClass();
        dataNode.set(C0AXJ.LJIILJJIL, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleMessageSettingFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleMessageSetting.Companion.getClass();
        this.titleConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXJ.LJIIL, null);
        this.punishConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXJ.LJIILIIL, null);
        this.battleConfigSettingDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXJ.LJJIFFI, null);
        this.barConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXJ.LJJIII, null);
        this.hotsoonBarConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXJ.LJJIIJ, null);
        getDataNode().initWith(reader, C0AXJ.LJJIJIIJI);
    }
}
