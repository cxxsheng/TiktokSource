package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267710AUk;
import com.bytedance.android.livesdk.link.model.IRivalExtraInfo;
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
public class IRivalExtraInfoFlexImpl extends FlexModelBase<IRivalExtraInfo> implements IRivalExtraInfo, C07WH {
    public final IAnchorBattleUserSettings anchorBattleSetting;
    public NullableCachedModelProperty<IAnchorBattleUserSettings> anchorBattleSettingDelegate;
    public final int anchorLayer;
    public final IAnchorLinkmicUserSettings anchorLinkmicUserSettings;
    public NullableCachedModelProperty<IAnchorLinkmicUserSettings> anchorLinkmicUserSettingsDelegate;
    public final IRivalExtraInfo.IGameInfo gameInfo;
    public NullableCachedModelProperty<IRivalExtraInfo.IGameInfo> gameInfoDelegate;
    public final String label;
    public final ILinkerInfo linkerInfo;
    public NullableCachedModelProperty<ILinkerInfo> linkerInfoDelegate;
    public final String recommendInfo;
    public final int serverInviteType;
    public final String signExtra;
    public final String text;
    public final int text_type;
    public final long videoShowScore;

    @Override // com.bytedance.android.livesdk.link.model.IRivalExtraInfo
    public IAnchorBattleUserSettings getAnchorBattleSetting() {
        return this.anchorBattleSettingDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalExtraInfo
    public IAnchorLinkmicUserSettings getAnchorLinkmicUserSettings() {
        return this.anchorLinkmicUserSettingsDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalExtraInfo
    public IRivalExtraInfo.IGameInfo getGameInfo() {
        return this.gameInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalExtraInfo
    public ILinkerInfo getLinkerInfo() {
        return this.linkerInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalExtraInfo
    public int getAnchorLayer() {
        FlexDataNode dataNode = getDataNode();
        IRivalExtraInfo.Companion.getClass();
        return ((Integer) dataNode.get(C267710AUk.LJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalExtraInfo
    public String getLabel() {
        FlexDataNode dataNode = getDataNode();
        IRivalExtraInfo.Companion.getClass();
        return (String) dataNode.get(C267710AUk.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalExtraInfo
    public String getRecommendInfo() {
        FlexDataNode dataNode = getDataNode();
        IRivalExtraInfo.Companion.getClass();
        return (String) dataNode.get(C267710AUk.LJIIJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalExtraInfo
    public int getServerInviteType() {
        FlexDataNode dataNode = getDataNode();
        IRivalExtraInfo.Companion.getClass();
        return ((Integer) dataNode.get(C267710AUk.LJIIL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalExtraInfo
    public String getSignExtra() {
        FlexDataNode dataNode = getDataNode();
        IRivalExtraInfo.Companion.getClass();
        return (String) dataNode.get(C267710AUk.LJIIJJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalExtraInfo
    public String getText() {
        FlexDataNode dataNode = getDataNode();
        IRivalExtraInfo.Companion.getClass();
        return (String) dataNode.get(C267710AUk.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalExtraInfo
    public int getText_type() {
        FlexDataNode dataNode = getDataNode();
        IRivalExtraInfo.Companion.getClass();
        return ((Integer) dataNode.get(C267710AUk.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalExtraInfo
    public long getVideoShowScore() {
        FlexDataNode dataNode = getDataNode();
        IRivalExtraInfo.Companion.getClass();
        return ((Long) dataNode.get(C267710AUk.LJIIIIZZ, 0L)).longValue();
    }

    public IRivalExtraInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IRivalExtraInfo.class));
        IRivalExtraInfo.Companion.getClass();
        this.linkerInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C267710AUk.LJFF, null);
        this.anchorLinkmicUserSettingsDelegate = new NullableCachedModelProperty<>(getDataNode(), C267710AUk.LJI, null);
        this.anchorBattleSettingDelegate = new NullableCachedModelProperty<>(getDataNode(), C267710AUk.LJII, null);
        this.gameInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C267710AUk.LJIIIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IRivalExtraInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IRivalExtraInfo.Companion.getClass();
        this.linkerInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C267710AUk.LJFF, null);
        this.anchorLinkmicUserSettingsDelegate = new NullableCachedModelProperty<>(getDataNode(), C267710AUk.LJI, null);
        this.anchorBattleSettingDelegate = new NullableCachedModelProperty<>(getDataNode(), C267710AUk.LJII, null);
        this.gameInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C267710AUk.LJIIIZ, null);
        getDataNode().initWith(reader, C267710AUk.LJIILIIL);
    }
}
