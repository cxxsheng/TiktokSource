package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C2592609z7;
import com.bytedance.android.live.liveinteract.model.IChorusInfo;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.android.livesdkapi.depend.message.IOrderSingInfoV2;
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
public class LinkmicPlayModeInfoFlexImpl extends FlexModelBase<LinkmicPlayModeInfo> implements LinkmicPlayModeInfo, C07WH {
    public IGuestBattleInfo battleInfo;
    public NullableCachedModelProperty<IGuestBattleInfo> battleInfoDelegate;
    public final IChorusInfo chorusInfo;
    public NullableCachedModelProperty<IChorusInfo> chorusInfoDelegate;
    public EnlargeGuestInfo enlargeGuestInfo;
    public NullableCachedModelProperty<EnlargeGuestInfo> enlargeGuestInfoDelegate;
    public ILinkMicGameInfo linkMicGameInfo;
    public NullableCachedModelProperty<ILinkMicGameInfo> linkMicGameInfoDelegate;
    public final INormalPaidLinkmicInfo normalPaidLinkmicInfo;
    public NullableCachedModelProperty<INormalPaidLinkmicInfo> normalPaidLinkmicInfoDelegate;
    public final IOrderSingInfoV2 orderSingInfo;
    public NullableCachedModelProperty<IOrderSingInfoV2> orderSingInfoDelegate;
    public final ILinkScreenCastInfo screenCastInfo;
    public NullableCachedModelProperty<ILinkScreenCastInfo> screenCastInfoDelegate;
    public final ISelfDisciplineInfo selfDisciplineInfo;
    public NullableCachedModelProperty<ISelfDisciplineInfo> selfDisciplineInfoDelegate;
    public ILinkMicStarWishInfo startWishInfo;
    public NullableCachedModelProperty<ILinkMicStarWishInfo> startWishInfoDelegate;
    public ILinkMicTeamFightInfo teamFightInfo;
    public NullableCachedModelProperty<ILinkMicTeamFightInfo> teamFightInfoDelegate;
    public final IThemedCompetitionInfo themedCompetitionInfo;
    public NullableCachedModelProperty<IThemedCompetitionInfo> themedCompetitionInfoDelegate;
    public final String toast;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfo
    public IGuestBattleInfo getBattleInfo() {
        return this.battleInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfo
    public IChorusInfo getChorusInfo() {
        return this.chorusInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfo
    public EnlargeGuestInfo getEnlargeGuestInfo() {
        return this.enlargeGuestInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfo
    public ILinkMicGameInfo getLinkMicGameInfo() {
        return this.linkMicGameInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfo
    public INormalPaidLinkmicInfo getNormalPaidLinkmicInfo() {
        return this.normalPaidLinkmicInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfo
    public IOrderSingInfoV2 getOrderSingInfo() {
        return this.orderSingInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfo
    public ILinkScreenCastInfo getScreenCastInfo() {
        return this.screenCastInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfo
    public ISelfDisciplineInfo getSelfDisciplineInfo() {
        return this.selfDisciplineInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfo
    public ILinkMicStarWishInfo getStartWishInfo() {
        return this.startWishInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfo
    public ILinkMicTeamFightInfo getTeamFightInfo() {
        return this.teamFightInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfo
    public IThemedCompetitionInfo getThemedCompetitionInfo() {
        return this.themedCompetitionInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfo
    public void setBattleInfo(IGuestBattleInfo iGuestBattleInfo) {
        this.battleInfoDelegate.setValue(iGuestBattleInfo);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfo
    public void setEnlargeGuestInfo(EnlargeGuestInfo enlargeGuestInfo) {
        this.enlargeGuestInfoDelegate.setValue(enlargeGuestInfo);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfo
    public void setLinkMicGameInfo(ILinkMicGameInfo iLinkMicGameInfo) {
        this.linkMicGameInfoDelegate.setValue(iLinkMicGameInfo);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfo
    public void setStartWishInfo(ILinkMicStarWishInfo iLinkMicStarWishInfo) {
        this.startWishInfoDelegate.setValue(iLinkMicStarWishInfo);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfo
    public void setTeamFightInfo(ILinkMicTeamFightInfo iLinkMicTeamFightInfo) {
        this.teamFightInfoDelegate.setValue(iLinkMicTeamFightInfo);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfo
    public String getToast() {
        FlexDataNode dataNode = getDataNode();
        LinkmicPlayModeInfo.Companion.getClass();
        return (String) dataNode.get(C2592609z7.LJIIIIZZ, null);
    }

    public LinkmicPlayModeInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(LinkmicPlayModeInfo.class));
        LinkmicPlayModeInfo.Companion.getClass();
        this.battleInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C2592609z7.LIZIZ, null);
        this.teamFightInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C2592609z7.LIZJ, null);
        this.normalPaidLinkmicInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C2592609z7.LIZLLL, null);
        this.selfDisciplineInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C2592609z7.LJ, null);
        this.screenCastInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C2592609z7.LJFF, null);
        this.themedCompetitionInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C2592609z7.LJI, null);
        this.chorusInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C2592609z7.LJII, null);
        this.orderSingInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C2592609z7.LJIIIZ, null);
        this.linkMicGameInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C2592609z7.LJIIJ, null);
        this.startWishInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C2592609z7.LJIIJJI, null);
        this.enlargeGuestInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C2592609z7.LJIIL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicPlayModeInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        LinkmicPlayModeInfo.Companion.getClass();
        this.battleInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C2592609z7.LIZIZ, null);
        this.teamFightInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C2592609z7.LIZJ, null);
        this.normalPaidLinkmicInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C2592609z7.LIZLLL, null);
        this.selfDisciplineInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C2592609z7.LJ, null);
        this.screenCastInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C2592609z7.LJFF, null);
        this.themedCompetitionInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C2592609z7.LJI, null);
        this.chorusInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C2592609z7.LJII, null);
        this.orderSingInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C2592609z7.LJIIIZ, null);
        this.linkMicGameInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C2592609z7.LJIIJ, null);
        this.startWishInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C2592609z7.LJIIJJI, null);
        this.enlargeGuestInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C2592609z7.LJIIL, null);
        getDataNode().initWith(reader, C2592609z7.LJIILIIL);
    }
}
