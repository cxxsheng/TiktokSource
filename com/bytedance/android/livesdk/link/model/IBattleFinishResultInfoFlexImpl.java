package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0ACW;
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
public class IBattleFinishResultInfoFlexImpl extends FlexModelBase<IBattleFinishResultInfo> implements IBattleFinishResultInfo, C07WH {
    public final List<IBattleDataScore> battleScorePairList;
    public final IBattleMessageSetting battleSetting;
    public NullableCachedModelProperty<IBattleMessageSetting> battleSettingDelegate;
    public final Map<String, IBattleUserInfo> battleUserInfoMap;
    public final IBreakthroughInfo breakthroughInfo;
    public NullableCachedModelProperty<IBreakthroughInfo> breakthroughInfoDelegate;
    public final int endReason;
    public final String eventTrackingInfo;
    public final ILinkMicBattleFinishExtra finishExtra;
    public NullableCachedModelProperty<ILinkMicBattleFinishExtra> finishExtraDelegate;
    public final Map<String, IBattleStarActivityGradeChange> gradeChanges;
    public final IBattleSkinConfig skinConfig;
    public NullableCachedModelProperty<IBattleSkinConfig> skinConfigDelegate;
    public final int skinType;
    public final ISurvivalInfo survivalInfo;
    public NullableCachedModelProperty<ISurvivalInfo> survivalInfoDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IBattleFinishResultInfo
    public IBattleMessageSetting getBattleSetting() {
        return this.battleSettingDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleFinishResultInfo
    public IBreakthroughInfo getBreakthroughInfo() {
        return this.breakthroughInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleFinishResultInfo
    public ILinkMicBattleFinishExtra getFinishExtra() {
        return this.finishExtraDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleFinishResultInfo
    public IBattleSkinConfig getSkinConfig() {
        return this.skinConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleFinishResultInfo
    public ISurvivalInfo getSurvivalInfo() {
        return this.survivalInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleFinishResultInfo
    public List<IBattleDataScore> getBattleScorePairList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleFinishResultInfo.Companion.getClass();
        return (List) dataNode.get(C0ACW.LIZJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleFinishResultInfo
    public int getEndReason() {
        FlexDataNode dataNode = getDataNode();
        IBattleFinishResultInfo.Companion.getClass();
        return ((Integer) dataNode.get(C0ACW.LIZLLL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleFinishResultInfo
    public String getEventTrackingInfo() {
        FlexDataNode dataNode = getDataNode();
        IBattleFinishResultInfo.Companion.getClass();
        return (String) dataNode.get(C0ACW.LJII, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleFinishResultInfo
    public int getSkinType() {
        FlexDataNode dataNode = getDataNode();
        IBattleFinishResultInfo.Companion.getClass();
        return ((Integer) dataNode.get(C0ACW.LJI, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleFinishResultInfo
    public Map<String, IBattleUserInfo> getBattleUserInfoMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IBattleFinishResultInfo.Companion.getClass();
        Map map = (Map) dataNode.get(C0ACW.LJIIJ, linkedHashMap);
        if (map == null) {
            return null;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap2.put(entry.getKey().toString(), entry.getValue());
        }
        return linkedHashMap2;
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleFinishResultInfo
    public Map<String, IBattleStarActivityGradeChange> getGradeChanges() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IBattleFinishResultInfo.Companion.getClass();
        Map map = (Map) dataNode.get(C0ACW.LJIIJJI, linkedHashMap);
        if (map == null) {
            return null;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap2.put(entry.getKey().toString(), entry.getValue());
        }
        return linkedHashMap2;
    }

    public IBattleFinishResultInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleFinishResultInfo.class));
        IBattleFinishResultInfo.Companion.getClass();
        this.battleSettingDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACW.LIZIZ, null);
        this.breakthroughInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACW.LJ, null);
        this.skinConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACW.LJFF, null);
        this.survivalInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACW.LJIIIIZZ, null);
        this.finishExtraDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACW.LJIIIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleFinishResultInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleFinishResultInfo.Companion.getClass();
        this.battleSettingDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACW.LIZIZ, null);
        this.breakthroughInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACW.LJ, null);
        this.skinConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACW.LJFF, null);
        this.survivalInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACW.LJIIIIZZ, null);
        this.finishExtraDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACW.LJIIIZ, null);
        getDataNode().initWith(reader, C0ACW.LJIIL);
    }
}
