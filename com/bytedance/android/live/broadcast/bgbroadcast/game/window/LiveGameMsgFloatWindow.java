package com.bytedance.android.live.broadcast.bgbroadcast.game.window;

import X.AbstractC1443570nYm;
import X.C04YG;
import X.C1451120nkx;
import X.C1451130nky;
import X.C1452330nmu;
import X.C1452480nn9;
import X.C1452490nnA;
import X.C1452530nnE;
import X.C1452540nnF;
import X.C1452550nnG;
import X.C1454530nqS;
import X.C1456350ntO;
import X.C1457120nud;
import X.C1457430nv8;
import X.C1458730nxE;
import X.C1621630sBy;
import X.C289910BHu;
import X.C934340aJR;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1452000nmN;
import X.InterfaceC1452640nnP;
import X.InterfaceC1452690nnU;
import X.InterfaceC1456300ntJ;
import X.InterfaceC1457480nvD;
import X.RunnableC1452390nn0;
import Y.AActionS591S0100000_30;
import Y.AConsumerS117S0100000_30;
import android.app.Activity;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.monitor.game.FloatWindowTrace;
import com.bytedance.android.live.broadcast.bgbroadcast.game.Command;
import com.bytedance.android.live.broadcast.bgbroadcast.game.headset.HeadsetController;
import com.bytedance.android.live.broadcast.bgbroadcast.game.projection.GameLiveErrorInterceptor;
import com.bytedance.android.live.broadcast.bgbroadcast.game.projection.Source;
import com.bytedance.android.live.broadcast.bgbroadcast.game.volume.VolumeController;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.LiveGameMsgFloatWindow;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.model.AnchorGamePromoteApi;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.model.AnchorPromotionGamesData;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveAnchorOpenPerfMonitorDialogEvent;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdk.floatwindow.DummyViewStateListener;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindow;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindowManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.gamecp.AnchorFloatBallGamePromoteNoticeData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.livetrace.ILiveGameTraceMonitor;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS131S0101000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveGameMsgFloatWindow extends C1452490nnA implements InterfaceC1452640nnP, Observer<KVData> {
    public final Activity a;
    public final InterfaceC1452000nmN b;
    public final C1452540nnF c;
    public final HeadsetController d;
    public final VolumeController e;
    public final GameLiveErrorInterceptor f;
    public CompositeDisposable g;
    public final DataCenter h;
    public C1457430nv8 i;
    public LiveFloatWindow j;
    public int k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f5590m;
    public final CompositeDisposable n;
    public AnchorFloatBallGamePromoteNoticeData o;
    public Disposable p;
    public int q;
    public final long r;
    public final long s;

    /* renamed from: t, reason: collision with root package name */
    public final int f5591t;
    public boolean u;
    public boolean v;
    public boolean w;
    public Disposable x;
    public RunnableC1452390nn0 y;

    @Override // X.InterfaceC1452640nnP
    public final LiveFloatWindow LJIIJ() {
        return this.j;
    }

    @Override // X.InterfaceC1452640nnP
    public final boolean LJI() {
        return LJIL();
    }

    @Override // X.InterfaceC1452640nnP
    public final void dismiss() {
        LiveFloatWindow liveFloatWindow = this.j;
        if (liveFloatWindow != null) {
            liveFloatWindow.dismiss();
        }
    }

    @Override // X.InterfaceC1452640nnP
    public final void hide() {
        LiveFloatWindow liveFloatWindow = this.j;
        if (liveFloatWindow != null) {
            liveFloatWindow.hide();
        }
    }

    @Override // X.InterfaceC1452640nnP
    public final void onRegister() {
        C1452540nnF c1452540nnF = this.c;
        if (c1452540nnF != null) {
            c1452540nnF.LIZ(this);
        }
    }

    @Override // X.InterfaceC1452640nnP
    public final void show() {
        LiveFloatWindow liveFloatWindow = this.j;
        if (liveFloatWindow != null) {
            liveFloatWindow.show();
        }
    }

    public static boolean LJIJ() {
        return !Intrinsics.areEqual(LivePluginProperties.LIVE_GAME_MSG_ENABLED.LIZ(), Boolean.TRUE);
    }

    @Override // X.InterfaceC1452640nnP
    public final int getWidth() {
        C1457430nv8 c1457430nv8 = this.i;
        if (c1457430nv8 != null) {
            return c1457430nv8.getWidth();
        }
        return 0;
    }

    @Override // X.InterfaceC1452640nnP
    public final boolean isShowing() {
        LiveFloatWindow liveFloatWindow = this.j;
        if (liveFloatWindow != null) {
            return liveFloatWindow.isShowing();
        }
        return false;
    }

    public final void LJIIZILJ() {
        Activity activity;
        Object obj = this.b;
        if (obj != null && (activity = ((Fragment) obj).getActivity()) != null) {
            C1454530nqS.LIZ(activity, new ALambdaS861S0100000_30(this, 100));
        }
    }

    public final boolean LJIL() {
        C1457430nv8 c1457430nv8;
        if (Intrinsics.areEqual(LivePluginProperties.LIVE_GAME_MSG_ENABLED.LIZ(), Boolean.TRUE) || ((c1457430nv8 = this.i) != null && c1457430nv8.x != 0)) {
            return true;
        }
        return false;
    }

    @Override // X.C1452490nnA, X.InterfaceC1452630nnO
    public final void onInit() {
        C1452540nnF c1452540nnF = this.c;
        if (c1452540nnF != null) {
            LiveFloatWindow liveFloatWindow = this.j;
            int iLJI = c1452540nnF.LJI();
            this.c.getClass();
            c1452540nnF.LIZJ(liveFloatWindow, iLJI);
        }
        LJIJJ(false);
    }

    public final boolean LJIJJLI() {
        if (!this.a.isFinishing() && !this.a.isDestroyed()) {
            Object obj = this.b;
            if ((obj instanceof Fragment) && !((Fragment) obj).isDetached()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJJII() {
        Disposable disposable = this.x;
        if (disposable != null) {
            disposable.dispose();
        }
        this.x = Observable.timer(5000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 99), 58), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(32), 58));
    }

    @Override // X.C1452490nnA, X.InterfaceC1452630nnO
    public final void onDestroyed() {
        if (!this.f5590m.isDisposed()) {
            this.f5590m.dispose();
        }
        if (!this.n.isDisposed()) {
            this.n.dispose();
        }
        this.g.dispose();
        Disposable disposable = this.p;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void LJIJJ(boolean z) {
        LiveFloatWindow liveFloatWindow = this.j;
        if (liveFloatWindow != null) {
            liveFloatWindow.hide();
        }
        if (z) {
            PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_GAME_MSG_STATE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, 1);
        }
    }

    public final void LJJ(int i) {
        String str;
        String gameId;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C934340aJR.LIZJ(MapsKt__MapsKt.mapOf(TuplesKt.to("current_page", "gamelive_recording"), TuplesKt.to("current_module", C934340aJR.LIZIZ("game_card")))));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        String str2 = "promote";
        if (i == 0) {
            str = "promote";
        } else {
            str = "introduce";
        }
        AnchorFloatBallGamePromoteNoticeData anchorFloatBallGamePromoteNoticeData = this.o;
        String gameId2 = null;
        if (anchorFloatBallGamePromoteNoticeData != null) {
            gameId = anchorFloatBallGamePromoteNoticeData.getGameId();
        } else {
            gameId = null;
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("game_id", String.valueOf(gameId)));
        if (i != 0) {
            str2 = "introduce";
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C934340aJR.LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(PushMessageHelper.MESSAGE_TYPE, str2))));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
        C934340aJR.LIZLLL(false, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, mapMapOf, 32);
        if (i == 0) {
            AnchorFloatBallGamePromoteNoticeData anchorFloatBallGamePromoteNoticeData2 = this.o;
            if (anchorFloatBallGamePromoteNoticeData2 != null) {
                gameId2 = anchorFloatBallGamePromoteNoticeData2.getGameId();
            }
            LJIJI("promote_click", String.valueOf(gameId2));
        }
    }

    public final void LJJI(int i) {
        String gameId;
        Object obj;
        String str;
        String gameId2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C934340aJR.LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("current_page", "gamelive_recording"))));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        AnchorFloatBallGamePromoteNoticeData anchorFloatBallGamePromoteNoticeData = this.o;
        String gameId3 = null;
        if (anchorFloatBallGamePromoteNoticeData != null) {
            gameId = anchorFloatBallGamePromoteNoticeData.getGameId();
        } else {
            gameId = null;
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("game_id", String.valueOf(gameId)));
        String str2 = "promote";
        if (i == 0) {
            obj = "promote";
        } else {
            obj = "introduce";
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C934340aJR.LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(PushMessageHelper.MESSAGE_TYPE, obj))));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
        C934340aJR.LIZLLL(true, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "game_card", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, mapMapOf, 32);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C934340aJR.LIZJ(MapsKt__MapsKt.mapOf(TuplesKt.to("current_page", "gamelive_recording"), TuplesKt.to("current_module", C934340aJR.LIZIZ("game_card")))));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, "toString(...)");
        if (i == 0) {
            str = "promote";
        } else {
            str = "introduce";
        }
        AnchorFloatBallGamePromoteNoticeData anchorFloatBallGamePromoteNoticeData2 = this.o;
        if (anchorFloatBallGamePromoteNoticeData2 != null) {
            gameId2 = anchorFloatBallGamePromoteNoticeData2.getGameId();
        } else {
            gameId2 = null;
        }
        Map mapMapOf2 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("game_id", String.valueOf(gameId2)));
        if (i != 0) {
            str2 = "introduce";
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C934340aJR.LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(PushMessageHelper.MESSAGE_TYPE, str2))));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4, "toString(...)");
        C934340aJR.LIZLLL(true, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4, mapMapOf2, 32);
        if (i == 0) {
            AnchorFloatBallGamePromoteNoticeData anchorFloatBallGamePromoteNoticeData3 = this.o;
            if (anchorFloatBallGamePromoteNoticeData3 != null) {
                gameId3 = anchorFloatBallGamePromoteNoticeData3.getGameId();
            }
            LJIJI("show_promote_tip", String.valueOf(gameId3));
        }
    }

    public final void LJJIFFI(Integer num) {
        boolean z;
        boolean z2;
        boolean z3;
        C1452540nnF c1452540nnF;
        C1457430nv8 c1457430nv8;
        InterfaceC1452690nnU interfaceC1452690nnU;
        InterfaceC1452690nnU interfaceC1452690nnU2;
        LinkedHashMap<String, InterfaceC1452640nnP> linkedHashMap;
        InterfaceC1452640nnP interfaceC1452640nnP;
        if (num != null && num.intValue() == 4) {
            z = true;
        } else {
            z = false;
        }
        if (!LJIL() && !z) {
            return;
        }
        C1452540nnF c1452540nnF2 = this.c;
        if (c1452540nnF2 != null && (linkedHashMap = c1452540nnF2.LJI) != null && (interfaceC1452640nnP = linkedHashMap.get("link_mic_view")) != null && interfaceC1452640nnP.isShowing()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (!z) {
                InterfaceC1452640nnP interfaceC1452640nnP2 = this.c.LJI.get("link_mic_view");
                if ((interfaceC1452640nnP2 instanceof InterfaceC1452690nnU) && (interfaceC1452690nnU2 = (InterfaceC1452690nnU) interfaceC1452640nnP2) != null) {
                    interfaceC1452690nnU2.LIZJ();
                    return;
                }
                return;
            }
            InterfaceC1452640nnP interfaceC1452640nnP3 = this.c.LJI.get("link_mic_view");
            if ((interfaceC1452640nnP3 instanceof InterfaceC1452690nnU) && (interfaceC1452690nnU = (InterfaceC1452690nnU) interfaceC1452640nnP3) != null) {
                interfaceC1452690nnU.LJIIIZ();
            }
        }
        if (num != null && (c1457430nv8 = this.i) != null) {
            c1457430nv8.setState(num.intValue());
        }
        LiveFloatWindow liveFloatWindow = this.j;
        if (liveFloatWindow != null && !liveFloatWindow.isShowing()) {
            LiveFloatWindow liveFloatWindow2 = this.j;
            if (liveFloatWindow2 != null) {
                liveFloatWindow2.show();
            }
            C1452540nnF c1452540nnF3 = this.c;
            if (c1452540nnF3 != null) {
                LiveFloatWindow liveFloatWindow3 = this.j;
                int iLJI = c1452540nnF3.LJI();
                this.c.getClass();
                c1452540nnF3.LIZJ(liveFloatWindow3, iLJI);
            }
            PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_GAME_MSG_STATE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, 0);
            LiveFloatWindow liveFloatWindow4 = this.j;
            if (liveFloatWindow4 != null && (c1452540nnF = this.c) != null) {
                c1452540nnF.LJFF(liveFloatWindow4);
            }
        }
        if (num != null && num.intValue() == 1) {
            C1457430nv8 c1457430nv82 = this.i;
            if (c1457430nv82 != null && c1457430nv82.getPageIndex() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                C1456350ntO.LJIIIZ("open", "msg_page");
            }
            C1457430nv8 c1457430nv83 = this.i;
            if (c1457430nv83 != null && c1457430nv83.getPageIndex() == 1) {
                C1456350ntO.LJIIIZ("open", "gift_page");
                return;
            }
            return;
        }
        C1456350ntO.LJIIIZ("default", null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String str;
        C1457430nv8 c1457430nv8;
        DataCenter dataCenter;
        Long l;
        DataCenter dataCenter2;
        InterfaceC1456300ntJ interfaceC1456300ntJ;
        C1457430nv8 c1457430nv82;
        Boolean bool;
        KVData kVData = (KVData) obj;
        if (LJIJJLI() && kVData != null && kVData.getData() != null && this.h != null) {
            String key = kVData.getKey();
            switch (key.hashCode()) {
                case -2096325914:
                    if (key.equals("data_live_anchor_game_play_together_window_status") && (bool = (Boolean) kVData.getData()) != null) {
                        boolean zBooleanValue = bool.booleanValue();
                        C1457430nv8 c1457430nv83 = this.i;
                        if (c1457430nv83 != null) {
                            c1457430nv83.setPlayTogetherContainerVisible(zBooleanValue);
                            break;
                        }
                    }
                    break;
                case -1559753544:
                    if (key.equals("text_msg_widget_ready") && (dataCenter2 = this.h) != null && (interfaceC1456300ntJ = (InterfaceC1456300ntJ) dataCenter2.get("data_room_text_message_presenter", (String) null)) != null && (c1457430nv82 = this.i) != null) {
                        if (c1457430nv82.y) {
                            ALogger.e("LiveGameMsgView", "bindTextPresenter already binded");
                            break;
                        } else {
                            PublishSubject publishSubjectLJFF = interfaceC1456300ntJ.LJFF();
                            if (publishSubjectLJFF == null) {
                                ALogger.e("LiveGameMsgView", "bindTextPresenter observeFloatWindowMsgList return null");
                                break;
                            } else {
                                c1457430nv82.y = true;
                                c1457430nv82.j.add(publishSubjectLJFF.observeOn(AndroidSchedulers.mainThread()).subscribe(new C1457120nud(c1457430nv82), RxUtil.LIZIZ));
                                break;
                            }
                        }
                    }
                    break;
                case 1247726949:
                    if (key.equals("data_current_room_ticket_count") && (dataCenter = this.h) != null && (l = (Long) dataCenter.get("data_current_room_ticket_count")) != null) {
                        long jLongValue = l.longValue();
                        C1457430nv8 c1457430nv84 = this.i;
                        if (c1457430nv84 != null) {
                            c1457430nv84.setTicketCount(jLongValue);
                            break;
                        }
                    }
                    break;
                case 1465899981:
                    if (key.equals("data_live_anchor_game_play_together_status") && (str = (String) kVData.getData()) != null && (c1457430nv8 = this.i) != null) {
                        c1457430nv8.setPlayTogetherStr(str);
                        break;
                    }
                    break;
            }
        }
    }

    @Override // X.C1452490nnA, X.InterfaceC1452630nnO
    public final void LIZIZ(Command cmd) {
        C1457430nv8 c1457430nv8;
        String str;
        String str2;
        String str3;
        LinkedHashMap<String, InterfaceC1452640nnP> linkedHashMap;
        InterfaceC1452640nnP interfaceC1452640nnP;
        String str4;
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        super.LIZIZ(cmd);
        String str5 = null;
        switch (C1452330nmu.LIZ[cmd.ordinal()]) {
            case 1:
                C1452550nnG currentState = cmd.getCurrentState();
                if (currentState != null) {
                    str4 = currentState.LIZ;
                } else {
                    str4 = null;
                }
                if (Intrinsics.areEqual(str4, "floatingState")) {
                    LiveFloatWindow liveFloatWindow = this.j;
                    if (liveFloatWindow != null && liveFloatWindow.isShowing() && LJIJ()) {
                        LJJIFFI(4);
                        break;
                    }
                } else if (Intrinsics.areEqual(str4, "snappedState")) {
                    Disposable disposable = this.x;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    if (LJIJ()) {
                        LJJIFFI(4);
                    } else {
                        LJJIFFI(null);
                    }
                    this.w = true;
                    break;
                }
                break;
            case 2:
                C1452550nnG currentState2 = cmd.getCurrentState();
                if (currentState2 != null) {
                    str5 = currentState2.LIZ;
                }
                if (Intrinsics.areEqual(str5, "floatingState")) {
                    C1457430nv8 c1457430nv82 = this.i;
                    if (c1457430nv82 != null && c1457430nv82.getState() == 4) {
                        LJIJJ(false);
                        break;
                    }
                } else if (Intrinsics.areEqual(str5, "snappedState")) {
                    LJIJJ(false);
                    this.w = false;
                    break;
                }
                break;
            case 3:
                C1452550nnG currentState3 = cmd.getCurrentState();
                if (currentState3 != null) {
                    str5 = currentState3.LIZ;
                }
                if (Intrinsics.areEqual(str5, "floatingState")) {
                    PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GAME_MSG_ENABLED;
                    Boolean bool = Boolean.TRUE;
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, bool);
                    C1457430nv8 c1457430nv83 = this.i;
                    if (c1457430nv83 != null) {
                        c1457430nv83.setState(2);
                        break;
                    }
                }
                break;
            case 4:
                C1452550nnG currentState4 = cmd.getCurrentState();
                if (currentState4 != null) {
                    str5 = currentState4.LIZ;
                }
                if (Intrinsics.areEqual(str5, "floatingState")) {
                    PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_GAME_MSG_ENABLED;
                    Boolean bool2 = Boolean.FALSE;
                    pluginProperty2.getClass();
                    C289910BHu.LJ(pluginProperty2, bool2);
                    C1457430nv8 c1457430nv84 = this.i;
                    if (c1457430nv84 != null) {
                        c1457430nv84.setState(4);
                        break;
                    }
                }
                break;
            case 5:
                C1452550nnG currentState5 = cmd.getCurrentState();
                if (currentState5 != null) {
                    str3 = currentState5.LIZ;
                } else {
                    str3 = null;
                }
                if (Intrinsics.areEqual(str3, "floatingState")) {
                    C1452540nnF c1452540nnF = this.c;
                    if ((c1452540nnF == null || (linkedHashMap = c1452540nnF.LJI) == null || (interfaceC1452640nnP = linkedHashMap.get("control_view")) == null || !interfaceC1452640nnP.isShowing()) && LJIL()) {
                        LJJIFFI(null);
                        break;
                    } else {
                        LJIJJ(true);
                        C1452540nnF c1452540nnF2 = this.c;
                        if (c1452540nnF2 != null) {
                            c1452540nnF2.LJFF(null);
                            break;
                        }
                    }
                }
                break;
            case 6:
                C1452550nnG currentState6 = cmd.getCurrentState();
                if (currentState6 != null) {
                    str2 = currentState6.LIZ;
                } else {
                    str2 = null;
                }
                if (Intrinsics.areEqual(str2, "floatingState") && LJIL()) {
                    LJJIFFI(null);
                    break;
                }
                break;
            case 7:
                C1452550nnG currentState7 = cmd.getCurrentState();
                if (currentState7 != null) {
                    str = currentState7.LIZ;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, "snappedState")) {
                    Disposable disposable2 = this.x;
                    if (disposable2 != null) {
                        disposable2.dispose();
                    }
                    LJJIFFI(null);
                    if (!this.w) {
                        LJJII();
                        break;
                    }
                }
                break;
            case 8:
                C1452550nnG currentState8 = cmd.getCurrentState();
                if (currentState8 != null) {
                    str5 = currentState8.LIZ;
                }
                if (Intrinsics.areEqual(str5, "snappedState") && (c1457430nv8 = this.i) != null && c1457430nv8.x == 0) {
                    LJIJJ(false);
                    break;
                }
                break;
            case 9:
                if (isShowing()) {
                    LJIJJ(false);
                    break;
                }
                break;
        }
    }

    @Override // X.C1452490nnA, X.InterfaceC1452630nnO
    public final void LJIILIIL(C1452550nnG currentState, C1452550nnG newState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        super.LJIILIIL(currentState, newState);
        if (Intrinsics.areEqual(currentState.LIZ, "snappedState")) {
            this.y = new RunnableC1452390nn0(this);
        }
    }

    public final void LJJIII(int i, long j) {
        Disposable disposable = this.p;
        if (disposable != null) {
            disposable.dispose();
        }
        this.p = Observable.timer(j, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS131S0101000_30(i, this, 0), 58), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(33), 58));
    }

    public final void LJIJI(String str, String str2) {
        ILiveGameTraceMonitor gameTraceMonitor;
        InterfaceC1162204Zt<Room> room;
        Room value;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (gameTraceMonitor = liveService.getGameTraceMonitor()) != null) {
            Long lValueOf = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                lValueOf = Long.valueOf(value.getId());
            }
            gameTraceMonitor.reportTraceEvent("live_promote", "promote_in_live", str, null, String.valueOf(lValueOf), null, C934340aJR.LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("promote_status", "0"))), null, C934340aJR.LIZJ(MapsKt__MapsKt.mapOf(TuplesKt.to("game_id", str2), TuplesKt.to("location", "game_card"))));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.C1452490nnA, X.InterfaceC1452630nnO
    public final void LJIILJJIL(C1452550nnG oldState, C1452550nnG currentState) {
        boolean z;
        long j;
        LiveFloatWindow liveFloatWindow;
        C1457430nv8 c1457430nv8;
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        super.LJIILJJIL(oldState, currentState);
        String str = currentState.LIZ;
        this.l = str;
        switch (str.hashCode()) {
            case -1611014101:
                if (str.equals("floatingState")) {
                    RunnableC1452390nn0 runnableC1452390nn0 = this.y;
                    if (runnableC1452390nn0 != null) {
                        runnableC1452390nn0.run();
                    }
                    this.y = null;
                    String str2 = oldState.LIZ;
                    int iHashCode = str2.hashCode();
                    if (iHashCode != -854904569) {
                        if (iHashCode != -576980340) {
                            if (iHashCode == -19206014 && str2.equals("draggingState")) {
                                C1452540nnF c1452540nnF = this.c;
                                if (c1452540nnF != null) {
                                    j = c1452540nnF.LJIIL;
                                } else {
                                    j = 0;
                                }
                                if (currentState.LIZIZ == Command.CMD_CLICK_FLOAT_BALL && SystemClock.uptimeMillis() - j < 200) {
                                    if (LJIL()) {
                                        LJJIFFI(Integer.valueOf(this.k));
                                    }
                                    currentState.LIZIZ = null;
                                    break;
                                }
                            }
                        } else if (str2.equals("snappedState") && LJIL()) {
                            LJJIFFI(Integer.valueOf(this.k));
                            break;
                        }
                    } else if (str2.equals("hiddenState")) {
                        Boolean boolLIZ = LivePluginProperties.LIVE_GAME_MSG_ENABLED.LIZ();
                        Integer numLIZ = LivePluginProperties.LIVE_GAME_MSG_STATE.LIZ();
                        if (numLIZ != null && numLIZ.intValue() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (boolLIZ.booleanValue() && z) {
                            LJJIFFI(2);
                        } else {
                            LJIJJ(false);
                        }
                        if (!C1451130nky.LIZ) {
                            C1451130nky.LIZ = true;
                            C1451130nky.LIZ("ttlive_anchor_screenshot_float_show_all", true);
                        } else {
                            C1451130nky.LIZ = true;
                        }
                        if (!C1451120nkx.LIZIZ) {
                            C1451120nkx.LIZIZ = true;
                            C1451120nkx.LIZ("ttlive_anchor_gamelive_float_show_all", true);
                        } else {
                            C1451120nkx.LIZIZ = true;
                        }
                        FloatWindowTrace.LJII(0, "game_float_window_show_float_window", "");
                        break;
                    }
                }
                break;
            case -1325719369:
                if (str.equals("destroyState") && (liveFloatWindow = this.j) != null) {
                    liveFloatWindow.dismiss();
                    break;
                }
                break;
            case -854904569:
                if (str.equals("hiddenState")) {
                    LJIJJ(false);
                    break;
                }
                break;
            case -576980340:
                if (str.equals("snappedState") && (c1457430nv8 = this.i) != null) {
                    if (!LJIJ()) {
                        c1457430nv8.setState(3);
                    }
                    if (c1457430nv8.x == 0) {
                        if (LivePluginProperties.LIVE_GAME_MSG_FIRST_SNAPPED.LIZ().booleanValue() && LJIL()) {
                            LiveFloatWindow liveFloatWindow2 = this.j;
                            if (liveFloatWindow2 != null) {
                                liveFloatWindow2.show();
                            }
                            LJJII();
                            break;
                        } else {
                            LJIJJ(false);
                            break;
                        }
                    }
                }
                break;
            case -268756639:
                if (str.equals("initState")) {
                    C1452540nnF c1452540nnF2 = this.c;
                    if (c1452540nnF2 != null) {
                        LiveFloatWindow liveFloatWindow3 = this.j;
                        int iLJI = c1452540nnF2.LJI();
                        this.c.getClass();
                        c1452540nnF2.LIZJ(liveFloatWindow3, iLJI);
                    }
                    LJIJJ(false);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0nmp] */
    public LiveGameMsgFloatWindow(final FragmentActivity context, InterfaceC1452000nmN mFragment, final C1452540nnF c1452540nnF, HeadsetController headsetController, VolumeController volumeController, GameLiveErrorInterceptor gameLiveErrorInterceptor) {
        InterfaceC1162204Zt interfaceC1162204Zt;
        InterfaceC1162704Zy<AnchorFloatBallGamePromoteNoticeData> interfaceC1162704ZyVn1;
        Observable<AbstractC1443570nYm<AnchorFloatBallGamePromoteNoticeData>> observableOnValueChanged;
        Disposable disposableSubscribe;
        Observable observableOnValueChanged2;
        Disposable disposableSubscribe2;
        C1452480nn9 c1452480nn9;
        C1452480nn9 c1452480nn92;
        Long l;
        InterfaceC1456300ntJ interfaceC1456300ntJ;
        C1457430nv8 c1457430nv8;
        boolean zBooleanValue;
        String str;
        Boolean bool;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        this.a = context;
        this.b = mFragment;
        this.c = c1452540nnF;
        this.d = headsetController;
        this.e = volumeController;
        this.f = gameLiveErrorInterceptor;
        this.g = new CompositeDisposable();
        this.k = 2;
        this.l = "initState";
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.f5590m = compositeDisposable;
        CompositeDisposable compositeDisposable2 = new CompositeDisposable();
        this.n = compositeDisposable2;
        C1452530nnE c1452530nnE = C1452530nnE.LIZ;
        this.r = c1452530nnE.getValue().LIZJ();
        this.s = c1452530nnE.getValue().LIZ();
        this.f5591t = c1452530nnE.getValue().LIZLLL();
        this.i = new C1457430nv8(context, new InterfaceC1457480nvD() { // from class: X.0nmp
            @Override // X.InterfaceC1457480nvD
            public final void LIZLLL() {
                C1452540nnF c1452540nnF2;
                LiveGameMsgFloatWindow liveGameMsgFloatWindow = this.LIZ;
                if (TextUtils.equals(liveGameMsgFloatWindow.l, "floatingState") && liveGameMsgFloatWindow.LJIL() && liveGameMsgFloatWindow.isShowing() && (c1452540nnF2 = liveGameMsgFloatWindow.c) != null) {
                    c1452540nnF2.LJFF(liveGameMsgFloatWindow.j);
                }
            }

            @Override // X.InterfaceC1457480nvD
            public final void LIZ(boolean z) {
                Command command;
                if (z) {
                    command = Command.CMD_NEW_REMIND_MSG;
                } else {
                    command = Command.CMD_NEW_COMMON_MSG;
                }
                C1452540nnF c1452540nnF2 = c1452540nnF;
                if (c1452540nnF2 != null) {
                    c1452540nnF2.LJIIJ(command);
                }
            }

            @Override // X.InterfaceC1457480nvD
            public final void LIZJ(int i) {
                C1452540nnF c1452540nnF2;
                LiveGameMsgFloatWindow liveGameMsgFloatWindow = this.LIZ;
                liveGameMsgFloatWindow.k = i;
                if (i == 1 && (c1452540nnF2 = liveGameMsgFloatWindow.c) != null) {
                    c1452540nnF2.LJFF(liveGameMsgFloatWindow.j);
                }
            }

            @Override // X.InterfaceC1457480nvD
            public final void LIZIZ(int i) {
                RoomCenterDialog roomCenterDialog;
                GameLiveErrorInterceptor gameLiveErrorInterceptor2;
                Long lValueOf;
                Observable<C941030aUE<AnchorPromotionGamesData>> observableObserveOn;
                Observable<C941030aUE<AnchorPromotionGamesData>> observableDoFinally;
                Disposable disposableSubscribe3;
                InterfaceC1162204Zt<Room> room;
                Room value;
                String gameId;
                Long lValueOf2;
                Disposable disposableSubscribe4;
                InterfaceC1162204Zt<Room> room2;
                Room value2;
                String ownerUserIdString;
                Long lValueOf3;
                InterfaceC1162204Zt<Room> room3;
                Room value3;
                InterfaceC1162204Zt<Room> room4;
                Room value4;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("oldFlowWindowClick:");
                sb.append(i);
                ALogger.d("AnchorVolumnOptiTAG", StringBuilderCache.release(sb));
                if (i == 1001) {
                    HeadsetController headsetController2 = this.LIZ.d;
                    if (headsetController2 != null) {
                        RoomCenterDialog roomCenterDialog2 = headsetController2.LJFF;
                        if (roomCenterDialog2 != null) {
                            roomCenterDialog2.dismiss();
                        }
                        headsetController2.LIZJ.al1(6);
                    }
                } else if (i == 1002) {
                    VolumeController volumeController2 = this.LIZ.e;
                    if (volumeController2 != null) {
                        RoomCenterDialog roomCenterDialog3 = volumeController2.LIZLLL;
                        if (roomCenterDialog3 != null) {
                            roomCenterDialog3.dismiss();
                        }
                        volumeController2.LIZJ.al1(7);
                    }
                } else if (i == 4 && (roomCenterDialog = ((C1450730nkK) this.LIZ.b).R) != null) {
                    roomCenterDialog.dismiss();
                }
                if (C1452080nmV.LIZ.getValue().booleanValue()) {
                    if (i == 1000) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(i);
                        sb2.append("-back");
                        ALogger.d("AnchorVolumnOptiTAG", StringBuilderCache.release(sb2));
                        this.LIZ.LJIIZILJ();
                    } else if (i == 1009) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(i);
                        sb3.append("-back");
                        ALogger.d("AnchorVolumnOptiTAG", StringBuilderCache.release(sb3));
                        this.LIZ.LJIIZILJ();
                        RxBus.LIZJ().LIZ(new LiveAnchorOpenPerfMonitorDialogEvent());
                    }
                }
                String gameId2 = null;
                Long lValueOf4 = null;
                if (i == 1010) {
                    this.LIZ.getClass();
                    HashMap map = new HashMap();
                    C04YG c04yg = RoomContext.R9;
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
                    if (roomContextLIZLLL != null && (room4 = roomContextLIZLLL.getRoom()) != null && (value4 = room4.getValue()) != null) {
                        ownerUserIdString = value4.getOwnerUserIdString();
                    } else {
                        ownerUserIdString = null;
                    }
                    map.put("anchor_id", String.valueOf(ownerUserIdString));
                    RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                    if (roomContextLIZLLL2 != null && (room3 = roomContextLIZLLL2.getRoom()) != null && (value3 = room3.getValue()) != null) {
                        lValueOf3 = Long.valueOf(value3.getId());
                    } else {
                        lValueOf3 = null;
                    }
                    map.put("room_id", String.valueOf(lValueOf3));
                    map.put("info_content", "reminder_restart");
                    C2359291HGy.LIZLLL().sendLog("livesdk_reminder_click", map, new Object[0]);
                    C0CF8.LJJIFFI("livesdk_reminder_click", map);
                    this.LIZ.LJIIZILJ();
                    C1447710nfS.LJII(context);
                } else if (i == 1006 && (gameLiveErrorInterceptor2 = this.LIZ.f) != null) {
                    gameLiveErrorInterceptor2.LJFF(Source.OUT);
                }
                if (i == 1007) {
                    LiveGameMsgFloatWindow liveGameMsgFloatWindow = this.LIZ;
                    Disposable disposable = liveGameMsgFloatWindow.p;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    AnchorGamePromoteApi anchorGamePromoteApi = (AnchorGamePromoteApi) LiveBroadcastBaseClient.LIZ(AnchorGamePromoteApi.class);
                    AnchorFloatBallGamePromoteNoticeData anchorFloatBallGamePromoteNoticeData = liveGameMsgFloatWindow.o;
                    if (anchorFloatBallGamePromoteNoticeData != null) {
                        gameId = anchorFloatBallGamePromoteNoticeData.getGameId();
                    } else {
                        gameId = null;
                    }
                    RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                    if (roomContextLIZLLL3 != null && (room2 = roomContextLIZLLL3.getRoom()) != null && (value2 = room2.getValue()) != null) {
                        lValueOf2 = Long.valueOf(value2.getId());
                    } else {
                        lValueOf2 = null;
                    }
                    String strValueOf = String.valueOf(lValueOf2);
                    AnchorFloatBallGamePromoteNoticeData anchorFloatBallGamePromoteNoticeData2 = liveGameMsgFloatWindow.o;
                    if (anchorFloatBallGamePromoteNoticeData2 != null) {
                        lValueOf4 = Long.valueOf(anchorFloatBallGamePromoteNoticeData2.getBizMode());
                    }
                    Observable<C12M5<Object>> observableObserveOn2 = anchorGamePromoteApi.startGamePromote(gameId, strValueOf, 6, 0L, lValueOf4).observeOn(AndroidSchedulers.mainThread());
                    if (observableObserveOn2 != null && (disposableSubscribe4 = observableObserveOn2.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(liveGameMsgFloatWindow, 98), 58), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(31), 58))) != null) {
                        RxUtilKt.LIZIZ(disposableSubscribe4, liveGameMsgFloatWindow.n);
                    }
                    this.LIZ.LJJ(0);
                    if (Intrinsics.areEqual(this.LIZ.l, "snappedState")) {
                        return;
                    }
                } else if (i == 1008) {
                    LiveGameMsgFloatWindow liveGameMsgFloatWindow2 = this.LIZ;
                    if (!liveGameMsgFloatWindow2.v && !liveGameMsgFloatWindow2.u) {
                        liveGameMsgFloatWindow2.v = true;
                        Disposable disposable2 = liveGameMsgFloatWindow2.p;
                        if (disposable2 != null) {
                            disposable2.dispose();
                        }
                        AnchorGamePromoteApi anchorGamePromoteApi2 = (AnchorGamePromoteApi) LiveBroadcastBaseClient.LIZ(AnchorGamePromoteApi.class);
                        RoomContext roomContextLIZLLL4 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                        if (roomContextLIZLLL4 != null && (room = roomContextLIZLLL4.getRoom()) != null && (value = room.getValue()) != null) {
                            lValueOf = Long.valueOf(value.getId());
                        } else {
                            lValueOf = null;
                        }
                        String strValueOf2 = String.valueOf(lValueOf);
                        AnchorFloatBallGamePromoteNoticeData anchorFloatBallGamePromoteNoticeData3 = liveGameMsgFloatWindow2.o;
                        if (anchorFloatBallGamePromoteNoticeData3 != null) {
                            gameId2 = anchorFloatBallGamePromoteNoticeData3.getGameId();
                        }
                        Observable<C941030aUE<AnchorPromotionGamesData>> observableStartPromoteIntroduce = anchorGamePromoteApi2.startPromoteIntroduce(strValueOf2, gameId2);
                        if (observableStartPromoteIntroduce != null && (observableObserveOn = observableStartPromoteIntroduce.observeOn(AndroidSchedulers.mainThread())) != null && (observableDoFinally = observableObserveOn.doFinally(new AActionS591S0100000_30(liveGameMsgFloatWindow2, 2))) != null && (disposableSubscribe3 = observableDoFinally.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(liveGameMsgFloatWindow2, 97), 58), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(30), 58))) != null) {
                            RxUtilKt.LIZIZ(disposableSubscribe3, liveGameMsgFloatWindow2.n);
                        }
                    }
                    if (Intrinsics.areEqual(this.LIZ.l, "snappedState")) {
                        return;
                    }
                }
                C1452540nnF c1452540nnF2 = c1452540nnF;
                if (c1452540nnF2 != null) {
                    c1452540nnF2.LJIIJ(Command.CMD_READ_REMIND_MSG);
                }
            }
        });
        LiveFloatWindowManager.Builder builderWith = LiveFloatWindowManager.with(C1621630sBy.LJI());
        builderWith.setView(this.i);
        builderWith.setTag("msg_view");
        builderWith.setMoveType(2);
        int i = 0;
        builderWith.setMargin(0, 0);
        builderWith.setMoveStyle(300L, new AccelerateDecelerateInterpolator());
        builderWith.setDesktopShow(true);
        builderWith.setFlag(C1458730nxE.LIZIZ());
        builderWith.setTitle(C1458730nxE.LIZJ());
        builderWith.setViewStateListener(new DummyViewStateListener() { // from class: X.0nmj
            @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
            public final void onShow() {
                super.onShow();
                C1456350ntO.LJIIL("msg_view");
            }

            @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
            public final void onMoveEnd() {
                C1452540nnF c1452540nnF2 = c1452540nnF;
                if (c1452540nnF2 != null) {
                    c1452540nnF2.LJIIJ(Command.CMD_DRAG_MOVE_END);
                }
                C1451130nky.LIZJ(true);
                C1451120nkx.LIZJ(true);
                FloatWindowTrace.LJII(0, "game_float_window_drag_float_window", "");
            }

            @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
            public final void onPosUpdate(int i2, int i3) {
                C1452660nnR c1452660nnR = new C1452660nnR(false, i2, i3);
                Command command = Command.CMD_DRAG_ONGOING;
                command.setParam(c1452660nnR);
                C1452540nnF c1452540nnF2 = c1452540nnF;
                if (c1452540nnF2 != null) {
                    c1452540nnF2.LJIIJ(command);
                }
            }
        });
        builderWith.build();
        this.j = (LiveFloatWindow) LiveFloatWindowManager.get("msg_view");
        if (LJIJJLI() && (mFragment instanceof Fragment)) {
            DataCenter dataCenterCreate = DataCenter.create(ViewModelProviders.of((Fragment) mFragment), (LifecycleOwner) mFragment);
            this.h = dataCenterCreate;
            if (dataCenterCreate != null) {
                dataCenterCreate.observeForever("text_msg_widget_ready", this);
                dataCenterCreate.observeForever("data_current_room_ticket_count", this);
            }
            if (dataCenterCreate != null && (bool = (Boolean) dataCenterCreate.get("data_live_anchor_game_play_together_window_status", (String) Boolean.FALSE)) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            C1457430nv8 c1457430nv82 = this.i;
            if (c1457430nv82 != null) {
                c1457430nv82.setPlayTogetherContainerVisible(zBooleanValue);
            }
            if (dataCenterCreate != null) {
                dataCenterCreate.observeForever("data_live_anchor_game_play_together_window_status", this);
            }
            String str2 = "";
            if (dataCenterCreate != null && (str = (String) dataCenterCreate.get("data_live_anchor_game_play_together_status", "")) != null) {
                str2 = str;
            }
            C1457430nv8 c1457430nv83 = this.i;
            if (c1457430nv83 != null) {
                c1457430nv83.setPlayTogetherStr(str2);
            }
            if (dataCenterCreate != null) {
                dataCenterCreate.observeForever("data_live_anchor_game_play_together_status", this);
            }
        }
        DataCenter dataCenter = this.h;
        if (dataCenter != null && (interfaceC1456300ntJ = (InterfaceC1456300ntJ) dataCenter.get("data_room_text_message_presenter", (String) null)) != null && (c1457430nv8 = this.i) != null) {
            if (c1457430nv8.y) {
                ALogger.e("LiveGameMsgView", "bindTextPresenter already binded");
            } else {
                PublishSubject publishSubjectLJFF = interfaceC1456300ntJ.LJFF();
                if (publishSubjectLJFF == null) {
                    ALogger.e("LiveGameMsgView", "bindTextPresenter observeFloatWindowMsgList return null");
                } else {
                    c1457430nv8.y = true;
                    c1457430nv8.j.add(publishSubjectLJFF.observeOn(AndroidSchedulers.mainThread()).subscribe(new C1457120nud(c1457430nv8), RxUtil.LIZIZ));
                }
            }
        }
        DataCenter dataCenter2 = this.h;
        if (dataCenter2 != null && (l = (Long) dataCenter2.get("data_current_room_ticket_count")) != null) {
            long jLongValue = l.longValue();
            C1457430nv8 c1457430nv84 = this.i;
            if (c1457430nv84 != null) {
                c1457430nv84.setTicketCount(jLongValue);
            }
        }
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null) {
            interfaceC1162204Zt = (InterfaceC1162204Zt) roomContextLIZLLL.j9.LIZ(roomContextLIZLLL, RoomContext.S9[33]);
        } else {
            interfaceC1162204Zt = null;
        }
        C1457430nv8 c1457430nv85 = this.i;
        if (c1457430nv85 != null) {
            c1457430nv85.setDownloadContainerVisible((interfaceC1162204Zt == null || (c1452480nn92 = (C1452480nn9) interfaceC1162204Zt.getValue()) == null || !c1452480nn92.LIZIZ) ? false : true);
        }
        C1457430nv8 c1457430nv86 = this.i;
        if (c1457430nv86 != null) {
            if (interfaceC1162204Zt != null && (c1452480nn9 = (C1452480nn9) interfaceC1162204Zt.getValue()) != null) {
                i = c1452480nn9.LIZ;
            }
            c1457430nv86.setDownloadCount(i);
        }
        if (interfaceC1162204Zt != null && (observableOnValueChanged2 = interfaceC1162204Zt.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 94), 58))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, compositeDisposable);
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1162704ZyVn1 = roomContextLIZLLL2.Vn1()) != null && (observableOnValueChanged = interfaceC1162704ZyVn1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 95), 58))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable2);
        }
    }
}
