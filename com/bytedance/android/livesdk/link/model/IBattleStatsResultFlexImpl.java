package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0ACT;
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
public class IBattleStatsResultFlexImpl extends FlexModelBase<IBattleStatsResult> implements IBattleStatsResult, C07WH {
    public final List<IBattleDataScore> battleScorePairList;
    public final IBattleDataSetting battleSetting;
    public NullableCachedModelProperty<IBattleDataSetting> battleSettingDelegate;
    public final Map<String, IBattleUserInfo> battleUserInfoMap;
    public final IBreakthroughInfo breakthroughInfo;
    public NullableCachedModelProperty<IBreakthroughInfo> breakthroughInfoDelegate;
    public final long channelId;
    public final IChannelInfo channelInfo;
    public NullableCachedModelProperty<IChannelInfo> channelInfoDelegate;
    public final String guestId;
    public final List<IMvpListInfo> mvpListInfoList;
    public final IBattleSkinConfig skinConfig;
    public NullableCachedModelProperty<IBattleSkinConfig> skinConfigDelegate;
    public final int skinType;
    public final ITeamTask teamTask;
    public NullableCachedModelProperty<ITeamTask> teamTaskDelegate;
    public final String teamTaskJson;

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsResult
    public IBattleDataSetting getBattleSetting() {
        return this.battleSettingDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsResult
    public IBreakthroughInfo getBreakthroughInfo() {
        return this.breakthroughInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsResult
    public IChannelInfo getChannelInfo() {
        return this.channelInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsResult
    public IBattleSkinConfig getSkinConfig() {
        return this.skinConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsResult
    public ITeamTask getTeamTask() {
        return this.teamTaskDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsResult
    public List<IBattleDataScore> getBattleScorePairList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleStatsResult.Companion.getClass();
        return (List) dataNode.get(C0ACT.LJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsResult
    public long getChannelId() {
        FlexDataNode dataNode = getDataNode();
        IBattleStatsResult.Companion.getClass();
        return ((Long) dataNode.get(C0ACT.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsResult
    public String getGuestId() {
        FlexDataNode dataNode = getDataNode();
        IBattleStatsResult.Companion.getClass();
        Long l = (Long) dataNode.get(C0ACT.LJIIJJI, null);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsResult
    public List<IMvpListInfo> getMvpListInfoList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleStatsResult.Companion.getClass();
        return (List) dataNode.get(C0ACT.LJFF, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsResult
    public int getSkinType() {
        FlexDataNode dataNode = getDataNode();
        IBattleStatsResult.Companion.getClass();
        return ((Integer) dataNode.get(C0ACT.LJI, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsResult
    public String getTeamTaskJson() {
        FlexDataNode dataNode = getDataNode();
        IBattleStatsResult.Companion.getClass();
        return (String) dataNode.get(C0ACT.LJIIIIZZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStatsResult
    public Map<String, IBattleUserInfo> getBattleUserInfoMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IBattleStatsResult.Companion.getClass();
        Map map = (Map) dataNode.get(C0ACT.LJIIL, linkedHashMap);
        if (map == null) {
            return null;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap2.put(entry.getKey().toString(), entry.getValue());
        }
        return linkedHashMap2;
    }

    public IBattleStatsResultFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleStatsResult.class));
        IBattleStatsResult.Companion.getClass();
        this.channelInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACT.LIZJ, null);
        this.battleSettingDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACT.LIZLLL, null);
        this.teamTaskDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACT.LJII, null);
        this.skinConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACT.LJIIIZ, null);
        this.breakthroughInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACT.LJIIJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleStatsResultFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleStatsResult.Companion.getClass();
        this.channelInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACT.LIZJ, null);
        this.battleSettingDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACT.LIZLLL, null);
        this.teamTaskDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACT.LJII, null);
        this.skinConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACT.LJIIIZ, null);
        this.breakthroughInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACT.LJIIJ, null);
        getDataNode().initWith(reader, C0ACT.LJIILIIL);
    }
}
