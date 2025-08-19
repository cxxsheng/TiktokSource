package com.bytedance.android.livesdk.chatroom.ui.framework.base;

import X.AbstractC1569505yU;
import X.C04N8;
import X.C04N9;
import X.C06KX;
import X.C1535405sz;
import X.C1535705t2;
import X.C1535905t4;
import X.C1536305t8;
import X.C1558205wf;
import X.C1560905x6;
import X.C1567305y8;
import X.C1641106Ny;
import X.C1772406q7;
import X.C183P;
import X.InterfaceC1162204Zt;
import X.InterfaceC1531505sM;
import X.InterfaceC1572905z2;
import X.InterfaceC15989067s;
import X.InterfaceC1939807c1;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.room.IExternalFunctionInjector;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livehostapi.business.IMiddlewareHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService;
import com.bytedance.android.livesdk.chatroom.ui.framework.ext.RoomContextExtKt;
import com.bytedance.android.livesdk.room.handler.SimpleLiveRoomViewHandler;
import com.bytedance.android.livesdk.room.service.ExternalFunctionInjectorService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.state.RoomState;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.android.livesdkapi.toolbar.ToolbarBehaviorData;
import com.bytedance.android.livesdkapi.util.LiveEnterRoomControllerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS54S1000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class InteractionRoomControllerManager extends AbstractC1569505yU implements Observer<KVData> {
    public C1641106Ny b;
    public int c;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public SimpleLiveRoomViewHandler i;
    public C06KX j;
    public C04N8 d = new C04N8();
    public final CompositeDisposable k = new CompositeDisposable();

    public abstract RoomState LJIILLIIL(Bundle bundle, Room room, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, boolean z);

    public abstract Map<InterfaceC15989067s, InterfaceC1939807c1> LJIJI();

    @Override // X.AbstractC1569505yU
    public final void LJIIIZ() {
        LJIJ(AFLambdaS355S0000000_3.get$arr$(352));
    }

    @Override // X.AbstractC1569505yU
    public final void LJIIJ() {
        LJIJ(AFLambdaS355S0000000_3.get$arr$(356));
    }

    @Override // X.AbstractC1569505yU
    public final void LJIIJJI() {
        LJIJ(AFLambdaS355S0000000_3.get$arr$(357));
    }

    @Override // X.AbstractC1569505yU
    public final void LJIILIIL() {
        LJIJ(AFLambdaS355S0000000_3.get$arr$(358));
    }

    @Override // X.AbstractC1569505yU
    public final void LJIILJJIL() {
        LJIJ(AFLambdaS355S0000000_3.get$arr$(359));
    }

    @Override // X.AbstractC1569505yU
    public final void LJIIIIZZ() {
        this.k.dispose();
        LIZLLL().LIZIZ().removeObserver(this);
        LJIJ(AFLambdaS355S0000000_3.get$arr$(351));
        this.b = null;
    }

    public final C1641106Ny LJIJJLI() {
        C1641106Ny c1641106Ny = this.b;
        if (c1641106Ny == null) {
            C1641106Ny c1641106Ny2 = (C1641106Ny) C183P.LIZIZ(LIZLLL().LIZ, null).LIZ(C1641106Ny.class);
            this.b = c1641106Ny2;
            return c1641106Ny2;
        }
        return c1641106Ny;
    }

    public final boolean LJJ() {
        if (LiveFlavorUtils.isDouyin) {
            if (C1535905t4.LIZ.getValue().LIZ() == 1 || C1535405sz.LIZ.getValue().LIZ() == 1 || C1535705t2.LIZ.getValue().LIZ() == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJJI() {
        if (!this.e) {
            LJIJ(new ALambdaS887S0100000_3(this, 472));
            this.e = true;
        }
        Disposable disposableLIZ = RoomContextExtKt.LIZ(LIZLLL().LIZLLL(), new ALambdaS834S0100000_3(this, 220));
        if (disposableLIZ != null) {
            RxUtilKt.LIZIZ(disposableLIZ, this.k);
        }
        LJIJ(AFLambdaS355S0000000_3.get$arr$(350));
    }

    public final void LJIIZILJ() {
        ILivePlayerClient iLivePlayerClientCurPlayer;
        IRoomEventHub eventHub;
        LJIJ(new ALambdaS887S0100000_3(this, 466));
        LJIJ(new ALambdaS887S0100000_3(this, 467));
        if (!this.e) {
            LJIJ(new ALambdaS887S0100000_3(this, 468));
            this.e = true;
        }
        if (!this.h && (iLivePlayerClientCurPlayer = LivePlatformPlayerManager.curPlayer(LIZLLL().LIZJ().getId(), false)) != null && (eventHub = iLivePlayerClientCurPlayer.getEventHub()) != null) {
            LJIJ(new ALambdaS887S0100000_3(eventHub, 469));
            this.h = true;
        }
        LJIJ(new ALambdaS887S0100000_3(this, 470));
    }

    @Override // X.AbstractC1569505yU
    public final void LJ() {
        LJIJ(new ALambdaS887S0100000_3(this, 473));
        ILivePlayerClient iLivePlayerClientCurPlayer = LivePlatformPlayerManager.curPlayer(LIZLLL().LIZJ().getId(), false);
        if (iLivePlayerClientCurPlayer != null) {
            IRoomEventHub eventHub = iLivePlayerClientCurPlayer.getEventHub();
            if (!this.h) {
                LJIJ(new ALambdaS887S0100000_3(eventHub, 471));
                this.h = true;
            }
        }
        LIZLLL().LIZIZ().observeForever("cmd_p0_widget_loaded", this);
        LIZLLL().LIZIZ().observeForever("cmd_widget_loaded", this);
        LIZLLL().LIZIZ().observeForever("cmd_specific_widget_loaded", this);
        LIZLLL().LIZIZ().observeForever("cmd_specific_view_loaded", this);
        LIZLLL().LIZIZ().observeForever("cmd_specific_behavior_loaded", this);
        LIZLLL().LIZIZ().observeForever("cmd_specific_behavior_un_loaded", this);
        LIZLLL().LIZIZ().observeForever("data_right_card_loaded", this);
        LIZLLL().LIZIZ().observeForever("cmd_new_toolbar_double_check", this);
    }

    @Override // X.AbstractC1569505yU
    public final void LJI() {
        Object gameCpRoomControllerProvider;
        IGameCpLiveService gameCpLiveService;
        Object obj = LIZLLL().LIZIZ().get("room_controller_unique_key", (String) 0);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.c = ((Number) obj).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mParentFragmentCode = ");
        sb.append(this.c);
        sb.append(", abs = ");
        sb.append(hashCode());
        ALogger.i("RoomControllerTracer", StringBuilderCache.release(sb));
        C04N8 value = C04N9.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        C04N8 c04n8 = value;
        this.d = c04n8;
        if (!c04n8.LIZ || !c04n8.LJFF) {
            IMiddlewareHostGameCP iMiddlewareHostGameCP = (IMiddlewareHostGameCP) ServiceManager.getService(IHostGameCP.class);
            if (iMiddlewareHostGameCP != null && (gameCpLiveService = iMiddlewareHostGameCP.getGameCpLiveService()) != null) {
                gameCpRoomControllerProvider = gameCpLiveService.getGameCpRoomControllerProvider();
            } else {
                gameCpRoomControllerProvider = null;
            }
            if (LJJ() && (gameCpRoomControllerProvider instanceof ILiveRoomControllerProvider)) {
                ExternalFunctionInjectorService externalFunctionInjectorService = (ExternalFunctionInjectorService) ServiceManager.getService(ExternalFunctionInjectorService.class);
                if (externalFunctionInjectorService != null) {
                    externalFunctionInjectorService.injectRoomControllerProvider((ILiveRoomControllerProvider) gameCpRoomControllerProvider);
                }
                LiveEnterRoomControllerUtilKt.setHasGameCpInjected(true);
            }
        }
        LJIJ(AFLambdaS355S0000000_3.get$arr$(354));
    }

    public final SimpleLiveRoomViewHandler LJIL() {
        C1641106Ny c1641106NyLJIJJLI;
        InterfaceC1162204Zt<Map<InterfaceC15989067s, InterfaceC1939807c1>> interfaceC1162204ZtBl1;
        Map<InterfaceC15989067s, InterfaceC1939807c1> value;
        InterfaceC1939807c1 interfaceC1939807c1;
        InterfaceC1572905z2 interfaceC1572905z2;
        InterfaceC1531505sM interfaceC1531505sM;
        SimpleLiveRoomViewHandler simpleLiveRoomViewHandler = this.i;
        if (simpleLiveRoomViewHandler == null) {
            simpleLiveRoomViewHandler = new SimpleLiveRoomViewHandler(LJIJI(), LIZLLL().LIZLLL().Nm1().getValue(), LIZLLL().LIZIZ());
            this.i = simpleLiveRoomViewHandler;
            C1567305y8 c1567305y8 = LIZLLL().LJFF;
            if (c1567305y8 != null && (interfaceC1572905z2 = c1567305y8.LJIIJ) != null && (interfaceC1531505sM = (InterfaceC1531505sM) interfaceC1572905z2.getAbility(InterfaceC1531505sM.class)) != null) {
                interfaceC1531505sM.Nk1();
            }
            LIZLLL().LIZLLL().getLiveRoomViewHandler().setValue(this.i);
        } else {
            Map<InterfaceC15989067s, InterfaceC1939807c1> map = simpleLiveRoomViewHandler.LIZ;
            if (LIZLLL().LIZLLL().Sl1().getValue() != null && (c1641106NyLJIJJLI = LJIJJLI()) != null && (interfaceC1162204ZtBl1 = c1641106NyLJIJJLI.bl1()) != null && (value = interfaceC1162204ZtBl1.getValue()) != null) {
                for (InterfaceC15989067s interfaceC15989067s : value.keySet()) {
                    if (!map.containsKey(interfaceC15989067s) && (interfaceC1939807c1 = value.get(interfaceC15989067s)) != null) {
                        map.put(interfaceC15989067s, interfaceC1939807c1);
                    }
                }
            }
        }
        return simpleLiveRoomViewHandler;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.android.livesdkapi.room.state.RoomState LJIJJ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1111
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.framework.base.InteractionRoomControllerManager.LJIJJ():com.bytedance.android.livesdkapi.room.state.RoomState");
    }

    public final void LJIJ(Function1<? super ILiveRoomController, Unit> function1) {
        IExternalFunctionInjector iExternalFunctionInjector = (IExternalFunctionInjector) ServiceManager.getService(IExternalFunctionInjector.class);
        if (iExternalFunctionInjector != null) {
            if (this.c == 0) {
                Object obj = LIZLLL().LIZIZ().get("room_controller_unique_key", (String) 0);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                this.c = ((Number) obj).intValue();
                boolean z = C1560905x6.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("controllerCall mParentFragmentCode = ");
                sb.append(this.c);
                sb.append(", cur = ");
                sb.append(hashCode());
                C1560905x6.LIZJ(StringBuilderCache.release(sb));
            }
            function1.invoke(iExternalFunctionInjector.getLiveRoomController(LIZLLL().LIZJ().getId(), this.c));
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        ILivePlayerClient iLivePlayerClientCurPlayer;
        IRoomEventHub eventHub;
        IGameCpLiveService gameCpLiveService;
        KVData kVData = (KVData) obj;
        if (LIZLLL().LJI) {
            Object gameCpRoomControllerProvider = null;
            if (kVData != null && (key = kVData.getKey()) != null) {
                String str = "";
                switch (key.hashCode()) {
                    case -1911031524:
                        if (!key.equals("data_right_card_loaded")) {
                            return;
                        }
                        C1558205wf c1558205wf = C1558205wf.LIZ;
                        if (c1558205wf.getValue() == null || !c1558205wf.getValue().LIZLLL()) {
                            return;
                        }
                        LJIL();
                        return;
                    case -1836833765:
                        if (!key.equals("cmd_widget_loaded") || !C1536305t8.LIZ(kVData)) {
                            return;
                        }
                        LJIJ(new ALambdaS887S0100000_3(this, 476));
                        if (this.d.LIZ) {
                            if (!LiveEnterRoomControllerUtilKt.getHasEcommerceInjected() && this.d.LIZIZ) {
                                IHostCommerceServiceLive iHostCommerceServiceLive = (IHostCommerceServiceLive) ServiceManager.getService(IHostCommerceServiceLive.class);
                                if (iHostCommerceServiceLive != null) {
                                    boolean zEnableFullLiveCommerce = iHostCommerceServiceLive.enableFullLiveCommerce();
                                    if (LiveFlavorUtils.isDylite && !zEnableFullLiveCommerce) {
                                        iHostCommerceServiceLive.injectMessage();
                                        LiveEnterRoomControllerUtilKt.setHasEcommerceInjected(true);
                                    } else {
                                        iHostCommerceServiceLive.callInjection();
                                        LiveEnterRoomControllerUtilKt.setHasEcommerceInjected(true);
                                    }
                                    z = true;
                                } else {
                                    z = false;
                                }
                                ExternalFunctionInjectorService.Companion.getClass();
                                C1772406q7.LIZ("AbsInteractionFragment");
                            } else {
                                z = false;
                            }
                            if (!LiveEnterRoomControllerUtilKt.getHasLocalLifeInjected() && this.d.LIZJ) {
                                IHostLiveLocalLife iHostLiveLocalLife = (IHostLiveLocalLife) ServiceManager.getService(IHostLiveLocalLife.class);
                                if (LiveFlavorUtils.isDouyin && iHostLiveLocalLife != null) {
                                    iHostLiveLocalLife.initRoomController();
                                    LiveEnterRoomControllerUtilKt.setHasLocalLifeInjected(true);
                                    z = true;
                                }
                            }
                            if (!LiveEnterRoomControllerUtilKt.getHasAdWindmillInjected() && this.d.LIZLLL) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!LiveEnterRoomControllerUtilKt.getHasAdCouponInjected() && this.d.LJ) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            IHostLiveAd iHostLiveAd = (IHostLiveAd) ServiceManager.getService(IHostLiveAd.class);
                            if ((z2 || z3) && iHostLiveAd != null) {
                                if (z3) {
                                    iHostLiveAd.callInjectAdController();
                                    LiveEnterRoomControllerUtilKt.setHasAdCouponInjected(true);
                                    z = true;
                                }
                                if (z2) {
                                    iHostLiveAd.callInjectWindmillController();
                                    LiveEnterRoomControllerUtilKt.setHasAdWindmillInjected(true);
                                    z = true;
                                }
                            }
                            if (!LiveEnterRoomControllerUtilKt.getHasGameCpInjected() && this.d.LJFF) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            IMiddlewareHostGameCP iMiddlewareHostGameCP = (IMiddlewareHostGameCP) ServiceManager.getService(IHostGameCP.class);
                            if (iMiddlewareHostGameCP != null && (gameCpLiveService = iMiddlewareHostGameCP.getGameCpLiveService()) != null) {
                                gameCpRoomControllerProvider = gameCpLiveService.getGameCpRoomControllerProvider();
                            }
                            if (z4 && LJJ() && (gameCpRoomControllerProvider instanceof ILiveRoomControllerProvider)) {
                                ExternalFunctionInjectorService externalFunctionInjectorService = (ExternalFunctionInjectorService) ServiceManager.getService(ExternalFunctionInjectorService.class);
                                if (externalFunctionInjectorService != null) {
                                    externalFunctionInjectorService.injectRoomControllerProvider((ILiveRoomControllerProvider) gameCpRoomControllerProvider);
                                }
                                LiveEnterRoomControllerUtilKt.setHasGameCpInjected(true);
                            } else if (z) {
                            }
                            LJIJ(new ALambdaS887S0100000_3(this, 477));
                            LJIJ(AFLambdaS355S0000000_3.get$arr$(361));
                            LJIJ(AFLambdaS355S0000000_3.get$arr$(362));
                            LJIJ(AFLambdaS355S0000000_3.get$arr$(363));
                            LJIJ(new ALambdaS887S0100000_3(this, 478));
                            LJIJ(new ALambdaS887S0100000_3(this, 479));
                            try {
                                iLivePlayerClientCurPlayer = LivePlatformPlayerManager.curPlayer(LIZLLL().LIZJ().getId(), false);
                            } catch (NullPointerException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.fra1.ba.InteractionRoomControllerManager", "notifyControllerWidgetLoaded", "java/lang/NullPointerException", ProfileManager.VERSION);
                                ALogger.e("AbsInteractionFragment", "npe when get IRoomEventHub : " + e.getStackTrace());
                            }
                            if (iLivePlayerClientCurPlayer != null && (eventHub = iLivePlayerClientCurPlayer.getEventHub()) != null) {
                                LJIJ(new ALambdaS887S0100000_3(eventHub, 480));
                                LJIJ(new ALambdaS887S0100000_3(this, 481));
                                LJIJ(new ALambdaS887S0100000_3(this, 482));
                            } else {
                                throw new NullPointerException("eventHub is null");
                            }
                        }
                        LJIIZILJ();
                        LJIJ(AFLambdaS355S0000000_3.get$arr$(360));
                        return;
                    case -1575056762:
                        if (!key.equals("cmd_p0_widget_loaded")) {
                            return;
                        }
                        LJIJ(AFLambdaS355S0000000_3.get$arr$(355));
                        return;
                    case -435307162:
                        if (!key.equals("cmd_specific_behavior_un_loaded")) {
                            return;
                        }
                        ToolbarBehaviorData toolbarBehaviorData = (ToolbarBehaviorData) kVData.getData(null);
                        LJIIZILJ();
                        LJIJ(new ALambdaS887S0100000_3(toolbarBehaviorData, 475));
                        return;
                    case 373304631:
                        if (!key.equals("cmd_specific_view_loaded")) {
                            return;
                        }
                        String str2 = (String) kVData.getData("");
                        if (str2 != null) {
                            str = str2;
                        }
                        LJIIZILJ();
                        LJIJ(new ALambdaS54S1000000_3(str, 2));
                        return;
                    case 428857016:
                        if (!key.equals("cmd_specific_widget_loaded")) {
                            return;
                        }
                        String str3 = (String) kVData.getData("");
                        if (str3 != null) {
                            str = str3;
                        }
                        LJIIZILJ();
                        LJIJ(new ALambdaS54S1000000_3(str, 3));
                        return;
                    case 1186479618:
                        if (!key.equals("cmd_new_toolbar_double_check")) {
                            return;
                        }
                        ALogger.i("NewToolbarLog", "CMD_NEW_TOOLBAR_DOUBLE_CHECK");
                        if (!Intrinsics.areEqual(LIZLLL().LIZIZ().get("cmd_new_toolbar_double_check", ""), "commerce")) {
                            return;
                        }
                        LJIIZILJ();
                        return;
                    case 1995521258:
                        if (!key.equals("cmd_specific_behavior_loaded")) {
                            return;
                        }
                        ToolbarBehaviorData toolbarBehaviorData2 = (ToolbarBehaviorData) kVData.getData(null);
                        LJIIZILJ();
                        LJIJ(new ALambdaS887S0100000_3(toolbarBehaviorData2, 474));
                        return;
                    default:
                        return;
                }
            }
        }
    }

    @Override // X.AbstractC1569505yU
    public final void LJIILL(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
