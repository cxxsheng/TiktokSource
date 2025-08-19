package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AX8;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAnchorLinkmicUserSettingsFlexImpl extends FlexModelBase<IAnchorLinkmicUserSettings> implements IAnchorLinkmicUserSettings, C07WH {
    public final boolean acceptBigLayout;
    public final boolean acceptFriendInvite;
    public final boolean acceptHourlyRankInvite;
    public final boolean acceptMultiAnchorLink;
    public final boolean acceptNotFollowerInvite;
    public final boolean acceptPopularityRankInvite;
    public final boolean acceptRecommendSearchInvite;
    public final boolean allowGiftToOtherAnchors;
    public final boolean allowGiftToOtherAnchorsInLinkmic;
    public final boolean allowGiftToOtherAnchorsInPK;
    public final boolean isTurnOn;

    public IAnchorLinkmicUserSettingsFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAnchorLinkmicUserSettings.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicUserSettings
    public boolean getAcceptBigLayout() {
        FlexDataNode dataNode = getDataNode();
        IAnchorLinkmicUserSettings.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX8.LJIIIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicUserSettings
    public boolean getAcceptFriendInvite() {
        FlexDataNode dataNode = getDataNode();
        IAnchorLinkmicUserSettings.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX8.LJFF, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicUserSettings
    public boolean getAcceptHourlyRankInvite() {
        FlexDataNode dataNode = getDataNode();
        IAnchorLinkmicUserSettings.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX8.LJI, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicUserSettings
    public boolean getAcceptMultiAnchorLink() {
        FlexDataNode dataNode = getDataNode();
        IAnchorLinkmicUserSettings.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX8.LIZJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicUserSettings
    public boolean getAcceptNotFollowerInvite() {
        FlexDataNode dataNode = getDataNode();
        IAnchorLinkmicUserSettings.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX8.LIZLLL, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicUserSettings
    public boolean getAcceptPopularityRankInvite() {
        FlexDataNode dataNode = getDataNode();
        IAnchorLinkmicUserSettings.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX8.LJII, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicUserSettings
    public boolean getAcceptRecommendSearchInvite() {
        FlexDataNode dataNode = getDataNode();
        IAnchorLinkmicUserSettings.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX8.LJIIIIZZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicUserSettings
    public boolean getAllowGiftToOtherAnchors() {
        FlexDataNode dataNode = getDataNode();
        IAnchorLinkmicUserSettings.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX8.LJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicUserSettings
    public boolean getAllowGiftToOtherAnchorsInLinkmic() {
        FlexDataNode dataNode = getDataNode();
        IAnchorLinkmicUserSettings.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX8.LJIIJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicUserSettings
    public boolean getAllowGiftToOtherAnchorsInPK() {
        FlexDataNode dataNode = getDataNode();
        IAnchorLinkmicUserSettings.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX8.LJIIJJI, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicUserSettings
    public boolean isTurnOn() {
        FlexDataNode dataNode = getDataNode();
        IAnchorLinkmicUserSettings.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX8.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAnchorLinkmicUserSettingsFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IAnchorLinkmicUserSettings.Companion.getClass();
        dataNode.initWith(reader, C0AX8.LJIIL);
    }
}
