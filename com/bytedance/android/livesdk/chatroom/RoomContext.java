package com.bytedance.android.livesdk.chatroom;

import X.C04N0;
import X.C04YG;
import X.C06MW;
import X.C06TL;
import X.C07QV;
import X.C0BVO;
import X.C1126504Ma;
import X.C1423700n2j;
import X.C1451170nl2;
import X.C1452480nn9;
import X.C1542505u8;
import X.C1575905zW;
import X.C1592160rQR;
import X.C1606420rnR;
import X.C1606450rnU;
import X.C183Q;
import X.C18470075d;
import X.C1939507by;
import X.C275840Akl;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1456140nt3;
import X.InterfaceC1551305vY;
import X.InterfaceC1591810rPs;
import X.InterfaceC1607800rpf;
import X.InterfaceC1616790s4A;
import X.InterfaceC1646006Pv;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC1935207bH;
import X.InterfaceC1936107bQ;
import X.InterfaceC956410at2;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.core.utils.functional.Optional;
import com.bytedance.android.livesdk.chatroom.helper.DataContextExtKt;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyContext;
import com.bytedance.android.livesdk.landscape.ILandscapeSpiltManager;
import com.bytedance.android.livesdk.room.api.IRoomEngine;
import com.bytedance.android.livesdk.viewmodel.DrawCleanScreenViewModel;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.gamecp.AnchorFloatBallGamePromoteNoticeData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.WelfareProjectInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.focus.IFocusContext;
import com.bytedance.android.livesdkapi.model.ListenLiveStatus;
import com.bytedance.android.livesdkapi.model.LiveFloatWindowStatus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.live.datacontext.ConstantKt;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes34.dex */
public final class RoomContext extends MiddlewareRoomContext {
    public static final C04YG R9;
    public static final /* synthetic */ KProperty<Object>[] S9;
    public final C951570alE A9;
    public final C951570alE B9;
    public final C951570alE C9;
    public final C951570alE D9;
    public final C951570alE E8;
    public final C951570alE E9;
    public final C951570alE F8;
    public final C951570alE F9;
    public final C951570alE G8;
    public final C951570alE G9;
    public final C951570alE H8;
    public final C951570alE H9;
    public final C951570alE I8;
    public final C951570alE I9;
    public final C951570alE J8;
    public final C951570alE J9;
    public final C951570alE K8;
    public final C951570alE K9;
    public final C951570alE L8;
    public final C951570alE L9;
    public final C951570alE M8;
    public final C951570alE M9;
    public final C951570alE N8;
    public final C951570alE N9;
    public final C951570alE O8;
    public final C951570alE O9;
    public final C951570alE P8;
    public final C951570alE P9;
    public final C951570alE Q8;
    public final C951570alE Q9;
    public final C951570alE R8;
    public final C951570alE S8;
    public final C951570alE T8;
    public final C951570alE U8;
    public final C951570alE V8;
    public final C951570alE W8;
    public final C951570alE X8;
    public final C951570alE Y8;
    public final C951570alE Z8;
    public final C951570alE a9;
    public final C951570alE b9;
    public final C951570alE c9;
    public final C951570alE d9;
    public boolean e9;
    public boolean f9;
    public boolean g9;
    public final C951570alE h9;
    public final C951570alE i9;
    public final C951570alE j9;
    public final C951570alE k9;
    public final C951570alE l9;
    public final C951570alE m9;
    public final C951570alE n9;
    public final C951570alE o9;
    public boolean p9;
    public final C951570alE q9;
    public final C951570alE r9;
    public final C951570alE s9;
    public final C951570alE t9;
    public final C951570alE u9;
    public final C951570alE v9;
    public final C951570alE w9;
    public final C951570alE x9;
    public final C951570alE y9;
    public List<C1575905zW> z9;
    public final C951570alE A8 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE B8 = ConstantKt.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(146));
    public final C951570alE C8 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE D8 = ConstantKt.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(144));

    @JvmStatic
    public static final RoomContext wo1(long j, DataCenter dataCenter) {
        R9.getClass();
        return C04YG.LIZ(j, dataCenter);
    }

    @JvmStatic
    public static final RoomContext xo1(DataCenter dataCenter) {
        return R9.LIZIZ(dataCenter);
    }

    @JvmStatic
    public static final RoomContext vo1() {
        C04YG c04yg = R9;
        c04yg.getClass();
        return C04YG.LIZLLL(c04yg, null, 0L, 3);
    }

    public final InterfaceC1162204Zt<String> Ao1() {
        return (InterfaceC1162204Zt) this.m9.LIZ(this, S9[36]);
    }

    @Override // com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext
    public final InterfaceC1702406ep<InterfaceC956410at2> Bl1() {
        return (InterfaceC1702406ep) this.I8.LIZ(this, S9[8]);
    }

    public final InterfaceC1162204Zt<Integer> Bo1() {
        return (InterfaceC1162204Zt) this.N8.LIZ(this, S9[13]);
    }

    @Override // com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext
    public final InterfaceC1702406ep<IDynamicStrategyContext> Cl1() {
        return (InterfaceC1702406ep) this.H8.LIZ(this, S9[7]);
    }

    public final InterfaceC1702406ep<InterfaceC1607800rpf> Co1() {
        return (InterfaceC1702406ep) this.C9.LIZ(this, S9[50]);
    }

    public final InterfaceC1162204Zt<Boolean> Do1() {
        return (InterfaceC1162204Zt) this.L8.LIZ(this, S9[11]);
    }

    public final InterfaceC1162704Zy<WelfareProjectInfo> Eo1() {
        return (InterfaceC1162704Zy) this.W8.LIZ(this, S9[22]);
    }

    public final InterfaceC1702306eo<Boolean> Ho1() {
        return (InterfaceC1702306eo) this.X8.LIZ(this, S9[23]);
    }

    public final InterfaceC1702306eo<Boolean> Io1() {
        return (InterfaceC1702306eo) this.Y8.LIZ(this, S9[24]);
    }

    public final boolean LLJJIJIIJIL() {
        return Do1().getValue().booleanValue();
    }

    public final InterfaceC1162204Zt<Boolean> Un1() {
        return (InterfaceC1162204Zt) this.O8.LIZ(this, S9[14]);
    }

    public final InterfaceC1162704Zy<AnchorFloatBallGamePromoteNoticeData> Vn1() {
        return (InterfaceC1162704Zy) this.u9.LIZ(this, S9[43]);
    }

    public final InterfaceC1162704Zy<Sticker> Wn1() {
        return (InterfaceC1162704Zy) this.H9.LIZ(this, S9[55]);
    }

    public final InterfaceC1702406ep<InterfaceC1456140nt3> Xn1() {
        return (InterfaceC1702406ep) this.A9.LIZ(this, S9[48]);
    }

    public final InterfaceC1702406ep<InterfaceC1646006Pv> Yn1() {
        return (InterfaceC1702406ep) this.D9.LIZ(this, S9[51]);
    }

    public final InterfaceC1162704Zy<C1423700n2j> Zn1() {
        return (InterfaceC1162704Zy) this.K9.LIZ(this, S9[58]);
    }

    public final InterfaceC1162204Zt<InterfaceC1551305vY> ao1() {
        return (InterfaceC1162204Zt) this.h9.LIZ(this, S9[31]);
    }

    public final InterfaceC1162204Zt<C1542505u8> bo1() {
        return (InterfaceC1162204Zt) this.M8.LIZ(this, S9[12]);
    }

    public final InterfaceC1162704Zy<String> co1() {
        return (InterfaceC1162704Zy) this.I9.LIZ(this, S9[56]);
    }

    public final InterfaceC1162704Zy<DrawCleanScreenViewModel> do1() {
        return (InterfaceC1162704Zy) this.V8.LIZ(this, S9[21]);
    }

    public final InterfaceC1702406ep<C06MW> eo1() {
        return (InterfaceC1702406ep) this.J8.LIZ(this, S9[9]);
    }

    public final InterfaceC1162204Zt<LiveFloatWindowStatus> fo1() {
        return (InterfaceC1162204Zt) this.N9.LIZ(this, S9[61]);
    }

    public final InterfaceC1702406ep<IFocusContext> go1() {
        return (InterfaceC1702406ep) this.G8.LIZ(this, S9[6]);
    }

    public final InterfaceC1702406ep<C04N0> ho1() {
        return (InterfaceC1702406ep) this.b9.LIZ(this, S9[27]);
    }

    public final InterfaceC1616790s4A<C1575905zW> io1() {
        return (InterfaceC1616790s4A) this.y9.LIZ(this, S9[47]);
    }

    public final InterfaceC1702406ep<C1592160rQR> jo1() {
        return (InterfaceC1702406ep) this.E8.LIZ(this, S9[4]);
    }

    public final InterfaceC1162704Zy<C1126504Ma> ko1() {
        return (InterfaceC1162704Zy) this.S8.LIZ(this, S9[18]);
    }

    public final InterfaceC1162704Zy<ILandscapeSpiltManager> lo1() {
        return (InterfaceC1162704Zy) this.B9.LIZ(this, S9[49]);
    }

    public final InterfaceC1702406ep<InterfaceC1935207bH> mo1() {
        return (InterfaceC1702406ep) this.B8.LIZ(this, S9[1]);
    }

    public final InterfaceC1162704Zy<C275840Akl> no1() {
        return (InterfaceC1162704Zy) this.U8.LIZ(this, S9[20]);
    }

    public final InterfaceC1162204Zt<Boolean> oo1() {
        return (InterfaceC1162204Zt) this.t9.LIZ(this, S9[42]);
    }

    public final InterfaceC1162704Zy<C0BVO> po1() {
        return (InterfaceC1162704Zy) this.P9.LIZ(this, S9[63]);
    }

    public final InterfaceC1162204Zt<String> qo1() {
        return (InterfaceC1162204Zt) this.k9.LIZ(this, S9[34]);
    }

    public final InterfaceC1702406ep<PreviewSourceParam> ro1() {
        return (InterfaceC1702406ep) this.c9.LIZ(this, S9[28]);
    }

    public final InterfaceC1162204Zt<C1451170nl2> so1() {
        return (InterfaceC1162204Zt) this.G9.LIZ(this, S9[54]);
    }

    public final InterfaceC1702406ep<InterfaceC1936107bQ> to1() {
        return (InterfaceC1702406ep) this.C8.LIZ(this, S9[2]);
    }

    public final InterfaceC1162704Zy<IRoomEngine> uo1() {
        return (InterfaceC1162704Zy) this.F9.LIZ(this, S9[53]);
    }

    public final InterfaceC1162704Zy<String> yo1() {
        return (InterfaceC1162704Zy) this.r9.LIZ(this, S9[40]);
    }

    public final InterfaceC1162704Zy<String> zo1() {
        return (InterfaceC1162704Zy) this.s9.LIZ(this, S9[41]);
    }

    public final boolean Fo1() {
        if (isMediaRoom() && isAnchor().getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    public final boolean Go1() {
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo = getRoom().getValue().sceneTypeInfo;
        if (roomSpecificSceneTypeInfo == null || !roomSpecificSceneTypeInfo.isCommentaryRoom()) {
            return false;
        }
        return true;
    }

    public final boolean x2() {
        EpisodeMod episodeMod;
        EpisodeExtraInfo episodeExtraInfo = pn1().episodeExtra;
        if (episodeExtraInfo == null || (episodeMod = episodeExtraInfo.mod) == null || episodeMod.episodeStage != 1) {
            return false;
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RoomContext.class, "guestLiveCore", "getGuestLiveCore()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RoomContext.class, "liveRoomInstance", "getLiveRoomInstance()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RoomContext.class, "revenueInstance", "getRevenueInstance()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RoomContext.class, "giftTrayPosTransformer", "getGiftTrayPosTransformer()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(RoomContext.class, "highlightSyncModel", "getHighlightSyncModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(RoomContext.class, "anchorEffectStatusSyncModel", "getAnchorEffectStatusSyncModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(RoomContext.class, "focusContext", "getFocusContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(RoomContext.class, "dynamicStrategy", "getDynamicStrategy()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(RoomContext.class, "dslManager", "getDslManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(RoomContext.class, "dslTemplateCenter", "getDslTemplateCenter()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(RoomContext.class, "wgameXInviteManager", "getWgameXInviteManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(RoomContext.class, "vsVerticalStream", "getVsVerticalStream()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(RoomContext.class, "commonPopupModel", "getCommonPopupModel()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(RoomContext.class, "visibleRange", "getVisibleRange()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(RoomContext.class, "anchorAnnounceStickerShow", "getAnchorAnnounceStickerShow()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(RoomContext.class, "businessConfigureData", "getBusinessConfigureData()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(RoomContext.class, "videoListener", "getVideoListener()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(RoomContext.class, "captureBitmapListener", "getCaptureBitmapListener()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(RoomContext.class, "imChannelInviteId", "getImChannelInviteId()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl19);
        PropertyReference1Impl propertyReference1Impl20 = new PropertyReference1Impl(RoomContext.class, "pixCurrentEffect", "getPixCurrentEffect()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl20);
        PropertyReference1Impl propertyReference1Impl21 = new PropertyReference1Impl(RoomContext.class, "mergeDrawViewModel", "getMergeDrawViewModel()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl21);
        PropertyReference1Impl propertyReference1Impl22 = new PropertyReference1Impl(RoomContext.class, "drawCleanScreenViewModel", "getDrawCleanScreenViewModel()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl22);
        PropertyReference1Impl propertyReference1Impl23 = new PropertyReference1Impl(RoomContext.class, "welfareProjectInfo", "getWelfareProjectInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl23);
        PropertyReference1Impl propertyReference1Impl24 = new PropertyReference1Impl(RoomContext.class, "isEnterFromPreviewLiveMix", "isEnterFromPreviewLiveMix()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl24);
        PropertyReference1Impl propertyReference1Impl25 = new PropertyReference1Impl(RoomContext.class, "isFromLiveTab", "isFromLiveTab()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl25);
        PropertyReference1Impl propertyReference1Impl26 = new PropertyReference1Impl(RoomContext.class, "isFirstEnterRoom", "isFirstEnterRoom()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl26);
        PropertyReference1Impl propertyReference1Impl27 = new PropertyReference1Impl(RoomContext.class, "anchorLinkMicFinishEvent", "getAnchorLinkMicFinishEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl27);
        PropertyReference1Impl propertyReference1Impl28 = new PropertyReference1Impl(RoomContext.class, "gameCpInstance", "getGameCpInstance()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl28);
        PropertyReference1Impl propertyReference1Impl29 = new PropertyReference1Impl(RoomContext.class, "previewSourceParam", "getPreviewSourceParam()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl29);
        PropertyReference1Impl propertyReference1Impl30 = new PropertyReference1Impl(RoomContext.class, "mediaReviewRemindMessage", "getMediaReviewRemindMessage()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl30);
        PropertyReference1Impl propertyReference1Impl31 = new PropertyReference1Impl(RoomContext.class, "enterRoomStartTime", "getEnterRoomStartTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl31);
        PropertyReference1Impl propertyReference1Impl32 = new PropertyReference1Impl(RoomContext.class, "castScreenEntryDismissTimer", "getCastScreenEntryDismissTimer()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl32);
        PropertyReference1Impl propertyReference1Impl33 = new PropertyReference1Impl(RoomContext.class, "csGuideTimer", "getCsGuideTimer()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl33);
        PropertyReference1Impl propertyReference1Impl34 = new PropertyReference1Impl(RoomContext.class, "anchorFloatBallDownloadData", "getAnchorFloatBallDownloadData()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl34);
        PropertyReference1Impl propertyReference1Impl35 = new PropertyReference1Impl(RoomContext.class, "playId", "getPlayId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl35);
        PropertyReference1Impl propertyReference1Impl36 = new PropertyReference1Impl(RoomContext.class, "needQueryHistoryMentionChat", "getNeedQueryHistoryMentionChat()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl36);
        PropertyReference1Impl propertyReference1Impl37 = new PropertyReference1Impl(RoomContext.class, "teamStatus", "getTeamStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl37);
        PropertyReference1Impl propertyReference1Impl38 = new PropertyReference1Impl(RoomContext.class, "liveStreamGame", "getLiveStreamGame()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl38);
        PropertyReference1Impl propertyReference1Impl39 = new PropertyReference1Impl(RoomContext.class, "teamApplyNickName", "getTeamApplyNickName()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl39);
        PropertyReference1Impl propertyReference1Impl40 = new PropertyReference1Impl(RoomContext.class, "teamApplyUserId", "getTeamApplyUserId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl40);
        PropertyReference1Impl propertyReference1Impl41 = new PropertyReference1Impl(RoomContext.class, "sourceEnterFromMerge", "getSourceEnterFromMerge()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl41);
        PropertyReference1Impl propertyReference1Impl42 = new PropertyReference1Impl(RoomContext.class, "sourceEnterMethod", "getSourceEnterMethod()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl42);
        PropertyReference1Impl propertyReference1Impl43 = new PropertyReference1Impl(RoomContext.class, "moreLiveShowMarqueeShown", "getMoreLiveShowMarqueeShown()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl43);
        PropertyReference1Impl propertyReference1Impl44 = new PropertyReference1Impl(RoomContext.class, "anchorFloatBallGamePromoteNoticeData", "getAnchorFloatBallGamePromoteNoticeData()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl44);
        PropertyReference1Impl propertyReference1Impl45 = new PropertyReference1Impl(RoomContext.class, "inFold", "getInFold()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl45);
        PropertyReference1Impl propertyReference1Impl46 = new PropertyReference1Impl(RoomContext.class, "perfData", "getPerfData()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl46);
        PropertyReference1Impl propertyReference1Impl47 = new PropertyReference1Impl(RoomContext.class, "feedbackInterceptClose", "getFeedbackInterceptClose()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl47);
        PropertyReference1Impl propertyReference1Impl48 = new PropertyReference1Impl(RoomContext.class, "gestureLayoutBehaviorEvent", "getGestureLayoutBehaviorEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl48);
        PropertyReference1Impl propertyReference1Impl49 = new PropertyReference1Impl(RoomContext.class, "anchorStatusPanelViewModel", "getAnchorStatusPanelViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl49);
        PropertyReference1Impl propertyReference1Impl50 = new PropertyReference1Impl(RoomContext.class, "landscapeSpiltManager", "getLandscapeSpiltManager()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl50);
        PropertyReference1Impl propertyReference1Impl51 = new PropertyReference1Impl(RoomContext.class, "vsMsgBoardDataContext", "getVsMsgBoardDataContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl51);
        PropertyReference1Impl propertyReference1Impl52 = new PropertyReference1Impl(RoomContext.class, "anchorUnionLiveDataContext", "getAnchorUnionLiveDataContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl52);
        PropertyReference1Impl propertyReference1Impl53 = new PropertyReference1Impl(RoomContext.class, "anchorRecordEnableTempState", "getAnchorRecordEnableTempState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl53);
        PropertyReference1Impl propertyReference1Impl54 = new PropertyReference1Impl(RoomContext.class, "roomEngine", "getRoomEngine()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl54);
        PropertyReference1Impl propertyReference1Impl55 = new PropertyReference1Impl(RoomContext.class, "reconnectMonitorMessage", "getReconnectMonitorMessage()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl55);
        PropertyReference1Impl propertyReference1Impl56 = new PropertyReference1Impl(RoomContext.class, "anchorPermeateSticker", "getAnchorPermeateSticker()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl56);
        PropertyReference1Impl propertyReference1Impl57 = new PropertyReference1Impl(RoomContext.class, "downLoadingInteractEffectId", "getDownLoadingInteractEffectId()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl57);
        PropertyReference1Impl propertyReference1Impl58 = new PropertyReference1Impl(RoomContext.class, "giftMessageChannelStatus", "getGiftMessageChannelStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl58);
        PropertyReference1Impl propertyReference1Impl59 = new PropertyReference1Impl(RoomContext.class, "broadcastMusicEffectInfo", "getBroadcastMusicEffectInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl59);
        PropertyReference1Impl propertyReference1Impl60 = new PropertyReference1Impl(RoomContext.class, "openPlatformMicroAppSyncModel", "getOpenPlatformMicroAppSyncModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl60);
        PropertyReference1Impl propertyReference1Impl61 = new PropertyReference1Impl(RoomContext.class, "listenLiveStatus", "getListenLiveStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl61);
        PropertyReference1Impl propertyReference1Impl62 = new PropertyReference1Impl(RoomContext.class, "floatWindowStatus", "getFloatWindowStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl62);
        PropertyReference1Impl propertyReference1Impl63 = new PropertyReference1Impl(RoomContext.class, "playerTips", "getPlayerTips()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl63);
        PropertyReference1Impl propertyReference1Impl64 = new PropertyReference1Impl(RoomContext.class, "multiCameraRtcManager", "getMultiCameraRtcManager()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl64);
        PropertyReference1Impl propertyReference1Impl65 = new PropertyReference1Impl(RoomContext.class, "paymentPanelShowing", "getPaymentPanelShowing()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl65);
        S9 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19, propertyReference1Impl20, propertyReference1Impl21, propertyReference1Impl22, propertyReference1Impl23, propertyReference1Impl24, propertyReference1Impl25, propertyReference1Impl26, propertyReference1Impl27, propertyReference1Impl28, propertyReference1Impl29, propertyReference1Impl30, propertyReference1Impl31, propertyReference1Impl32, propertyReference1Impl33, propertyReference1Impl34, propertyReference1Impl35, propertyReference1Impl36, propertyReference1Impl37, propertyReference1Impl38, propertyReference1Impl39, propertyReference1Impl40, propertyReference1Impl41, propertyReference1Impl42, propertyReference1Impl43, propertyReference1Impl44, propertyReference1Impl45, propertyReference1Impl46, propertyReference1Impl47, propertyReference1Impl48, propertyReference1Impl49, propertyReference1Impl50, propertyReference1Impl51, propertyReference1Impl52, propertyReference1Impl53, propertyReference1Impl54, propertyReference1Impl55, propertyReference1Impl56, propertyReference1Impl57, propertyReference1Impl58, propertyReference1Impl59, propertyReference1Impl60, propertyReference1Impl61, propertyReference1Impl62, propertyReference1Impl63, propertyReference1Impl64, propertyReference1Impl65};
        R9 = new C04YG();
    }

    public RoomContext() {
        C951570alE c951570alELIZIZ;
        boolean z;
        if (C07QV.LIZ()) {
            c951570alELIZIZ = DataContextExtKt.LIZ(this, "highlightSyncModel", AFLambdaS355S0000000_3.get$arr$(158));
        } else {
            c951570alELIZIZ = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        }
        this.E8 = c951570alELIZIZ;
        this.F8 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.G8 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.H8 = ConstantKt.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(141));
        this.I8 = ConstantKt.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(138));
        this.J8 = ConstantKt.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(140));
        this.K8 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        int i = 0;
        if (C18470075d.LIZIZ(pn1()) == 2) {
            z = true;
        } else {
            z = false;
        }
        this.L8 = C1606420rnR.LIZ(this, Boolean.valueOf(z), AFLambdaS390S0000000_32.get$arr$(332));
        this.M8 = C1606420rnR.LIZ(this, new C1542505u8(), AFLambdaS390S0000000_32.get$arr$(332));
        this.N8 = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        Boolean bool = Boolean.FALSE;
        this.O8 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.P8 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.Q8 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.R8 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.S8 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.T8 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.U8 = C1606420rnR.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        this.V8 = C1606420rnR.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(136));
        this.W8 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.X8 = ConstantKt.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(328));
        this.Y8 = ConstantKt.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(328));
        this.Z8 = ConstantKt.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(328));
        this.a9 = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.b9 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.c9 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.d9 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        C1606420rnR.LIZ(this, -1L, AFLambdaS390S0000000_32.get$arr$(332));
        this.h9 = C1606420rnR.LIZ(this, new C06TL() { // from class: X.06TH
            @Override // X.InterfaceC1551305vY
            public final PublishSubject LIZ() {
                return LIZLLL(C04OS.LIZ.getValue().LIZ(), TimeUnit.SECONDS);
            }
        }, AFLambdaS390S0000000_32.get$arr$(332));
        this.i9 = C1606420rnR.LIZ(this, new C06TL() { // from class: X.06TG
            @Override // X.InterfaceC1551305vY
            public final PublishSubject LIZ() {
                return LIZLLL(C06T6.LIZ.getValue().LJIIJ(), TimeUnit.SECONDS);
            }
        }, AFLambdaS355S0000000_3.get$arr$(135));
        new ViewModel() { // from class: X.07Qc
        };
        this.j9 = C1606420rnR.LIZ(this, new C1452480nn9(0), AFLambdaS390S0000000_32.get$arr$(332));
        this.k9 = C1606420rnR.LIZ(this, new String(), AFLambdaS390S0000000_32.get$arr$(332));
        this.l9 = ConstantKt.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(328));
        this.m9 = C1606420rnR.LIZ(this, new String(), AFLambdaS390S0000000_32.get$arr$(332));
        this.n9 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.o9 = C1606420rnR.LIZ(this, new String(), AFLambdaS390S0000000_32.get$arr$(332));
        this.q9 = C1606420rnR.LIZ(this, new String(), AFLambdaS390S0000000_32.get$arr$(332));
        this.r9 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.s9 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.t9 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.u9 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.v9 = C1606420rnR.LIZ(this, new C1939507by(), AFLambdaS390S0000000_32.get$arr$(332));
        this.w9 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.x9 = C1606420rnR.LIZ(this, new ArrayList(), AFLambdaS390S0000000_32.get$arr$(332));
        this.y9 = C1606450rnU.LIZ(this, AFLambdaS355S0000000_3.get$arr$(142));
        this.z9 = new ArrayList();
        this.A9 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.B9 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.C9 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.D9 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        Optional<?> optional = Optional.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(optional, "empty(...)");
        this.E9 = C1606420rnR.LIZ(this, optional, AFLambdaS390S0000000_32.get$arr$(332));
        this.F9 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.G9 = C1606420rnR.LIZ(this, new C1451170nl2(i), AFLambdaS390S0000000_32.get$arr$(332));
        this.H9 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.I9 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.J9 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.K9 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.L9 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.M9 = C1606420rnR.LIZ(this, new ListenLiveStatus(), AFLambdaS390S0000000_32.get$arr$(332));
        this.N9 = C1606420rnR.LIZ(this, new LiveFloatWindowStatus(), AFLambdaS390S0000000_32.get$arr$(332));
        this.O9 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.P9 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.Q9 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
    }

    public final void Ko1(Room room, DataCenter dataCenter) {
        long id;
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        Jo1(id, dataCenter);
    }

    public final void Jo1(long j, DataCenter dataCenter) {
        C183Q.LIZ(MiddlewareRoomContext.class, this);
        C183Q.LIZ(InterfaceC1591810rPs.class, this);
        if (j != 0) {
            C183Q.LIZ(Long.valueOf(j), this);
        }
        if (dataCenter != null) {
            C183Q.LIZ(Integer.valueOf(dataCenter.hashCode()), this);
        }
        C183Q.LIZ(RoomContext.class, this);
    }
}
