package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AWL;
import X.C21248617yr;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkMicBattleSettingExtensionImpl extends ModelExtensionBase<com.bytedance.android.livesdkapi.depend.model.live.ILinkMicBattleSetting, ILinkMicBattleSetting> implements ILinkMicBattleSetting, C07WH {
    public long activityMode;
    public final long battleId;
    public final long channelId;
    public final long duration;
    public final long finished;
    public final long matchType;
    public long playMode;
    public final long startTimeMs;
    public long teamMode;
    public final String theme;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkMicBattleSettingExtensionImpl(com.bytedance.android.livesdkapi.depend.model.live.ILinkMicBattleSetting flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    public ILinkMicBattleSettingExtensionImpl() {
        this((com.bytedance.android.livesdkapi.depend.model.live.ILinkMicBattleSetting) ((FlexModel) C21248617yr.LIZLLL(com.bytedance.android.livesdkapi.depend.model.live.ILinkMicBattleSetting.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleSetting
    public long getActivityMode() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AWL.LJIIJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleSetting
    public long getBattleId() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AWL.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleSetting
    public long getChannelId() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AWL.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleSetting
    public long getDuration() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AWL.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleSetting
    public long getFinished() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AWL.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleSetting
    public long getMatchType() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AWL.LJII, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleSetting
    public long getPlayMode() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AWL.LJIIIIZZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleSetting
    public long getStartTimeMs() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AWL.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleSetting
    public long getTeamMode() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AWL.LJIIIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleSetting
    public String getTheme() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleSetting.Companion.getClass();
        return (String) dataNode.get(C0AWL.LJFF, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleSetting
    public void setActivityMode(long j) {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleSetting.Companion.getClass();
        dataNode.set(C0AWL.LJIIJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleSetting
    public void setPlayMode(long j) {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleSetting.Companion.getClass();
        dataNode.set(C0AWL.LJIIIIZZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleSetting
    public void setTeamMode(long j) {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleSetting.Companion.getClass();
        dataNode.set(C0AWL.LJIIIZ, Long.valueOf(j));
    }
}
