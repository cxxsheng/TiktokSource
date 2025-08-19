package com.bytedance.android.gamecp.live_impl.card;

import X.C06CO;
import X.C07YP;
import X.C0WPS;
import X.C0ZMI;
import X.C1614906Dw;
import X.C19650511ng;
import X.C19693111uY;
import X.C19698711vS;
import X.C19698911vU;
import X.C19699111vW;
import X.C19699211vX;
import X.C19699611vb;
import X.C19700411vj;
import X.C1EWE;
import X.C646030PFm;
import X.InterfaceC1162204Zt;
import X.InterfaceC15989067s;
import X.InterfaceC1721506hu;
import X.InterfaceC19606011gV;
import X.InterfaceC19700111vg;
import X.InterfaceC2344361Gj1;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.card.GamePromoteCardV2;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.introducecard.AtmosphereContent;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.ICloseClickCallback;
import com.bytedance.android.gamecp.host_api.model.introducecard.IGameCardIconCallBack;
import com.bytedance.android.gamecp.host_api.model.introducecard.IGamePromoteCard;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceCardType;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceRequestType;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent;
import com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidgetV2;
import com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView;
import com.bytedance.android.gamecp.live_impl.utils.GamePromoteCardMonitor;
import com.bytedance.android.gamecp.live_impl.utils.PromoteCardLoadOpt;
import com.bytedance.android.livesdkapi.depend.IntroduceShowType;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS353S0300000_39;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS615S0200000_39;
import kotlin.jvm.internal.ALambdaS95S0210000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GamePromoteCardWidgetV2 implements InterfaceC1721506hu, C07YP, IWidgetType, InterfaceC19700111vg, C0ZMI {
    public final Context a;
    public final C19699211vX b;
    public final InterfaceC2344361Gj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final ILiveRoomControllerProvider.ProviderSource g;
    public boolean h;
    public IGamePromoteCard i;
    public boolean j;
    public boolean k;
    public final CompositeDisposable l;

    /* renamed from: m, reason: collision with root package name */
    public final PromoteCardLoadOpt f5523m;
    public final CardAnimationControllerPreView n;
    public final C19700411vj o;
    public final C19699611vb p;

    @Override // X.InterfaceC19700111vg
    public final void LJIILLIIL() {
    }

    @Override // X.InterfaceC1447650nfM
    public final void onLoad() {
        this.h = true;
    }

    @Override // X.InterfaceC1447650nfM
    public final void onShow() {
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewAttached(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewWillDetach() {
    }

    @Override // X.InterfaceC19700111vg
    public final void shouldCloseExplainCard(int i) {
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType
    public final IWidgetType.ExternalWidgetType LIZLLL() {
        return IWidgetType.ExternalWidgetType.UNKNOWN;
    }

    @Override // X.InterfaceC19700111vg
    public final PromoteCardLoadOpt LJIIJJI() {
        return this.f5523m;
    }

    @Override // X.InterfaceC19700111vg
    public final CardAnimationControllerPreView LJIILL() {
        return this.n;
    }

    @Override // X.InterfaceC19700111vg
    public final void LJFF() {
        this.l.dispose();
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewDetached() {
        IGamePromoteCard iGamePromoteCard = this.i;
        if (iGamePromoteCard != null) {
            iGamePromoteCard.onViewDetached();
        }
    }

    @Override // X.InterfaceC19700111vg
    public final void LJIIJ() {
        this.n.LJIIJJI(this, this.b, this.c);
    }

    @Override // X.InterfaceC1447650nfM
    public final View getView() {
        View view;
        IGamePromoteCard iGamePromoteCardLJI = LJI();
        if (iGamePromoteCardLJI != null) {
            view = iGamePromoteCardLJI.getView();
        } else {
            view = null;
        }
        Intrinsics.checkNotNull(view);
        return view;
    }

    @Override // X.C07YP
    public final void onSuccess() {
        this.n.LJ().LJFF();
        GameCPLogger.LIZJ("CardLoadOpt", "show card onSuccess");
    }

    @Override // X.InterfaceC19700111vg
    public final IGamePromoteCard LJI() {
        GamePromoteCardV2 gamePromoteCardV2N;
        IGamePromoteCard iGamePromoteCard = this.i;
        if (iGamePromoteCard != null) {
            return iGamePromoteCard;
        }
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null) {
            gamePromoteCardV2N = iGameCPService.n(this.a, this.e, this.f, this.g.name());
        } else {
            gamePromoteCardV2N = null;
        }
        this.i = gamePromoteCardV2N;
        return gamePromoteCardV2N;
    }

    @Override // X.InterfaceC19700111vg
    public final void LJIILJJIL() {
        InterfaceC15989067s interfaceC15989067s;
        if (!this.h) {
            if ((!C0WPS.LIZ()) || HostProxy.getHostService().getLiveService().isNewLandscape()) {
                interfaceC15989067s = C1614906Dw.LIZ;
            } else {
                interfaceC15989067s = C06CO.LIZ;
            }
            this.c.LIZIZ(this, interfaceC15989067s);
        }
    }

    @Override // X.C0ZMI
    public final void onIntercept() {
        C19699111vW c19699111vWLJ = this.n.LJ();
        c19699111vWLJ.getClass();
        CardAnimationEvent cardAnimationEvent = c19699111vWLJ.LIZIZ;
        if (cardAnimationEvent != null) {
            C19699111vW.LJIIIIZZ(c19699111vWLJ, cardAnimationEvent, GamePromoteCardMonitor.Status.CANCEL, "当前处于横屏看播锁屏状态，交互层不展示", 1, null, null, null, 112);
            C19699111vW.LJII(cardAnimationEvent, "card show intercept", "当前处于横屏看播锁屏状态，交互层不展示");
        }
        c19699111vWLJ.LIZIZ = null;
    }

    @Override // X.InterfaceC1447650nfM
    public final void onUnload() throws JSONException {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        C19650511ng c19650511ng = RoomContext.g1;
        String str = this.e;
        String str2 = this.f;
        String strName = this.g.name();
        c19650511ng.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str2, strName);
        if (roomContextLIZIZ != null && (interfaceC1162204ZtFl1 = roomContextLIZIZ.fl1()) != null) {
            interfaceC1162204ZtFl1.setValue(Boolean.FALSE);
        }
        this.h = false;
        this.l.dispose();
        this.n.LJIIL();
        try {
            getView().clearAnimation();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.liv8.car.GamePromoteCardWidgetV2", "ounl", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (this.k && !this.j) {
            this.k = false;
            GameIntroduceCardItem value = this.b.fl1().getValue();
            JSONObject jSONObject = new JSONObject();
            String str3 = value.p;
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("game_name", str3);
            String str5 = value.z;
            if (str5 != null) {
                str4 = str5;
            }
            jSONObject.put("game_id", str4);
            jSONObject.put("active", "0");
            jSONObject.put("hide_reason", "exit_room");
            jSONObject.put("card_type", value.e);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            GameCPLogger.LIZJ("explain_card_dismiss", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            if (this.b.fl1().getValue().e == IntroduceCardType.PROP.getType()) {
                GamePromoteCardLogger.LIZJ(this.b.fl1().getValue(), 0);
                return;
            }
            GamePromoteCardLogger.LIZ(this.b.fl1().getValue());
            if (!this.b.hl1()) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("game_id", C19698711vS.LIZ(this.b.fl1().getValue()));
            jSONObject2.put("game_name", C19698711vS.LIZIZ(this.b.fl1().getValue()));
            jSONObject2.put("hide_reason", "user_exit_room");
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
            GameCPLogger.LIZJ("explain_card_auto_card_hide", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        }
    }

    @Override // X.InterfaceC19700111vg
    public final void LJ(boolean z) {
        this.k = z;
    }

    @Override // X.InterfaceC19700111vg
    public final void LJIIIIZZ(boolean z) {
        this.j = z;
    }

    @Override // X.InterfaceC19700111vg
    public final void LIZ(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        IGamePromoteCard iGamePromoteCardLJI = LJI();
        if (iGamePromoteCardLJI != null) {
            iGamePromoteCardLJI.LIZ(params);
        }
    }

    @Override // X.InterfaceC19700111vg
    public final void LIZIZ(GameIntroduceCardItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS564S0200000_39(this, item, 46));
    }

    @Override // X.InterfaceC19700111vg
    public final void LJIIIZ(GameIntroduceCardItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS564S0200000_39(item, this, 44));
    }

    @Override // X.InterfaceC19700111vg
    public final void LJIILIIL(AtmosphereContent atmosphereContent) {
        Intrinsics.checkNotNullParameter(atmosphereContent, "atmosphereContent");
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS564S0200000_39(this, atmosphereContent, 45));
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewWillAttach(Rect viewContainerLayoutParam) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        View view = getView();
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
    }

    public final boolean LJIJI(String str) {
        if (!Intrinsics.areEqual(str, this.e)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("房间信息发生变化，roomID=");
            sb.append(str);
            sb.append(",this.roomID=");
            sb.append(this.e);
            C1EWE.LIZIZ(6, "game-promote", StringBuilderCache.release(sb));
            return true;
        }
        return false;
    }

    public final void LJII(Boolean bool) {
        this.b.F = SystemClock.elapsedRealtime();
        long type = IntroduceRequestType.MANUAL.getType();
        C19650511ng c19650511ng = RoomContext.g1;
        String str = this.e;
        String str2 = this.f;
        String strName = this.g.name();
        c19650511ng.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str2, strName);
        C19698911vU.LIZ(0L, type, this.g, this.l, this.e, "", null, this.f, new ALambdaS353S0300000_39(this, roomContextLIZIZ, bool, 2), new ALambdaS615S0200000_39(this, roomContextLIZIZ, 10), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C0AED r12) {
        /*
            r11 = this;
            if (r12 == 0) goto L1b
            com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker r0 = com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker.LIZ
            java.lang.String r1 = com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker.LJI
            java.lang.String r2 = "game_id"
            java.lang.String r3 = r12.c
            r4 = 1
            r5 = 16
            com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker.LIZ(r0, r1, r2, r3, r4, r5)
            java.lang.String r1 = com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker.LJI
            java.lang.String r2 = "game_name"
            java.lang.String r3 = X.C19650211nd.LJFF(r12)
            com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker.LIZ(r0, r1, r2, r3, r4, r5)
        L1b:
            com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker r5 = com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker.LIZ
            java.lang.String r6 = com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker.LJI
            java.lang.String r7 = "user_id"
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            com.bytedance.android.gamecp.host_api.service.IHostUserService r0 = r0.getUserService()
            java.lang.String r8 = r0.getCurUserId()
            r9 = 1
            r10 = 16
            com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker.LIZ(r5, r6, r7, r8, r9, r10)
            java.lang.String r6 = com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker.LJI
            java.lang.String r7 = "room_id"
            java.lang.String r8 = r11.e
            com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker.LIZ(r5, r6, r7, r8, r9, r10)
            com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider$ProviderSource r0 = r11.g
            boolean r0 = X.C19650311ne.LIZIZ(r0)
            if (r0 == 0) goto L6c
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            com.bytedance.android.gamecp.host_api.service.IHostLiveService r4 = r0.getLiveService()
            java.lang.String r0 = r11.e
            long r0 = java.lang.Long.parseLong(r0)
            java.lang.String r3 = r11.f
            com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider$ProviderSource r2 = r11.g
            java.lang.String r2 = r2.name()
            com.bytedance.android.gamecp.host_api.model.Room r0 = r4.LJJJJZ(r0, r3, r2)
            if (r0 == 0) goto L7f
            java.lang.String r8 = r0.getOwnerUserId()
        L64:
            java.lang.String r6 = com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker.LJI
            java.lang.String r7 = "anchor_id"
            com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker.LIZ(r5, r6, r7, r8, r9, r10)
            return
        L6c:
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            com.bytedance.android.gamecp.host_api.service.IHostLiveService r0 = r0.getLiveService()
            com.bytedance.android.gamecp.host_api.model.Room r0 = r0.LIZJ()
            if (r0 == 0) goto L7f
            java.lang.String r8 = r0.getOwnerUserId()
            goto L64
        L7f:
            r8 = 0
            goto L64
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidgetV2.LIZJ(X.0AED):void");
    }

    public final void LJIJ(GameIntroduceCardItem gameIntroduceCardItem) {
        String strLIZ = C19698711vS.LIZ(gameIntroduceCardItem);
        String strLIZIZ = C19698711vS.LIZIZ(gameIntroduceCardItem);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("game_id", strLIZ);
        jSONObject.put("game_name", strLIZIZ);
        jSONObject.put("card_type", gameIntroduceCardItem.e);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        GameCPLogger.LIZJ("explain_card_show_for_enter", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        int i = gameIntroduceCardItem.e;
        IntroduceShowType introduceShowType = IntroduceShowType.MANUAL;
        GamePromoteCardMonitor.LIZ(strLIZ, i, "enter", introduceShowType.getType(), GamePromoteCardMonitor.Status.START, "", -1, "", "", "", this.g, this.e, this.f);
        String type = introduceShowType.getType();
        C19650511ng c19650511ng = RoomContext.g1;
        String str = this.e;
        String str2 = this.f;
        String strName = this.g.name();
        c19650511ng.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str2, strName);
        if (roomContextLIZIZ != null && roomContextLIZIZ.j) {
            if (strLIZ.length() == 0) {
                strLIZ = C19698711vS.LIZ(gameIntroduceCardItem);
            }
            GamePromoteCardMonitor.LIZ(strLIZ, gameIntroduceCardItem.e, "enter", type, GamePromoteCardMonitor.Status.WILL_SHOW, "", -1, "", "", "", this.g, this.e, this.f);
            roomContextLIZIZ.j = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x031f  */
    @Override // X.InterfaceC19700111vg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(java.lang.Boolean r16) {
        /*
            Method dump skipped, instructions count: 873
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidgetV2.LJIIL(java.lang.Boolean):void");
    }

    @Override // X.InterfaceC19700111vg
    public final void onCardShow(GameIntroduceCardItem gameIntroduceCardItem, boolean z) {
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS95S0210000_39(this, gameIntroduceCardItem, z, 2));
    }

    public static void LJIIZILJ(GamePromoteCardWidgetV2 gamePromoteCardWidgetV2, GameIntroduceCardItem gameIntroduceCardItem) {
        gamePromoteCardWidgetV2.getClass();
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if (interfaceC19606011gV != null) {
            HashMap map = new HashMap();
            map.put("status", "tech start");
            map.put("from", "android");
            if (gameIntroduceCardItem != null) {
                map.put("show_type", gameIntroduceCardItem.g.getType());
                map.put("introduce_type", String.valueOf(gameIntroduceCardItem.e));
            }
            interfaceC19606011gV.reportFullLinkEvent(map);
        }
    }

    @Override // X.C07YP
    public final void onFail(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.n.LJ().LJ(i, msg);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show card onFail：");
        sb.append(i);
        sb.append("  ");
        sb.append(msg);
        GameCPLogger.LIZJ("CardLoadOpt", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.11vj] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.11vb] */
    public GamePromoteCardWidgetV2(Context context, C19699211vX dataContext, InterfaceC2344361Gj1 iLiveRoomViewHandler, String str, String roomID, String uniqueKey, ILiveRoomControllerProvider.ProviderSource source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(iLiveRoomViewHandler, "iLiveRoomViewHandler");
        Intrinsics.checkNotNullParameter(roomID, "roomID");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        this.a = context;
        this.b = dataContext;
        this.c = iLiveRoomViewHandler;
        this.d = str;
        this.e = roomID;
        this.f = uniqueKey;
        this.g = source;
        this.l = new CompositeDisposable();
        this.f5523m = new PromoteCardLoadOpt();
        this.n = C19693111uY.LIZ.LIZ(this.e, this.f, this.g);
        this.o = new ICloseClickCallback() { // from class: X.11vj
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:5:0x0009  */
            @Override // com.bytedance.android.gamecp.host_api.model.introducecard.ICloseClickCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onReceiveLynxCloseEvent(java.lang.String r7, java.lang.String r8, int r9) {
                /*
                    r6 = this;
                    if (r8 == 0) goto L9
                    int r0 = r8.hashCode()
                    switch(r0) {
                        case 48: goto L19;
                        case 49: goto L24;
                        case 50: goto L31;
                        case 51: goto L49;
                        case 52: goto L54;
                        default: goto L9;
                    }
                L9:
                    java.lang.String r1 = "other"
                Lb:
                    com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidgetV2 r0 = r6.LIZ
                    com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView r0 = r0.n
                    r3 = 0
                    java.lang.Boolean r4 = java.lang.Boolean.TRUE
                    r5 = 20
                    r2 = r7
                    com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView.LJI(r0, r1, r2, r3, r4, r5)
                    return
                L19:
                    java.lang.String r0 = "0"
                    boolean r0 = r8.equals(r0)
                    if (r0 == 0) goto L9
                    java.lang.String r1 = "timeout"
                    goto Lb
                L24:
                    java.lang.String r0 = "1"
                    boolean r0 = r8.equals(r0)
                    if (r0 == 0) goto L9
                    java.lang.String r1 = X.C19699011vV.LIZ(r9)
                    goto Lb
                L31:
                    java.lang.String r0 = "2"
                    boolean r0 = r8.equals(r0)
                    if (r0 == 0) goto L9
                    java.lang.Class<com.bytedance.android.gamecp.base.core.service.IGameCPService> r0 = com.bytedance.android.gamecp.base.core.service.IGameCPService.class
                    X.0PEI r0 = X.C646030PFm.LIZ(r0)
                    com.bytedance.android.gamecp.base.core.service.IGameCPService r0 = (com.bytedance.android.gamecp.base.core.service.IGameCPService) r0
                    if (r0 == 0) goto L46
                    r0.u()
                L46:
                    java.lang.String r1 = "manual_close"
                    goto Lb
                L49:
                    java.lang.String r0 = "3"
                    boolean r0 = r8.equals(r0)
                    if (r0 == 0) goto L9
                    java.lang.String r1 = "leave_live"
                    goto Lb
                L54:
                    java.lang.String r0 = "4"
                    boolean r0 = r8.equals(r0)
                    if (r0 == 0) goto L9
                    java.lang.String r1 = "anchor_close_live"
                    goto Lb
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19700411vj.onReceiveLynxCloseEvent(java.lang.String, java.lang.String, int):void");
            }
        };
        this.p = new IGameCardIconCallBack() { // from class: X.11vb
            @Override // com.bytedance.android.gamecp.host_api.model.introducecard.IGameCardIconCallBack
            public final void LIZ(long j, long j2, boolean z) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j3 = jCurrentTimeMillis - j2;
                long j4 = jElapsedRealtime - j3;
                if (this.LIZ.b.fl1().getValue().k) {
                    C19650511ng c19650511ng = RoomContext.g1;
                    GamePromoteCardWidgetV2 gamePromoteCardWidgetV2 = this.LIZ;
                    String str2 = gamePromoteCardWidgetV2.e;
                    String str3 = gamePromoteCardWidgetV2.f;
                    String strName = gamePromoteCardWidgetV2.g.name();
                    c19650511ng.getClass();
                    RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str2, str3, strName);
                    if (roomContextLIZIZ != null && !roomContextLIZIZ.T) {
                        return;
                    }
                    C19699211vX c19699211vX = this.LIZ.b;
                    long j5 = j2 - j;
                    if (j5 <= 0) {
                        j5 = jElapsedRealtime - c19699211vX.K;
                    }
                    c19699211vX.R = j5;
                    c19699211vX.b = j4;
                    c19699211vX.U = z;
                    c19699211vX.S = j3;
                    c19699211vX.T = (j4 - j5) - c19699211vX.K;
                    String strLIZ = C19698711vS.LIZ(c19699211vX.fl1().getValue());
                    this.LIZ.getClass();
                    GamePromoteCardWidgetV2 gamePromoteCardWidgetV22 = this.LIZ;
                    GamePromoteCardMonitor.LIZJ(strLIZ, 0, gamePromoteCardWidgetV22.e, gamePromoteCardWidgetV22.f, gamePromoteCardWidgetV22.g);
                }
            }
        };
    }
}
