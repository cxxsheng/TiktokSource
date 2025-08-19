package com.bytedance.android.gamecp.live_impl.card;

import X.C06CO;
import X.C07YP;
import X.C0AED;
import X.C0WPS;
import X.C1614906Dw;
import X.C19650511ng;
import X.C19693111uY;
import X.C19698711vS;
import X.C19698911vU;
import X.C19699211vX;
import X.C19699511va;
import X.C19700311vi;
import X.C19701311vs;
import X.C1EWE;
import X.C646030PFm;
import X.C929920aCJ;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC15989067s;
import X.InterfaceC1721506hu;
import X.InterfaceC19544011Rr;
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
import com.bytedance.android.gamecp.base.core.service.ITrackService;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.card.GamePromoteCardV2;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.introducecard.AtmosphereContent;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.GamePropIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.ICloseClickCallback;
import com.bytedance.android.gamecp.host_api.model.introducecard.IGameCardIconCallBack;
import com.bytedance.android.gamecp.host_api.model.introducecard.IGamePromoteCard;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceCardType;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceRequestType;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceRuleType;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceShowType;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidget;
import com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView;
import com.bytedance.android.gamecp.live_impl.utils.GamePromoteCardMonitor;
import com.bytedance.android.gamecp.live_impl.utils.PromoteCardLoadOpt;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;
import kotlin.jvm.internal.ALambdaS183S0101000_39;
import kotlin.jvm.internal.ALambdaS353S0300000_39;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS615S0200000_39;
import kotlin.jvm.internal.ALambdaS95S0210000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GamePromoteCardWidget implements InterfaceC1721506hu, C07YP, IWidgetType, InterfaceC19700111vg {
    public final Context a;
    public final C19699211vX b;
    public final InterfaceC2344361Gj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final ILiveRoomControllerProvider.ProviderSource g;
    public boolean h;
    public IGamePromoteCard i;
    public int j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5522m;
    public boolean n;
    public final CompositeDisposable o;
    public final PromoteCardLoadOpt p;
    public final CardAnimationControllerPreView q;
    public final C19700311vi r;
    public final C19699511va s;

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

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType
    public final IWidgetType.ExternalWidgetType LIZLLL() {
        return IWidgetType.ExternalWidgetType.GAME_PROMPT_POP_CARD;
    }

    @Override // X.InterfaceC19700111vg
    public final PromoteCardLoadOpt LJIIJJI() {
        return this.p;
    }

    @Override // X.InterfaceC19700111vg
    public final CardAnimationControllerPreView LJIILL() {
        return this.q;
    }

    @Override // X.InterfaceC19700111vg
    public final void LJFF() {
        this.o.dispose();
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
        this.q.LJIIJJI(this, this.b, this.c);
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
        this.q.LJ().LJFF();
        GameCPLogger.LIZJ("CardLoadOpt", "show card onSuccess");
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

    @Override // X.InterfaceC19700111vg
    public final void LJIILLIIL() {
        InterfaceC1162204Zt<ArrayList<C0AED>> interfaceC1162204ZtCl1;
        ArrayList<C0AED> value;
        C0AED c0aed;
        String str;
        if (this.b.gl1().getValue().booleanValue()) {
            return;
        }
        C19650511ng c19650511ng = RoomContext.g1;
        String str2 = this.e;
        String str3 = this.f;
        String strName = this.g.name();
        c19650511ng.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str2, str3, strName);
        final String str4 = "";
        if (roomContextLIZIZ != null && (interfaceC1162204ZtCl1 = roomContextLIZIZ.cl1()) != null && (value = interfaceC1162204ZtCl1.getValue()) != null && (!value.isEmpty())) {
            C0AED c0aed2 = value.get(0);
            if ((c0aed2 instanceof C0AED) && (c0aed = c0aed2) != null && (str = c0aed.c) != null) {
                str4 = str;
            }
        }
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null) {
            iGameCPService.r(this.a, new InterfaceC19544011Rr() { // from class: X.11vZ
                @Override // X.InterfaceC19544011Rr
                public final void onResult(String status) {
                    Intrinsics.checkNotNullParameter(status, "status");
                    if (CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"pause_download", "continue_download"}).contains(status)) {
                        String str5 = str4;
                        GamePromoteCardWidget gamePromoteCardWidget = this.LIZ;
                        IntroduceRuleType introduceRuleType = IntroduceRuleType.DOWNLOADING;
                        gamePromoteCardWidget.getClass();
                        if (CollectionsKt__CollectionsKt.listOf((Object[]) new IntroduceRuleType[]{introduceRuleType, IntroduceRuleType.INSTALL_CANCEL}).contains(introduceRuleType)) {
                            GameIntroduceCardItem value2 = gamePromoteCardWidget.b.fl1().getValue();
                            if (Intrinsics.areEqual(value2.z, str5)) {
                                IntroduceShowType introduceShowType = IntroduceShowType.RULE;
                                Intrinsics.checkNotNullParameter(introduceShowType, "<set-?>");
                                value2.g = introduceShowType;
                                GamePromoteCardMonitor.LIZ(str5, value2.e, "live", introduceShowType.getType(), GamePromoteCardMonitor.Status.START, "", -1, "", "", "", gamePromoteCardWidget.g, "", "");
                                gamePromoteCardWidget.LJIJJ("tech start", value2, introduceShowType.getType());
                                CardAnimationControllerPreView.LJIJJ(gamePromoteCardWidget.q, value2, GamePromoteCardWidget.LJIJ(introduceRuleType), null, null, 28);
                                return;
                            }
                        }
                        C19698911vU.LIZ(0L, IntroduceRequestType.RULE.getType(), gamePromoteCardWidget.g, gamePromoteCardWidget.o, gamePromoteCardWidget.e, "", str5, gamePromoteCardWidget.f, new ALambdaS353S0300000_39(gamePromoteCardWidget, IntroduceShowType.RULE, introduceRuleType, 1), AFLambdaS415S0000000_2.get$arr$(6), false);
                    }
                }
            }, str4);
        }
    }

    @Override // X.InterfaceC19700111vg
    public final IGamePromoteCard LJI() {
        String str;
        GamePromoteCardV2 gamePromoteCardV2N;
        int i = this.b.fl1().getValue().e;
        String str2 = this.b.fl1().getValue().z;
        GamePropIntroduceCardItem gamePropIntroduceCardItem = this.b.fl1().getValue().i;
        if (gamePropIntroduceCardItem == null || (str = gamePropIntroduceCardItem.f) == null) {
            str = "";
        }
        if (this.i != null) {
            if (C929920aCJ.LIZ.getValue().LIZIZ()) {
                return this.i;
            }
            if (i == IntroduceCardType.PROP.getType()) {
                if (i == this.j && Intrinsics.areEqual(str2, this.k) && Intrinsics.areEqual(str, this.l)) {
                    return this.i;
                }
            } else if (i == this.j && Intrinsics.areEqual(str2, this.k)) {
                return this.i;
            }
        }
        this.j = i;
        this.k = str2;
        this.l = str;
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null) {
            gamePromoteCardV2N = iGameCPService.n(this.a, this.e, this.f, this.g.name());
        } else {
            gamePromoteCardV2N = null;
        }
        this.i = gamePromoteCardV2N;
        return gamePromoteCardV2N;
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
        this.o.dispose();
        this.q.LJIIL();
        try {
            getView().clearAnimation();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.liv8.car.gam43", "ounl", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (this.n && !this.f5522m) {
            this.n = false;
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
        this.n = z;
    }

    @Override // X.InterfaceC19700111vg
    public final void LJIIIIZZ(boolean z) {
        this.f5522m = z;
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
    public final void shouldCloseExplainCard(int i) {
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS183S0101000_39(this, i, 5));
    }

    public static String LJIJ(IntroduceRuleType introduceRuleType) {
        int i = C19701311vs.LIZ[introduceRuleType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return "card_update_from_rule_install_unfinished";
                }
                throw new NoWhenBranchMatchedException();
            }
            return "card_update_from_rule_install_cancel";
        }
        return "card_update_from_rule_downloading";
    }

    @Override // X.InterfaceC19700111vg
    public final void LIZIZ(GameIntroduceCardItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS564S0200000_39(this, item, 43));
    }

    public final void LJII(Boolean bool) {
        this.b.F = SystemClock.elapsedRealtime();
        LJIIZILJ(this, null, 0L, bool, 3);
    }

    @Override // X.InterfaceC19700111vg
    public final void LJIIIZ(GameIntroduceCardItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS564S0200000_39(item, this, 41));
    }

    @Override // X.InterfaceC19700111vg
    public final void LJIILIIL(AtmosphereContent atmosphereContent) {
        Intrinsics.checkNotNullParameter(atmosphereContent, "atmosphereContent");
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS564S0200000_39(this, atmosphereContent, 42));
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

    public final boolean LJIL(String str) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidget.LIZJ(X.0AED):void");
    }

    public final void LJIJJLI(GameIntroduceCardItem gameIntroduceCardItem) {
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
        com.bytedance.android.livesdkapi.depend.IntroduceShowType introduceShowType = com.bytedance.android.livesdkapi.depend.IntroduceShowType.MANUAL;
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

    /* JADX WARN: Removed duplicated region for block: B:113:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0316  */
    @Override // X.InterfaceC19700111vg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(java.lang.Boolean r15) {
        /*
            Method dump skipped, instructions count: 1060
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidget.LJIIL(java.lang.Boolean):void");
    }

    @Override // X.InterfaceC19700111vg
    public final void onCardShow(GameIntroduceCardItem gameIntroduceCardItem, boolean z) {
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS95S0210000_39(this, gameIntroduceCardItem, z, 1));
    }

    @Override // X.C07YP
    public final void onFail(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.q.LJ().LJ(i, msg);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show card onFail：");
        sb.append(i);
        sb.append("  ");
        sb.append(msg);
        GameCPLogger.LIZJ("CardLoadOpt", StringBuilderCache.release(sb));
    }

    public final void LJIJI(GameIntroduceCardItem gameIntroduceCardItem, String str) throws JSONException {
        String type;
        IntroduceShowType introduceShowType;
        GamePromoteCardLogger.LIZIZ(gameIntroduceCardItem, str);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("game_id", this.b.al1().getValue());
        C19699211vX c19699211vX = this.b;
        jSONObject.put("game_name", ((InterfaceC1162304Zu) c19699211vX.f3995m.LIZ(c19699211vX, C19699211vX.V0[6])).getValue());
        jSONObject.put("fail_reason", str);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        GameCPLogger.LIZJ("explain_card_auto_card_show_failed", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("previous_page", "start_page");
        String strLIZ = "";
        jSONObject2.put("previous_page_attr", "");
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("current_page", "live_detail");
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("show_time", "live");
        if (gameIntroduceCardItem == null || (introduceShowType = gameIntroduceCardItem.g) == null || (type = introduceShowType.getType()) == null) {
            type = "";
        }
        jSONObject4.put("show_type", type);
        jSONObject4.put("status", "fail");
        jSONObject4.put(MiPushCommandMessage.KEY_REASON, str);
        ITrackService iTrackService = (ITrackService) C646030PFm.LIZ(ITrackService.class);
        int i = 0;
        if (iTrackService != null) {
            iTrackService.sendLog("dygame_result_show", MapsKt__MapsKt.mapOf(TuplesKt.to("route", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)), TuplesKt.to("location", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3)), TuplesKt.to("module_name", "game_ad"), TuplesKt.to("attr", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4))));
        }
        ITrackService iTrackService2 = (ITrackService) C646030PFm.LIZ(ITrackService.class);
        if (iTrackService2 != null) {
            iTrackService2.sendLog("dygame_result_show", MapsKt__MapsKt.mapOf(TuplesKt.to("route", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)), TuplesKt.to("location", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3)), TuplesKt.to("product_type", "game_ad_request_result"), TuplesKt.to("attr", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4))));
        }
        if (gameIntroduceCardItem != null) {
            strLIZ = C19698711vS.LIZ(gameIntroduceCardItem);
            i = gameIntroduceCardItem.e;
        }
        GamePromoteCardMonitor.LIZ(strLIZ, i, "live", IntroduceShowType.AUTO.getType(), GamePromoteCardMonitor.Status.CANCEL, str, -1, "", "", "", this.g, "", "");
    }

    public final void LJIJJ(String str, GameIntroduceCardItem gameIntroduceCardItem, String str2) {
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if (interfaceC19606011gV != null) {
            HashMap map = new HashMap();
            map.put("status", str);
            map.put("from", "android");
            if (gameIntroduceCardItem != null) {
                if (str2 == null) {
                    map.put("show_type", gameIntroduceCardItem.g.getType());
                } else {
                    map.put("show_type", str2);
                }
                map.put("introduce_type", String.valueOf(gameIntroduceCardItem.e));
            }
            interfaceC19606011gV.reportFullLinkEvent(map);
        }
    }

    public static void LJIIZILJ(final GamePromoteCardWidget gamePromoteCardWidget, String str, long j, final Boolean bool, int i) {
        long type = j;
        String str2 = str;
        if ((i & 1) != 0) {
            str2 = null;
        }
        if ((i & 2) != 0) {
            type = IntroduceRequestType.MANUAL.getType();
        }
        if ((i & 4) != 0) {
            bool = Boolean.FALSE;
        }
        gamePromoteCardWidget.getClass();
        C19650511ng c19650511ng = RoomContext.g1;
        String str3 = gamePromoteCardWidget.e;
        String str4 = gamePromoteCardWidget.f;
        String strName = gamePromoteCardWidget.g.name();
        c19650511ng.getClass();
        final RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str3, str4, strName);
        final String str5 = str2;
        final long j2 = type;
        C19698911vU.LIZ(0L, type, gamePromoteCardWidget.g, gamePromoteCardWidget.o, gamePromoteCardWidget.e, "", str2, gamePromoteCardWidget.f, new Function2<GameIntroduceCardItem, Boolean, Unit>() { // from class: com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidget$fetchIntroduceCardV2$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Removed duplicated region for block: B:44:0x016a  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x01ae  */
            /* JADX WARN: Removed duplicated region for block: B:77:0x024f  */
            /* JADX WARN: Removed duplicated region for block: B:93:0x02d4  */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem r24, java.lang.Boolean r25) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 825
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidget$fetchIntroduceCardV2$2.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        }, new ALambdaS615S0200000_39(gamePromoteCardWidget, roomContextLIZIZ, 7), false);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.11vi] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.11va] */
    public GamePromoteCardWidget(Context context, C19699211vX dataContext, InterfaceC2344361Gj1 iLiveRoomViewHandler, String str, String roomID, String uniqueKey, ILiveRoomControllerProvider.ProviderSource source) {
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
        this.o = new CompositeDisposable();
        this.p = new PromoteCardLoadOpt();
        this.q = C19693111uY.LIZ.LIZ(this.e, this.f, this.g);
        this.r = new ICloseClickCallback() { // from class: X.11vi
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
                    com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidget r0 = r6.LIZ
                    com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView r0 = r0.q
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
                throw new UnsupportedOperationException("Method not decompiled: X.C19700311vi.onReceiveLynxCloseEvent(java.lang.String, java.lang.String, int):void");
            }
        };
        this.s = new IGameCardIconCallBack() { // from class: X.11va
            @Override // com.bytedance.android.gamecp.host_api.model.introducecard.IGameCardIconCallBack
            public final void LIZ(long j, long j2, boolean z) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j3 = jCurrentTimeMillis - j2;
                long j4 = jElapsedRealtime - j3;
                if (this.LIZ.b.fl1().getValue().k) {
                    C19650511ng c19650511ng = RoomContext.g1;
                    GamePromoteCardWidget gamePromoteCardWidget = this.LIZ;
                    String str2 = gamePromoteCardWidget.e;
                    String str3 = gamePromoteCardWidget.f;
                    String strName = gamePromoteCardWidget.g.name();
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
                    GamePromoteCardWidget gamePromoteCardWidget2 = this.LIZ;
                    GamePromoteCardMonitor.LIZJ(strLIZ, gamePromoteCardWidget2.j, gamePromoteCardWidget2.e, gamePromoteCardWidget2.f, gamePromoteCardWidget2.g);
                }
            }
        };
    }
}
