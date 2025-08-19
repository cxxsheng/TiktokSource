package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0ACR;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleStatsMetaFlexImpl extends FlexModelBase<IBattleStatsMeta> implements IBattleStatsMeta, C07WH {
    public final String battleEffectInfo;
    public final long battleId;
    public final List<IBattleDataScore> battleScorePairList;
    public final IBattleDataSetting battleSetting;
    public NullableCachedModelProperty<IBattleDataSetting> battleSettingDelegate;
    public final Map<String, IBattleUserInfo> battleUserInfoMap;
    public final IBreakthroughInfo breakthroughInfo;
    public NullableCachedModelProperty<IBreakthroughInfo> breakthroughInfoDelegate;
    public final long channelId;
    public final IChannelInfo channelInfo;
    public NullableCachedModelProperty<IChannelInfo> channelInfoDelegate;
    public final String eventTrackingInfo;
    public final String loserId;
    public final String metaLynxData;
    public final Map<Long, IMultiTeamInfo> multiPkTeam;
    public final List<IMvpListInfo> mvpListInfoList;
    public final IBattleSkinConfig skinConfig;
    public NullableCachedModelProperty<IBattleSkinConfig> skinConfigDelegate;
    public final int skinType;
    public final ISurvivalInfo survivalInfo;
    public NullableCachedModelProperty<ISurvivalInfo> survivalInfoDelegate;
    public final ITeamTask teamTask;
    public NullableCachedModelProperty<ITeamTask> teamTaskDelegate;
    public final String teamTaskJson;

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsMeta
    public IBattleDataSetting getBattleSetting() {
        return this.battleSettingDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsMeta
    public IBreakthroughInfo getBreakthroughInfo() {
        return this.breakthroughInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsMeta
    public IChannelInfo getChannelInfo() {
        return this.channelInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsMeta
    public IBattleSkinConfig getSkinConfig() {
        return this.skinConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsMeta
    public ISurvivalInfo getSurvivalInfo() {
        return this.survivalInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsMeta
    public ITeamTask getTeamTask() {
        return this.teamTaskDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsMeta
    public String getBattleEffectInfo() {
        FlexDataNode dataNode = getDataNode();
        IBattleStatsMeta.Companion.getClass();
        return (String) dataNode.get(C0ACR.LJIILJJIL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsMeta
    public long getBattleId() {
        FlexDataNode dataNode = getDataNode();
        IBattleStatsMeta.Companion.getClass();
        return ((Long) dataNode.get(C0ACR.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsMeta
    public List<IBattleDataScore> getBattleScorePairList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleStatsMeta.Companion.getClass();
        return (List) dataNode.get(C0ACR.LJI, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsMeta
    public long getChannelId() {
        FlexDataNode dataNode = getDataNode();
        IBattleStatsMeta.Companion.getClass();
        return ((Long) dataNode.get(C0ACR.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsMeta
    public String getEventTrackingInfo() {
        FlexDataNode dataNode = getDataNode();
        IBattleStatsMeta.Companion.getClass();
        return (String) dataNode.get(C0ACR.LJIILLIIL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsMeta
    public String getLoserId() {
        FlexDataNode dataNode = getDataNode();
        IBattleStatsMeta.Companion.getClass();
        Long l = (Long) dataNode.get(C0ACR.LJIIZILJ, 0L);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsMeta
    public String getMetaLynxData() {
        FlexDataNode dataNode = getDataNode();
        IBattleStatsMeta.Companion.getClass();
        return (String) dataNode.get(C0ACR.LJIILL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsMeta
    public Map<Long, IMultiTeamInfo> getMultiPkTeam() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IBattleStatsMeta.Companion.getClass();
        Map<Long, IMultiTeamInfo> map = (Map) dataNode.get(C0ACR.LJII, linkedHashMap);
        if (map == null) {
            return null;
        }
        return map;
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsMeta
    public List<IMvpListInfo> getMvpListInfoList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleStatsMeta.Companion.getClass();
        return (List) dataNode.get(C0ACR.LJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsMeta
    public int getSkinType() {
        FlexDataNode dataNode = getDataNode();
        IBattleStatsMeta.Companion.getClass();
        return ((Integer) dataNode.get(C0ACR.LJIIIIZZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsMeta
    public String getTeamTaskJson() {
        FlexDataNode dataNode = getDataNode();
        IBattleStatsMeta.Companion.getClass();
        return (String) dataNode.get(C0ACR.LJIILIIL, "");
    }

    public IBattleStatsMetaFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleStatsMeta.class));
        IBattleStatsMeta.Companion.getClass();
        this.battleSettingDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACR.LIZLLL, null);
        this.channelInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACR.LJFF, null);
        this.teamTaskDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACR.LJIIIZ, null);
        this.skinConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACR.LJIIJ, null);
        this.breakthroughInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACR.LJIIJJI, null);
        this.survivalInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACR.LJIIL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsMeta
    public Map<String, IBattleUserInfo> getBattleUserInfoMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IBattleStatsMeta.Companion.getClass();
        Map map = (Map) dataNode.get(C0ACR.LJIJ, linkedHashMap);
        if (map == null) {
            return null;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap2.put(entry.getKey().toString(), entry.getValue());
        }
        return linkedHashMap2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleStatsMetaFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleStatsMeta.Companion.getClass();
        this.battleSettingDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACR.LIZLLL, null);
        this.channelInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACR.LJFF, null);
        this.teamTaskDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACR.LJIIIZ, null);
        this.skinConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACR.LJIIJ, null);
        this.breakthroughInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACR.LJIIJJI, null);
        this.survivalInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACR.LJIIL, null);
        getDataNode().initWith(reader, C0ACR.LJIJI);
    }
}
