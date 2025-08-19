package com.bytedance.android.livesdk.chatroom.vs_base.base;

import X.C06HL;
import X.C1606420rnR;
import X.C1606450rnU;
import X.C1627510sLS;
import X.C1640906Nw;
import X.C1678306aw;
import X.C1704406f9;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702406ep;
import X.InterfaceC1705406fJ;
import X.InterfaceC1725406iX;
import X.InterfaceC1732506jg;
import X.InterfaceC1739106kk;
import android.view.ViewGroup;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.live.datacontext.ConstantKt;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes34.dex */
public final class ReplayDataContext extends C1627510sLS implements InterfaceC1725406iX {
    public static final C1704406f9 Q;
    public static final /* synthetic */ KProperty<Object>[] R;
    public final C951570alE A;
    public final C951570alE B;
    public final C951570alE C;
    public final C951570alE D;
    public final C951570alE E;
    public final C951570alE F;
    public final C951570alE G;
    public final C951570alE H;
    public final C951570alE I;

    /* renamed from: J, reason: collision with root package name */
    public final C951570alE f6397J;
    public final C951570alE K;
    public final C951570alE L;
    public final C951570alE M;
    public final C951570alE N;

    /* renamed from: O, reason: collision with root package name */
    public final C951570alE f6398O;
    public final C951570alE P;
    public final C951570alE b = C1606420rnR.LIZ(this, Boolean.TRUE, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE c;
    public final C951570alE d;
    public final C951570alE e;
    public final C951570alE f;
    public final C951570alE g;
    public final C951570alE h;
    public final C951570alE i;
    public final C951570alE j;
    public final C951570alE k;
    public final C951570alE l;

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f6399m;
    public final C951570alE n;
    public final C951570alE o;
    public final C951570alE p;
    public final C951570alE q;
    public final C951570alE r;
    public final C951570alE s;

    /* renamed from: t, reason: collision with root package name */
    public final C951570alE f6400t;
    public final C951570alE u;
    public final C951570alE v;
    public final C951570alE w;
    public final C951570alE x;
    public final C951570alE y;
    public final C951570alE z;

    @Override // X.InterfaceC1725406iX
    public final InterfaceC1702406ep<C06HL> YQ() {
        return (InterfaceC1702406ep) this.o.LIZ(this, R[13]);
    }

    public final InterfaceC1162204Zt<Integer> Zk1() {
        return (InterfaceC1162204Zt) this.F.LIZ(this, R[33]);
    }

    public final InterfaceC1162204Zt<Boolean> al1() {
        return (InterfaceC1162204Zt) this.D.LIZ(this, R[31]);
    }

    public final InterfaceC1702406ep<C1678306aw> bl1() {
        return (InterfaceC1702406ep) this.v.LIZ(this, R[20]);
    }

    public final InterfaceC1162204Zt<Integer> cl1() {
        return (InterfaceC1162204Zt) this.l.LIZ(this, R[10]);
    }

    public final InterfaceC1162204Zt<Integer> dl1() {
        return (InterfaceC1162204Zt) this.y.LIZ(this, R[23]);
    }

    public final InterfaceC1702406ep<InterfaceC1732506jg> el1() {
        return (InterfaceC1702406ep) this.I.LIZ(this, R[37]);
    }

    public final InterfaceC1702406ep<Float> fl1() {
        return (InterfaceC1702406ep) this.e.LIZ(this, R[3]);
    }

    @Override // X.InterfaceC1725406iX
    public final InterfaceC1162704Zy<Episode> getEpisode() {
        return (InterfaceC1162704Zy) this.g.LIZ(this, R[5]);
    }

    public final InterfaceC1702406ep<InterfaceC1739106kk> gl1() {
        return (InterfaceC1702406ep) this.f6397J.LIZ(this, R[38]);
    }

    public final InterfaceC1162704Zy<InterfaceC1705406fJ> hl1() {
        return (InterfaceC1162704Zy) this.H.LIZ(this, R[35]);
    }

    public final InterfaceC1162204Zt<Boolean> il1() {
        return (InterfaceC1162204Zt) this.C.LIZ(this, R[30]);
    }

    public final InterfaceC1162704Zy<IMessageManager> jl1() {
        return (InterfaceC1162704Zy) this.j.LIZ(this, R[8]);
    }

    public final InterfaceC1162204Zt<Integer> kl1() {
        return (InterfaceC1162204Zt) this.i.LIZ(this, R[7]);
    }

    public final InterfaceC1162204Zt<Boolean> ll1() {
        return (InterfaceC1162204Zt) this.z.LIZ(this, R[24]);
    }

    public final InterfaceC1162204Zt<Long> ml1() {
        return (InterfaceC1162204Zt) this.f.LIZ(this, R[4]);
    }

    public final InterfaceC1162204Zt<Boolean> nl1() {
        return (InterfaceC1162204Zt) this.f6400t.LIZ(this, R[18]);
    }

    public final InterfaceC1162704Zy<ViewGroup.LayoutParams> ol1() {
        return (InterfaceC1162704Zy) this.u.LIZ(this, R[19]);
    }

    public final InterfaceC1162704Zy<VideoResolutionItem> pl1() {
        return (InterfaceC1162704Zy) this.p.LIZ(this, R[14]);
    }

    public final InterfaceC1162204Zt<Float> ql1() {
        return (InterfaceC1162204Zt) this.r.LIZ(this, R[16]);
    }

    public final InterfaceC1702406ep<C1640906Nw> rl1() {
        return (InterfaceC1702406ep) this.w.LIZ(this, R[21]);
    }

    public final InterfaceC1702406ep<Object> sl1() {
        return (InterfaceC1702406ep) this.n.LIZ(this, R[12]);
    }

    public final InterfaceC1162204Zt<Boolean> tl1() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, R[1]);
    }

    public final InterfaceC1162204Zt<Integer> ul1() {
        return (InterfaceC1162204Zt) this.h.LIZ(this, R[6]);
    }

    public final InterfaceC1162204Zt<Boolean> vl1() {
        return (InterfaceC1162204Zt) this.b.LIZ(this, R[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ReplayDataContext.class, "isPortrait", "isPortrait()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ReplayDataContext.class, "isFromCache", "isFromCache()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ReplayDataContext.class, "playDuringUpdateView", "getPlayDuringUpdateView()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ReplayDataContext.class, "playerControllerBottomMargin", "getPlayerControllerBottomMargin()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ReplayDataContext.class, "totalStopTime", "getTotalStopTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ReplayDataContext.class, "episode", "getEpisode()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ReplayDataContext.class, "isLongPressSpeed", "isLongPressSpeed()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(ReplayDataContext.class, "seekType", "getSeekType()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(ReplayDataContext.class, "seekMessageManager", "getSeekMessageManager()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(ReplayDataContext.class, "messageManager", "getMessageManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(ReplayDataContext.class, "openPanelInReplay", "getOpenPanelInReplay()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(ReplayDataContext.class, "wrdsManager", "getWrdsManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(ReplayDataContext.class, "vsMsgBoardDataContext", "getVsMsgBoardDataContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(ReplayDataContext.class, "replayUISizeGetter", "getReplayUISizeGetter()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(ReplayDataContext.class, "videoCurrentResolution", "getVideoCurrentResolution()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(ReplayDataContext.class, "playerTipsReady", "getPlayerTipsReady()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(ReplayDataContext.class, "videoSpeed", "getVideoSpeed()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(ReplayDataContext.class, "videoBackgroundBitmap", "getVideoBackgroundBitmap()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(ReplayDataContext.class, "videoBackgroundReady", "getVideoBackgroundReady()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl19);
        PropertyReference1Impl propertyReference1Impl20 = new PropertyReference1Impl(ReplayDataContext.class, "videoContainerPositionInfo", "getVideoContainerPositionInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl20);
        PropertyReference1Impl propertyReference1Impl21 = new PropertyReference1Impl(ReplayDataContext.class, "loggerHelper", "getLoggerHelper()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl21);
        PropertyReference1Impl propertyReference1Impl22 = new PropertyReference1Impl(ReplayDataContext.class, "vsDanmakuContext", "getVsDanmakuContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl22);
        PropertyReference1Impl propertyReference1Impl23 = new PropertyReference1Impl(ReplayDataContext.class, "vsInteractionDataPrepared", "getVsInteractionDataPrepared()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl23);
        PropertyReference1Impl propertyReference1Impl24 = new PropertyReference1Impl(ReplayDataContext.class, "orientationAfterChanged", "getOrientationAfterChanged()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl24);
        PropertyReference1Impl propertyReference1Impl25 = new PropertyReference1Impl(ReplayDataContext.class, "syncWidgetLoaded", "getSyncWidgetLoaded()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl25);
        PropertyReference1Impl propertyReference1Impl26 = new PropertyReference1Impl(ReplayDataContext.class, "preSeasonId", "getPreSeasonId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl26);
        PropertyReference1Impl propertyReference1Impl27 = new PropertyReference1Impl(ReplayDataContext.class, "videoGiftBehaviorStartLoad", "getVideoGiftBehaviorStartLoad()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl27);
        PropertyReference1Impl propertyReference1Impl28 = new PropertyReference1Impl(ReplayDataContext.class, "replayOffset", "getReplayOffset()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl28);
        PropertyReference1Impl propertyReference1Impl29 = new PropertyReference1Impl(ReplayDataContext.class, "replayDuration", "getReplayDuration()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl29);
        PropertyReference1Impl propertyReference1Impl30 = new PropertyReference1Impl(ReplayDataContext.class, "interactionFragmentInfoGetter", "getInteractionFragmentInfoGetter()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl30);
        PropertyReference1Impl propertyReference1Impl31 = new PropertyReference1Impl(ReplayDataContext.class, "roomFirstFrame", "getRoomFirstFrame()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl31);
        PropertyReference1Impl propertyReference1Impl32 = new PropertyReference1Impl(ReplayDataContext.class, "hasSwitched", "getHasSwitched()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl32);
        PropertyReference1Impl propertyReference1Impl33 = new PropertyReference1Impl(ReplayDataContext.class, "isEnterReturned", "isEnterReturned()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl33);
        PropertyReference1Impl propertyReference1Impl34 = new PropertyReference1Impl(ReplayDataContext.class, "enterErrorCode", "getEnterErrorCode()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl34);
        PropertyReference1Impl propertyReference1Impl35 = new PropertyReference1Impl(ReplayDataContext.class, "isHDRGuideVideoShow", "isHDRGuideVideoShow()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl35);
        PropertyReference1Impl propertyReference1Impl36 = new PropertyReference1Impl(ReplayDataContext.class, "renderStartMessageOpt", "getRenderStartMessageOpt()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl36);
        PropertyReference1Impl propertyReference1Impl37 = new PropertyReference1Impl(ReplayDataContext.class, "extensionLoaded", "getExtensionLoaded()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl37);
        PropertyReference1Impl propertyReference1Impl38 = new PropertyReference1Impl(ReplayDataContext.class, "paidManager", "getPaidManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl38);
        PropertyReference1Impl propertyReference1Impl39 = new PropertyReference1Impl(ReplayDataContext.class, "privilegeClarityManager", "getPrivilegeClarityManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl39);
        PropertyReference1Impl propertyReference1Impl40 = new PropertyReference1Impl(ReplayDataContext.class, "playFragmentSizeChange", "getPlayFragmentSizeChange()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl40);
        PropertyReference1Impl propertyReference1Impl41 = new PropertyReference1Impl(ReplayDataContext.class, "castScreenEpisode", "getCastScreenEpisode()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl41);
        PropertyReference1Impl propertyReference1Impl42 = new PropertyReference1Impl(ReplayDataContext.class, "interactionRefreshEnd", "getInteractionRefreshEnd()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl42);
        PropertyReference1Impl propertyReference1Impl43 = new PropertyReference1Impl(ReplayDataContext.class, "shadowPlayerSizeChanged", "getShadowPlayerSizeChanged()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl43);
        PropertyReference1Impl propertyReference1Impl44 = new PropertyReference1Impl(ReplayDataContext.class, "curTabId", "getCurTabId()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl44);
        PropertyReference1Impl propertyReference1Impl45 = new PropertyReference1Impl(ReplayDataContext.class, "widgetManager", "getWidgetManager()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl45);
        R = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19, propertyReference1Impl20, propertyReference1Impl21, propertyReference1Impl22, propertyReference1Impl23, propertyReference1Impl24, propertyReference1Impl25, propertyReference1Impl26, propertyReference1Impl27, propertyReference1Impl28, propertyReference1Impl29, propertyReference1Impl30, propertyReference1Impl31, propertyReference1Impl32, propertyReference1Impl33, propertyReference1Impl34, propertyReference1Impl35, propertyReference1Impl36, propertyReference1Impl37, propertyReference1Impl38, propertyReference1Impl39, propertyReference1Impl40, propertyReference1Impl41, propertyReference1Impl42, propertyReference1Impl43, propertyReference1Impl44, propertyReference1Impl45};
        Q = new C1704406f9();
    }

    public ReplayDataContext() {
        Boolean bool = Boolean.FALSE;
        this.c = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.d = ConstantKt.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(328));
        new NextLiveData();
        this.e = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.f = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.g = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.h = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.i = C1606420rnR.LIZ(this, -1, AFLambdaS390S0000000_32.get$arr$(332));
        this.j = C1606420rnR.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(429));
        this.k = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.l = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.f6399m = ConstantKt.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(431));
        this.n = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.o = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.p = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.q = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.r = C1606420rnR.LIZ(this, Float.valueOf(1.0f), AFLambdaS390S0000000_32.get$arr$(332));
        this.s = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.f6400t = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.u = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.v = ConstantKt.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(427));
        this.w = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.x = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.y = C1606420rnR.LIZ(this, 1, AFLambdaS390S0000000_32.get$arr$(332));
        this.z = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.A = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.B = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.C = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.D = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.E = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.F = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.G = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.H = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.I = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.f6397J = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.K = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.L = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.M = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.N = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.f6398O = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.P = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    }
}
