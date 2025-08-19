package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0ACU;
import X.C21248617yr;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.message.model.ILinkMicBattleFinishMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkMicBattleFinishMessageExtensionImpl extends ModelExtensionBase<ILinkMicBattleFinishMessageBridge, ILinkMicBattleFinishMessage> implements ILinkMicBattleFinishMessage, C07WH {
    public final ILinkMicBattleFinishExtra battleFinishExtra;
    public NullableCachedModelProperty<ILinkMicBattleFinishExtra> battleFinishExtraDelegate;
    public final List<IBattleDataScore> battleScorePairList;
    public final IBattleMessageSetting battleSetting;
    public NullableCachedModelProperty<IBattleMessageSetting> battleSettingDelegate;
    public final Map<String, IBattleUserInfo> battleUserInfoMap;
    public final IBreakthroughInfo breakthroughInfo;
    public NullableCachedModelProperty<IBreakthroughInfo> breakthroughInfoDelegate;
    public final String cutShortPrompt;
    public final boolean cutShortWin;
    public final int endReason;
    public final String eventTrackingInfo;
    public final Map<String, IBattleStarActivityGradeChange> gradeChanges;
    public final int killFinishType;
    public final IBattleSkinConfig skinConfig;
    public NullableCachedModelProperty<IBattleSkinConfig> skinConfigDelegate;
    public final int skinType;
    public final ISurvivalInfo survivalInfo;
    public NullableCachedModelProperty<ISurvivalInfo> survivalInfoDelegate;

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage
    public ILinkMicBattleFinishExtra getBattleFinishExtra() {
        return this.battleFinishExtraDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage
    public IBattleMessageSetting getBattleSetting() {
        return this.battleSettingDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage
    public IBreakthroughInfo getBreakthroughInfo() {
        return this.breakthroughInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage, com.bytedance.android.livesdk.message.model.ILinkMicBattleFinishMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage
    public IBattleSkinConfig getSkinConfig() {
        return this.skinConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage
    public ISurvivalInfo getSurvivalInfo() {
        return this.survivalInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage, com.bytedance.android.livesdk.message.model.ILinkMicBattleFinishMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public ILinkMicBattleFinishMessageExtensionImpl() {
        this((ILinkMicBattleFinishMessageBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkMicBattleFinishMessageBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage
    public List<IBattleDataScore> getBattleScorePairList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleFinishMessage.Companion.getClass();
        return (List) dataNode.get(C0ACU.LIZLLL, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage
    public String getCutShortPrompt() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleFinishMessage.Companion.getClass();
        return (String) dataNode.get(C0ACU.LJFF, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage
    public boolean getCutShortWin() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleFinishMessage.Companion.getClass();
        return ((Boolean) dataNode.get(C0ACU.LJI, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage, X.InterfaceC20923516nW
    public int getEndReason() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleFinishMessage.Companion.getClass();
        return ((Integer) dataNode.get(C0ACU.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage
    public String getEventTrackingInfo() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleFinishMessage.Companion.getClass();
        return (String) dataNode.get(C0ACU.LJIIJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage
    public int getKillFinishType() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleFinishMessage.Companion.getClass();
        return ((Integer) dataNode.get(C0ACU.LJII, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage
    public int getSkinType() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleFinishMessage.Companion.getClass();
        return ((Integer) dataNode.get(C0ACU.LJIIIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage
    public Map<String, IBattleUserInfo> getBattleUserInfoMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleFinishMessage.Companion.getClass();
        Map map = (Map) dataNode.get(C0ACU.LJIILIIL, linkedHashMap);
        if (map == null) {
            return null;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap2.put(entry.getKey().toString(), entry.getValue());
        }
        return linkedHashMap2;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage
    public Map<String, IBattleStarActivityGradeChange> getGradeChanges() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleFinishMessage.Companion.getClass();
        Map map = (Map) dataNode.get(C0ACU.LJIILJJIL, linkedHashMap);
        if (map == null) {
            return null;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap2.put(entry.getKey().toString(), entry.getValue());
        }
        return linkedHashMap2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkMicBattleFinishMessageExtensionImpl(ILinkMicBattleFinishMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ILinkMicBattleFinishMessage.Companion.getClass();
        this.battleSettingDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0ACU.LIZJ, null);
        this.skinConfigDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0ACU.LJ, null);
        this.breakthroughInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0ACU.LJIIIIZZ, null);
        this.survivalInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0ACU.LJIIJJI, null);
        this.battleFinishExtraDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0ACU.LJIIL, null);
    }
}
