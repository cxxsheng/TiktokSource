package X;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.platformplayer.utils.RoomBaseSessionExtKt;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager;
import com.bytedance.android.livesdk.chatroom.LiveRoomAcceleratedHolder;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.chatroom.ui.LoadingAnimView;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdkapi.room.core.IRoomLogService;
import com.bytedance.android.logsdk.collect.data.ITrackData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Hy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1115904Hy extends AbstractC1132304Og<LiveContext> implements C04KI {
    public ViewGroup b;
    public LoadingAnimView c;
    public TextView d;
    public View e;
    public InterfaceC1128604Mv f;
    public C04HU g;
    public C1116204Ib h;
    public C04IW i;

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.C04KI
    public final ViewGroup VV() {
        return this.b;
    }

    public static boolean LJIILLIIL() {
        return C1126404Lz.LIZ.getValue().booleanValue();
    }

    public final boolean LJIILL() {
        if (C04IU.LIZ(this.h).LIZJ == null || !C04IU.LIZ(this.h).LIZJ.fragmentIsVisible()) {
            return true;
        }
        return false;
    }

    @Override // X.C04KI
    public final void hideLoading() {
        C04HU c04hu = this.g;
        if (c04hu != null && !c04hu.LIZIZ) {
            c04hu.LIZIZ = true;
            Handler handler = c04hu.LIZLLL;
            if (handler != null) {
                QmiHandler.removeCallbacks2(handler, c04hu.LJ);
            }
        }
        TextView textView = this.d;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
        if (C1124704Li.LIZ.getValue().booleanValue() && this.e.getVisibility() == 8) {
            return;
        }
        this.e.setVisibility(8);
        if (this.b.getVisibility() != 8) {
            this.b.setVisibility(8);
        }
        InterfaceC1128604Mv interfaceC1128604Mv = this.f;
        if (interfaceC1128604Mv != null) {
            interfaceC1128604Mv.hideLoading();
        }
    }

    @Override // X.C04KI
    public final void tryShowLoading() {
        int iIntValue;
        final int iIntValue2;
        IRoomLogService iRoomLogService;
        if (!LJIILL()) {
            hideLoading();
            return;
        }
        if (this.h.LJIIZILJ != null && LJIILLIIL() && ((Boolean) this.h.LJIIZILJ.get("cmd_widget_is_show", (String) Boolean.FALSE)).booleanValue()) {
            hideLoading();
            return;
        }
        C04HU c04hu = this.g;
        if ((c04hu != null && c04hu.LIZ(this.h.LIZLLL)) || RoomBaseSessionExtKt.getHasSharePlayer(this.i.LIZLLL)) {
            return;
        }
        RoomSession roomSession = this.i.LIZLLL;
        if (roomSession != null && (iRoomLogService = roomSession.LIZJ) != null) {
            iRoomLogService.logFull((ITrackData) this.h.LJII, "lifecycle try show loading", 1, null, null);
        }
        InterfaceC1162204Zt<PaidSceneState> interfaceC1162204ZtNg = C07NN.LIZLLL(this.h.LJIIZILJ).ng(PaidSceneEnum.ALL);
        if (interfaceC1162204ZtNg != null && interfaceC1162204ZtNg.getValue() != null && interfaceC1162204ZtNg.getValue().isTempWatchEnd()) {
            return;
        }
        if (this.b.getVisibility() != 0) {
            this.b.setVisibility(0);
            final C1116204Ib c1116204Ib = this.h;
            final C04IW c04iw = this.i;
            final IAutoPageChangeManager iAutoPageChangeManagerLIZ = C04IB.LIZ(c1116204Ib);
            if (C2359291HGy.LIZLLL().getFilter(C274780Aj3.class) != null && C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap().get("action_type") != null && C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap().get("action_type").equals("draw") && iAutoPageChangeManagerLIZ.isSlideUp() && ServiceManager.getService(IStrategyService.class) != null && !C04IU.LIZLLL(c1116204Ib).Bn1().hasValue() && c1116204Ib.LJIIJ != null) {
                Map map = (Map) ((IStrategyService) ServiceManager.getService(IStrategyService.class)).getFactor("live_pull_stream_timeout", (String) new HashMap(), false, false).getValue();
                if (map.get("timer_inteval") != null && (map.get("timer_inteval") instanceof Double)) {
                    iIntValue = ((Double) map.get("timer_inteval")).intValue();
                } else {
                    iIntValue = 0;
                }
                if (map.get("skip_inteval") != null && (map.get("skip_inteval") instanceof Double)) {
                    iIntValue2 = ((Double) map.get("skip_inteval")).intValue();
                } else {
                    iIntValue2 = 60;
                }
                long jLJI = SharedPrefHelper.LIZIZ(c1116204Ib.LJIIJ).LJI("live.key.KEY_LIVE_AUTO_SKIP_LAST_TIME", 0L);
                if (iIntValue > 0 && System.currentTimeMillis() - jLJI > iIntValue2 * 1000 && !c04iw.LJIIJJI) {
                    c04iw.LJIIJJI = true;
                    Observable.timer(iIntValue, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.04II
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                            String str;
                            C04IW c04iw2 = c04iw;
                            C1116204Ib c1116204Ib2 = c1116204Ib;
                            IAutoPageChangeManager iAutoPageChangeManager = iAutoPageChangeManagerLIZ;
                            int i = iIntValue2;
                            c04iw2.LJIIJJI = false;
                            if (!C04IU.LIZLLL(c1116204Ib2).Bn1().hasValue() && c1116204Ib2.LJIIJ != null && !iAutoPageChangeManager.isAutoPageChange() && System.currentTimeMillis() - SharedPrefHelper.LIZIZ(c1116204Ib2.LJIIJ).LJI("live.key.KEY_LIVE_AUTO_SKIP_LAST_TIME", 0L) > i * 1000) {
                                Map map2 = (Map) ((IStrategyService) ServiceManager.getService(IStrategyService.class)).getFactor("live_pull_stream_timeout", (String) new HashMap(), true, false).getValue();
                                if (map2.get("tips") != null && (map2.get("tips") instanceof String)) {
                                    str = (String) map2.get("tips");
                                } else {
                                    str = "该直播出现异常，为你切换下一个直播间";
                                }
                                if (iAutoPageChangeManager.triggerAutoPageChange(c1116204Ib2.LJIIJ, c1116204Ib2.LIZLLL, "reason_live_pull_stream_timeout", c04iw2.LIZLLL, " pullStreamTimeout") != 0) {
                                    ToastUtil.centerToast(str);
                                    SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(c1116204Ib2.LJIIJ);
                                    sharedPrefHelperLIZIZ.LJIIIZ(Long.valueOf(System.currentTimeMillis()), "live.key.KEY_LIVE_AUTO_SKIP_LAST_TIME");
                                    sharedPrefHelperLIZIZ.LIZ();
                                }
                            }
                        }
                    });
                }
            }
        }
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null) {
            InterfaceC912590ZkM featureManager = iFeatureService.getFeatureManager();
            Integer numValueOf = Integer.valueOf(((Integer) iFeatureService.getFeatureManager().getFeature("live_loading_show_num", 0)).intValue() + 1);
            FeatureType featureType = FeatureType.DYNAMIC_MONITOR;
            featureManager.LJIILL("live_loading_show_num", numValueOf, featureType);
            iFeatureService.getFeatureManager().LJIILL("room_loading_show_num", Integer.valueOf(((Integer) iFeatureService.getFeatureManager().getFeature("room_loading_show_num", 0)).intValue() + 1), featureType);
        }
        this.c.setVisibility(8);
        LoadingAnimView loadingAnimView = this.c;
        loadingAnimView.f6352m = false;
        loadingAnimView.LIZJ();
        this.d.setVisibility(8);
        this.e.setVisibility(0);
        C04MP c04mp = this.i.LJI;
        if (c04mp != null) {
            c04mp.LJIILIIL();
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIJJI(C1116204Ib c1116204Ib) {
        this.h = c1116204Ib;
        this.i = C04IU.LIZJ(c1116204Ib);
        c1116204Ib.LIZJ(C04KI.class, this);
    }

    @Override // X.C04KI
    public final void nx0(int i, String str) {
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(str);
            this.d.setVisibility(i);
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LJI(C1116204Ib c1116204Ib, C04JK c04jk) {
        this.g = new C04HU(this.h.LJIILLIIL, new C04LG() { // from class: X.04Kx
            @Override // X.C04LG
            public final void tryShowLoading() {
                this.a.tryShowLoading();
            }
        });
        ComponentCallbacks2 componentCallbacks2 = c1116204Ib.LJIIIZ;
        if (componentCallbacks2 instanceof InterfaceC1128604Mv) {
            this.f = (InterfaceC1128604Mv) componentCallbacks2;
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LIZLLL(C1116204Ib context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        C04HU c04hu;
        Handler handler;
        if (containerLifecycle == ContainerLifecycle.ON_VIEW_CREATE) {
            View view = context.LJIIJJI;
            this.b = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o71);
            LoadingAnimView loadingAnimView = (LoadingAnimView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o72);
            this.c = loadingAnimView;
            loadingAnimView.setColor(-1);
            this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o7z);
            if (LJIILL()) {
                this.d.setVisibility(8);
            } else {
                this.c.setVisibility(8);
            }
            if (C1126204Lx.LIZ.getValue().booleanValue() && C04MA.LIZ.getValue().LIZIZ()) {
                if (LJIILLIIL()) {
                    this.e = (View) C2273021DrF.b.lookup(LiveRoomAcceleratedHolder.LIZIZ, C1044603w1.class);
                } else {
                    this.e = (View) C2273021DrF.b.lookup(LiveRoomAcceleratedHolder.LIZIZ, DouyinLoadingLayout.class);
                }
                if (this.e == null) {
                    if (LJIILLIIL()) {
                        final Context context2 = context.LJIIJ;
                        this.e = new FrameLayout(context2) { // from class: X.03w1
                            public LottieAnimationView a;

                            @Override // android.view.View
                            public void setVisibility(int i) {
                                super.setVisibility(i);
                                if (i == 0) {
                                    LottieAnimationView lottieAnimationView = this.a;
                                    if (lottieAnimationView != null) {
                                        lottieAnimationView.playAnimation();
                                        return;
                                    }
                                    return;
                                }
                                LottieAnimationView lottieAnimationView2 = this.a;
                                if (lottieAnimationView2 == null) {
                                    return;
                                }
                                lottieAnimationView2.cancelAnimation();
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context2, null, 0);
                                Intrinsics.checkNotNullParameter(context2, "context");
                                LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context2), R.layout.__res_0x7f0d3ec5, this, true), R.id._4o8_res_0x7f0ac70b);
                                this.a = lottieAnimationView;
                                if (lottieAnimationView != null) {
                                    lottieAnimationView.setAnimation("loading_data.json");
                                }
                                LottieAnimationView lottieAnimationView2 = this.a;
                                if (lottieAnimationView2 != null) {
                                    lottieAnimationView2.loop(true);
                                }
                            }

                            @Override // android.view.View
                            public final boolean onTouchEvent(MotionEvent motionEvent) {
                                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                if (boolValueOf != null) {
                                    boolean zBooleanValue = boolValueOf.booleanValue();
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            v2.LIZJ(zBooleanValue, motionEvent, this);
                                            return zBooleanValue;
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.LiveSkeletonScreenLoadingView", "com_bytedance_android_livesdk_chatroom_ui_LiveSkeletonScreenLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }
                        };
                    } else {
                        this.e = new DouyinLoadingLayout(context.LJIIJ);
                    }
                }
            } else if (LJIILLIIL()) {
                final Context context3 = context.LJIIJ;
                this.e = new FrameLayout(context3) { // from class: X.03w1
                    public LottieAnimationView a;

                    @Override // android.view.View
                    public void setVisibility(int i) {
                        super.setVisibility(i);
                        if (i == 0) {
                            LottieAnimationView lottieAnimationView = this.a;
                            if (lottieAnimationView != null) {
                                lottieAnimationView.playAnimation();
                                return;
                            }
                            return;
                        }
                        LottieAnimationView lottieAnimationView2 = this.a;
                        if (lottieAnimationView2 == null) {
                            return;
                        }
                        lottieAnimationView2.cancelAnimation();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context3, null, 0);
                        Intrinsics.checkNotNullParameter(context3, "context");
                        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context3), R.layout.__res_0x7f0d3ec5, this, true), R.id._4o8_res_0x7f0ac70b);
                        this.a = lottieAnimationView;
                        if (lottieAnimationView != null) {
                            lottieAnimationView.setAnimation("loading_data.json");
                        }
                        LottieAnimationView lottieAnimationView2 = this.a;
                        if (lottieAnimationView2 != null) {
                            lottieAnimationView2.loop(true);
                        }
                    }

                    @Override // android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.LiveSkeletonScreenLoadingView", "com_bytedance_android_livesdk_chatroom_ui_LiveSkeletonScreenLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                };
            } else {
                this.e = new DouyinLoadingLayout(context.LJIIJ);
            }
            this.b.addView(this.e, 0);
        }
        if (containerLifecycle == ContainerLifecycle.ON_DESTROY && (c04hu = this.g) != null && (handler = c04hu.LIZLLL) != null) {
            QmiHandler.removeCallbacks2(handler, c04hu.LJ);
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
