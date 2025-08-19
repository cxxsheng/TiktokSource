package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AX9;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAnchorBattleUserSettingsFlexImpl extends FlexModelBase<IAnchorBattleUserSettings> implements IAnchorBattleUserSettings, C07WH {
    public final boolean acceptFollowedInvite;
    public final boolean acceptHourlyRankInvite;
    public final boolean acceptNotFollowerInvite;
    public final boolean acceptPopularityRankInvite;
    public final boolean acceptUnionRecommendInvite;
    public final boolean allowGiftToOtherAnchors;
    public final boolean allowGiftToOtherAnchorsInLinkmic;
    public final boolean allowGiftToOtherAnchorsInPK;
    public boolean autoStartPropCard;
    public final long inviteRejectPermanent;
    public final long inviteRejectTemporary;
    public final String inviteRejectTemporaryText;
    public final boolean isTurnOn;
    public final boolean pkAcceptVolumeUp;
    public final boolean pkAutoConfirm;

    public IAnchorBattleUserSettingsFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAnchorBattleUserSettings.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorBattleUserSettings
    public boolean getAcceptFollowedInvite() {
        FlexDataNode dataNode = getDataNode();
        IAnchorBattleUserSettings.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX9.LJFF, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorBattleUserSettings
    public boolean getAcceptHourlyRankInvite() {
        FlexDataNode dataNode = getDataNode();
        IAnchorBattleUserSettings.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX9.LJI, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorBattleUserSettings
    public boolean getAcceptNotFollowerInvite() {
        FlexDataNode dataNode = getDataNode();
        IAnchorBattleUserSettings.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX9.LIZJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorBattleUserSettings
    public boolean getAcceptPopularityRankInvite() {
        FlexDataNode dataNode = getDataNode();
        IAnchorBattleUserSettings.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX9.LJIIIIZZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorBattleUserSettings
    public boolean getAcceptUnionRecommendInvite() {
        FlexDataNode dataNode = getDataNode();
        IAnchorBattleUserSettings.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX9.LJIILJJIL, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorBattleUserSettings
    public boolean getAllowGiftToOtherAnchors() {
        FlexDataNode dataNode = getDataNode();
        IAnchorBattleUserSettings.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX9.LJII, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorBattleUserSettings
    public boolean getAllowGiftToOtherAnchorsInLinkmic() {
        FlexDataNode dataNode = getDataNode();
        IAnchorBattleUserSettings.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX9.LIZLLL, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorBattleUserSettings
    public boolean getAllowGiftToOtherAnchorsInPK() {
        FlexDataNode dataNode = getDataNode();
        IAnchorBattleUserSettings.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX9.LJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorBattleUserSettings
    public boolean getAutoStartPropCard() {
        FlexDataNode dataNode = getDataNode();
        IAnchorBattleUserSettings.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX9.LJIILL, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorBattleUserSettings
    public long getInviteRejectPermanent() {
        FlexDataNode dataNode = getDataNode();
        IAnchorBattleUserSettings.Companion.getClass();
        return ((Long) dataNode.get(C0AX9.LJIIJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorBattleUserSettings
    public long getInviteRejectTemporary() {
        FlexDataNode dataNode = getDataNode();
        IAnchorBattleUserSettings.Companion.getClass();
        return ((Long) dataNode.get(C0AX9.LJIIIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorBattleUserSettings
    public String getInviteRejectTemporaryText() {
        FlexDataNode dataNode = getDataNode();
        IAnchorBattleUserSettings.Companion.getClass();
        return (String) dataNode.get(C0AX9.LJIIJJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorBattleUserSettings
    public boolean getPkAcceptVolumeUp() {
        FlexDataNode dataNode = getDataNode();
        IAnchorBattleUserSettings.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX9.LJIILIIL, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorBattleUserSettings
    public boolean getPkAutoConfirm() {
        FlexDataNode dataNode = getDataNode();
        IAnchorBattleUserSettings.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX9.LJIIL, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorBattleUserSettings
    public boolean isTurnOn() {
        FlexDataNode dataNode = getDataNode();
        IAnchorBattleUserSettings.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX9.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAnchorBattleUserSettingsFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IAnchorBattleUserSettings.Companion.getClass();
        dataNode.initWith(reader, C0AX9.LJIILLIIL);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorBattleUserSettings
    public void setAutoStartPropCard(boolean z) {
        FlexDataNode dataNode = getDataNode();
        IAnchorBattleUserSettings.Companion.getClass();
        dataNode.set(C0AX9.LJIILL, Boolean.valueOf(z));
    }
}
