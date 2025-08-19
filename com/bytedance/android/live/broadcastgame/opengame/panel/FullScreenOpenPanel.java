package com.bytedance.android.live.broadcastgame.opengame.panel;

import X.C02OV;
import X.C02OW;
import X.C04YG;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1456670ntu;
import X.C1459330nyC;
import X.C1464590o6g;
import X.C1465310o7q;
import X.C1474840oND;
import X.C1474860oNF;
import X.C1476380oPh;
import X.C1505605oB;
import X.C1621630sBy;
import X.C1776406ql;
import X.C2359291HGy;
import X.C442650HHg;
import X.InterfaceC1466620o9x;
import X.InterfaceC1476460oPp;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS205S0100000_20;
import android.animation.ValueAnimator;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.opengame.panel.PanelType;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.broadcastgame.opengame.view.PanelTopRightButtonView;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.roundcorner.RoundCornerConstraintLayout;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class FullScreenOpenPanel extends FragmentActivity implements InterfaceC1476460oPp, C02OW<InterfaceC1466620o9x> {
    public static final AtomicInteger E = new AtomicInteger(0);
    public static final HashMap<Integer, WeakReference<FullScreenOpenPanel>> F = new HashMap<>();
    public static final HashSet<Integer> G = new HashSet<>();
    public static final PublishSubject H;
    public boolean B;
    public View.OnClickListener C;
    public PanelType D;
    public RoundCornerConstraintLayout f;
    public ViewGroup g;
    public ViewGroup h;
    public LiveDoubleColorBallAnimationView i;
    public ViewGroup j;
    public TextView k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public PanelTopRightButtonView f5719m;
    public ViewGroup n;
    public boolean o;
    public boolean p;
    public boolean q;
    public long r;
    public PluginContext x;
    public final /* synthetic */ C1476380oPh<InterfaceC1466620o9x> a = new C1476380oPh<>();
    public Map<Integer, View> b = new LinkedHashMap();
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 13));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 12));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 368));
    public String s = "";

    /* renamed from: t, reason: collision with root package name */
    public String f5720t = "";
    public String u = "";
    public String v = "";
    public String w = "";
    public final Lazy y = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 364));
    public final Lazy z = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 371));
    public final Lazy A = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 379));

    @Override // X.InterfaceC1476330oPc
    public final Context getCurContext() {
        return this;
    }

    @Override // X.InterfaceC1476330oPc
    public final void onEnterSingleLiveCast(Bitmap background) {
        Intrinsics.checkNotNullParameter(background, "background");
    }

    @Override // X.InterfaceC1476330oPc
    public final void onExitSingleLiveCast() {
    }

    @Override // X.InterfaceC1476330oPc
    public final void dismiss() {
        finish();
    }

    @Override // X.InterfaceC1476330oPc
    public final OpenPanelType getOpenPanelType() {
        return OpenPanelType.FULL_SCREEN_OPEN_PANEL;
    }

    @Override // X.InterfaceC1476330oPc
    public final boolean isShowing() {
        return this.o;
    }

    public final InterfaceC1466620o9x X3() {
        return this.a.b;
    }

    @Override // X.InterfaceC1476330oPc
    public final Window getContentWindow() {
        return getWindow();
    }

    @Override // X.C02OW
    public final List<InterfaceC1466620o9x> getListeners() {
        return this.a.a;
    }

    @Override // X.InterfaceC1476330oPc
    public final PanelType getPanelType() {
        PanelType panelType = this.D;
        if (panelType == null) {
            return PanelType.PANEL_TYPE_X_SCREEN;
        }
        return panelType;
    }

    @Override // X.InterfaceC1476330oPc
    public final void hide() {
        a4(true);
    }

    public final long Y3() {
        return ((Number) this.d.getValue()).longValue();
    }

    @Override // X.InterfaceC1476330oPc
    public final ViewGroup getContentView() {
        return (ViewGroup) _$_findCachedViewById(R.id.kwr);
    }

    @Override // X.InterfaceC1476330oPc
    public final ViewGroup getTopRightBtnContainer() {
        ViewGroup viewGroup = this.l;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topRightBtnContainer");
            return null;
        }
        return viewGroup;
    }

    @Override // X.InterfaceC1476330oPc
    public final void hideDoubleBallLoading() {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS861S0100000_30(this, 365));
    }

    @Override // X.InterfaceC1476330oPc
    public final void init() {
        C1465310o7q.LJFF("FullScreenOpenPanel", "init, do nothing");
    }

    public final boolean isAnchor() {
        return ((Boolean) this.e.getValue()).booleanValue();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        this.o = true;
        InterfaceC1466620o9x interfaceC1466620o9xX3 = X3();
        if (interfaceC1466620o9xX3 != null) {
            interfaceC1466620o9xX3.onBackPressed();
        }
    }

    @Override // X.InterfaceC1476330oPc
    public final void showDoubleBallLoading() {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS861S0100000_30(this, 373));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        C1465310o7q.LJFF("FullScreenOpenPanel", "onPause");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        C1465310o7q.LJFF("FullScreenOpenPanel", "onStart");
    }

    @Override // X.InterfaceC1476330oPc
    public final void showLoadFail() {
        hideDoubleBallLoading();
        ViewGroup viewGroup = this.h;
        TextView textView = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryLayout");
            viewGroup = null;
        }
        UtilityKotlinExtentionsKt.LJIL(viewGroup);
        TextView textView2 = this.k;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryBtn");
        } else {
            textView = textView2;
        }
        UtilityKotlinExtentionsKt.LJIL(textView);
    }

    static {
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        H = publishSubjectCreate;
    }

    public final void c4() {
        if (!isAnchor() && !this.p) {
            this.p = true;
            ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.LJIIJ(ILiveVideoFloatWindowService.class);
            InnerContextEntity.InnerFloatExtra innerFloatExtra = new InnerContextEntity.InnerFloatExtra();
            innerFloatExtra.setRequestPage("open_game_page");
            innerFloatExtra.setEnterRoomId(Long.valueOf(Y3()));
            innerFloatExtra.setFinishOnClick(false);
            innerFloatExtra.setOnClickListener(new ALambdaS861S0100000_30(this, 374));
            iLiveVideoFloatWindowService.startShowFloat(this, innerFloatExtra);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        C1465310o7q.LJFF("FullScreenOpenPanel", "onDestroy, remove record");
        int iIntValue = ((Number) this.c.getValue()).intValue();
        G.add(Integer.valueOf(iIntValue));
        F.remove(Integer.valueOf(iIntValue));
        InterfaceC1466620o9x interfaceC1466620o9xX3 = X3();
        if (interfaceC1466620o9xX3 != null) {
            interfaceC1466620o9xX3.onPanelInternalDestroy();
        }
        RoundCornerConstraintLayout roundCornerConstraintLayout = this.f;
        if (roundCornerConstraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            roundCornerConstraintLayout = null;
        }
        roundCornerConstraintLayout.clearAnimation();
        Z3(false);
        super.onDestroy();
    }

    @Override // X.InterfaceC1476330oPc
    public final void show() {
        boolean z = this.o;
        ALambdaS861S0100000_30 aLambdaS861S0100000_30 = new ALambdaS861S0100000_30(this, 372);
        if (!z) {
            aLambdaS861S0100000_30.invoke();
            Boolean bool = Boolean.FALSE;
            if (bool != null) {
                bool.booleanValue();
                if (!isDestroyed() && getLifecycle().getCurrentState() != Lifecycle.State.RESUMED) {
                    InteractGameContext.o.getClass();
                    InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
                    if (interactGameContextLIZJ != null) {
                        interactGameContextLIZJ.j = true;
                    }
                    C1465310o7q.LJFF("FullScreenOpenPanel", "move activity to front");
                    Application applicationLIZ = C442650HHg.LIZ();
                    Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
                    ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(this, 610);
                    Intent intent = new Intent(applicationLIZ, (Class<?>) FullScreenOpenPanel.class);
                    intent.addFlags(268435456);
                    aLambdaS914S0100000_30.invoke(intent);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(applicationLIZ, intent);
                    ((ShowTipsHelper) this.A.getValue()).LIZIZ();
                }
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        PanelType panelType;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C1465310o7q.LJFF("FullScreenOpenPanel", "onResume");
        RoundCornerConstraintLayout roundCornerConstraintLayout = this.f;
        RoundCornerConstraintLayout roundCornerConstraintLayout2 = null;
        if (roundCornerConstraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            roundCornerConstraintLayout = null;
        }
        UtilityKotlinExtentionsKt.LJJIFFI(roundCornerConstraintLayout, true);
        PanelType panelType2 = this.D;
        PanelType panelType3 = PanelType.PANEL_TYPE_LANDSCAPE;
        if (panelType2 == panelType3 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this) != 0) {
            d4(panelType3, true);
        } else if (this.D != panelType3 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this) != 1 && (panelType = this.D) != null) {
            d4(panelType, true);
        }
        W3(this.D);
        this.q = false;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        boolean z = this.o;
        ALambdaS555S0200000_30 aLambdaS555S0200000_30 = new ALambdaS555S0200000_30(this, booleanRef, 42);
        if (!z) {
            aLambdaS555S0200000_30.invoke();
        }
        final ALambdaS861S0100000_30 aLambdaS861S0100000_30 = new ALambdaS861S0100000_30(this, 369);
        if (booleanRef.element) {
            this.o = true;
            C1465310o7q.LJI("onResume", "FullScreenOpenPanel");
            if (((Animation) this.y.getValue()).hasStarted() && !((Animation) this.y.getValue()).hasEnded()) {
                return;
            }
            ((Animation) this.y.getValue()).reset();
            Animation animation = (Animation) this.y.getValue();
            if (animation != null) {
                animation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0oQZ
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation2) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation2) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation2) {
                        aLambdaS861S0100000_30.invoke();
                    }
                });
            }
            RoundCornerConstraintLayout roundCornerConstraintLayout3 = this.f;
            if (roundCornerConstraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                roundCornerConstraintLayout2 = roundCornerConstraintLayout3;
            }
            roundCornerConstraintLayout2.startAnimation((Animation) this.y.getValue());
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStop, isShowing: ");
        sb.append(this.o);
        C1465310o7q.LJFF("FullScreenOpenPanel", StringBuilderCache.release(sb));
        boolean z = this.o;
        ALambdaS861S0100000_30 aLambdaS861S0100000_30 = new ALambdaS861S0100000_30(this, 370);
        if (z) {
            aLambdaS861S0100000_30.invoke();
        }
        this.o = false;
        this.B = false;
        if (!isFinishing()) {
            InteractGameContext.o.getClass();
            InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
            if (interactGameContextLIZJ != null) {
                Function0<Unit> function0 = interactGameContextLIZJ.i;
                if (function0 != null) {
                    function0.invoke();
                }
                interactGameContextLIZJ.j = false;
            }
        }
        super.onStop();
        if (isFinishing()) {
            InteractGameContext.o.getClass();
            InteractGameContext interactGameContextLIZJ2 = InteractGameContext.Companion.LIZJ();
            if (interactGameContextLIZJ2 != null) {
                Function0<Unit> function02 = interactGameContextLIZJ2.i;
                if (function02 != null) {
                    function02.invoke();
                }
                interactGameContextLIZJ2.j = false;
            }
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.ope.pa.FullScreenOpenPanel", "com_bytedance_android_live_broadcastgame_opengame_panel_FullScreenOpenPanel_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.l.bro2.ope.pa.FullScreenOpenPanel", "com_bytedance_android_live_broadcastgame_opengame_panel_FullScreenOpenPanel_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1476330oPc
    public final void handleRoundedCorner(boolean z) {
        C1465310o7q.LJI("FullScreenOpenPanel", "全屏的面板不需要处理圆角的变化 -- 因为圆角要一直展示");
    }

    @Override // X.InterfaceC1476330oPc
    public final void setOnReloadClick(View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.C = clickListener;
    }

    @Override // X.InterfaceC1476330oPc
    public final void setTopRightTheme(boolean z) {
        PanelTopRightButtonView panelTopRightButtonView = this.f5719m;
        if (panelTopRightButtonView != null) {
            panelTopRightButtonView.setTopRightTheme(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C02OW
    public final void bindDelegate(InterfaceC1466620o9x delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.a.b = delegate;
    }

    @Override // X.C02OW
    public final void registerListener(InterfaceC1466620o9x listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.registerListener(listener);
    }

    @Override // X.InterfaceC1476330oPc
    public final void setPanelType(PanelType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LLJJL(type, null);
    }

    public final void W3(PanelType panelType) {
        if (panelType == null) {
            return;
        }
        if (panelType != PanelType.PANEL_TYPE_LANDSCAPE && panelType != PanelType.PANEL_TYPE_PORTRAIT) {
            C1505605oB.LIZLLL(this);
        } else {
            C1505605oB.LIZJ(getWindow());
        }
    }

    @Override // X.InterfaceC1476330oPc
    public void addTopMessageView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup viewGroup = this.n;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topMessageContainer");
            viewGroup = null;
        }
        viewGroup.addView(view);
    }

    @Override // X.InterfaceC1476330oPc
    public void addTopRightBtnView(View view) {
        PanelTopRightButtonView panelTopRightButtonView;
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup viewGroup = null;
        if ((view instanceof PanelTopRightButtonView) && (panelTopRightButtonView = (PanelTopRightButtonView) view) != null) {
            this.f5719m = panelTopRightButtonView;
        }
        ViewGroup viewGroup2 = this.l;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topRightBtnContainer");
        } else {
            viewGroup = viewGroup2;
        }
        viewGroup.addView(view);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        C1465310o7q.LJFF("FullScreenOpenPanel", "onNewIntent");
    }

    public final void Z3(boolean z) {
        RoomContext roomContextLIZLLL;
        if (!isAnchor() && this.p) {
            ((ILiveVideoFloatWindowService) ServiceManager.LJIIJ(ILiveVideoFloatWindowService.class)).stopShowFloat();
            if (z && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, Y3(), 1)) != null && !roomContextLIZLLL.isCleared()) {
                RxBus.LIZJ().LIZ(new LiveEvent(42));
            }
            this.p = false;
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewFindViewById = this.b.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.b.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // X.InterfaceC1476330oPc
    public final void setTopMessageViewVisibility(int i) {
        ViewGroup viewGroup = null;
        if (i == 0) {
            ViewGroup viewGroup2 = this.n;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topMessageContainer");
            } else {
                viewGroup = viewGroup2;
            }
            UIUtils.setViewVisibility(viewGroup, 0);
            return;
        }
        ViewGroup viewGroup3 = this.n;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topMessageContainer");
        } else {
            viewGroup = viewGroup3;
        }
        UIUtils.setViewVisibility(viewGroup, 8);
    }

    @Override // X.InterfaceC1476330oPc
    public final void setTopRightBtnVisibility(int i) {
        ViewGroup viewGroup = null;
        if (i == 0) {
            ViewGroup viewGroup2 = this.l;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topRightBtnContainer");
            } else {
                viewGroup = viewGroup2;
            }
            UIUtils.setViewVisibility(viewGroup, 0);
            return;
        }
        ViewGroup viewGroup3 = this.l;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topRightBtnContainer");
        } else {
            viewGroup = viewGroup3;
        }
        UIUtils.setViewVisibility(viewGroup, 8);
    }

    @Override // X.InterfaceC1476330oPc
    public final void updateDialogBackground(boolean z) {
        RoundCornerConstraintLayout roundCornerConstraintLayout = null;
        if (z) {
            RoundCornerConstraintLayout roundCornerConstraintLayout2 = this.f;
            if (roundCornerConstraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                roundCornerConstraintLayout = roundCornerConstraintLayout2;
            }
            roundCornerConstraintLayout.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161616")));
            return;
        }
        RoundCornerConstraintLayout roundCornerConstraintLayout3 = this.f;
        if (roundCornerConstraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            roundCornerConstraintLayout = roundCornerConstraintLayout3;
        }
        roundCornerConstraintLayout.setBackground(new ColorDrawable(ViewCompat.MEASURED_STATE_MASK));
    }

    public final void j4(boolean z) {
        PanelType panelType;
        if (z || (panelType = this.D) == PanelType.PANEL_TYPE_LANDSCAPE || panelType == PanelType.PANEL_TYPE_PORTRAIT) {
            String roomId = String.valueOf(Y3());
            boolean zIsAnchor = isAnchor();
            String anchorId = this.s;
            String userId = this.f5720t;
            String gameId = this.u;
            String gameName = this.v;
            String gameCategory = this.w;
            String duration = String.valueOf((System.currentTimeMillis() - this.r) / 1000);
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Intrinsics.checkNotNullParameter(anchorId, "anchorId");
            Intrinsics.checkNotNullParameter(userId, "userId");
            Intrinsics.checkNotNullParameter(gameId, "gameId");
            Intrinsics.checkNotNullParameter(gameName, "gameName");
            Intrinsics.checkNotNullParameter(gameCategory, "gameCategory");
            Intrinsics.checkNotNullParameter(duration, "duration");
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            Map<String, String> mapLIZ = C1456670ntu.LIZ(anchorId, userId, gameId, gameName, gameCategory, roomId, Boolean.valueOf(zIsAnchor), null, null, null);
            mapLIZ.put("duration", duration);
            iLiveLoggerLIZLLL.sendLog("livesdk_game_full_screen_duration", mapLIZ, new Object[0]);
        }
    }

    public final void l4(PanelType panelType) {
        int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(12);
        ViewGroup viewGroup = this.l;
        RoundCornerConstraintLayout roundCornerConstraintLayout = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topRightBtnContainer");
            viewGroup = null;
        }
        int i = C1474840oND.LIZ[panelType.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i == 4) {
                    RoundCornerConstraintLayout roundCornerConstraintLayout2 = this.f;
                    if (roundCornerConstraintLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    } else {
                        roundCornerConstraintLayout = roundCornerConstraintLayout2;
                    }
                    roundCornerConstraintLayout.updateRadius(0, 0, 0, 0);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                RoundCornerConstraintLayout roundCornerConstraintLayout3 = this.f;
                if (roundCornerConstraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                } else {
                    roundCornerConstraintLayout = roundCornerConstraintLayout3;
                }
                roundCornerConstraintLayout.updateRadius(UtilityKotlinExtentionsKt.LJIIJ(12), 0, UtilityKotlinExtentionsKt.LJIIJ(12), 0);
            }
        } else {
            RoundCornerConstraintLayout roundCornerConstraintLayout4 = this.f;
            if (roundCornerConstraintLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                roundCornerConstraintLayout = roundCornerConstraintLayout4;
            }
            roundCornerConstraintLayout.updateRadius(0, 0, 0, 0);
            iLJIIJ += C1621630sBy.LJJII();
        }
        LayoutParamExtensionsKt.LJIILJJIL(iLJIIJ, viewGroup);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.pa.FullScreenOpenPanel", "INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_panel_FullScreenOpenPanel_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        C1474860oNF c1474860oNF = PanelType.Companion;
        PanelType panelType = this.D;
        c1474860oNF.getClass();
        if (C1474860oNF.LIZ(panelType) && newConfig.orientation == 2) {
            c4();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.onWindowFocusChanged(z);
            if (z) {
                W3(this.D);
                return;
            }
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        super.onWindowFocusChanged(z);
        if (!z) {
            return;
        }
        W3(this.D);
    }

    public final void a4(boolean z) {
        boolean z2 = this.o;
        ALambdaS861S0100000_30 aLambdaS861S0100000_30 = new ALambdaS861S0100000_30(this, 366);
        RoundCornerConstraintLayout roundCornerConstraintLayout = null;
        boolean z3 = true;
        if (z2) {
            aLambdaS861S0100000_30.invoke();
            Boolean bool = Boolean.FALSE;
            if (bool != null) {
                bool.booleanValue();
                if (this.D == PanelType.PANEL_TYPE_LANDSCAPE) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
                }
                j4(false);
                if (isFinishing() || isDestroyed()) {
                    z3 = false;
                }
                Z3(z3);
                final ALambdaS861S0100000_30 aLambdaS861S0100000_302 = new ALambdaS861S0100000_30(this, 367);
                if (!z) {
                    aLambdaS861S0100000_302.invoke();
                    return;
                }
                if (((Animation) this.z.getValue()).hasStarted() && !((Animation) this.z.getValue()).hasEnded()) {
                    return;
                }
                ((Animation) this.z.getValue()).reset();
                ((Animation) this.z.getValue()).setAnimationListener(new Animation.AnimationListener() { // from class: X.0oQY
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        aLambdaS861S0100000_302.invoke();
                    }
                });
                RoundCornerConstraintLayout roundCornerConstraintLayout2 = this.f;
                if (roundCornerConstraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    roundCornerConstraintLayout2 = null;
                }
                roundCornerConstraintLayout2.clearAnimation();
                RoundCornerConstraintLayout roundCornerConstraintLayout3 = this.f;
                if (roundCornerConstraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                } else {
                    roundCornerConstraintLayout = roundCornerConstraintLayout3;
                }
                roundCornerConstraintLayout.startAnimation((Animation) this.z.getValue());
                ((ShowTipsHelper) this.A.getValue()).LIZ();
            }
        }
    }

    public final void k4(PanelType panelType) {
        String str;
        C1464590o6g pluginInfo;
        int i = C1474840oND.LIZ[panelType.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                String strValueOf = String.valueOf(Y3());
                boolean zIsAnchor = isAnchor();
                String str2 = this.s;
                String str3 = this.f5720t;
                String str4 = this.u;
                String str5 = this.v;
                String str6 = this.w;
                PluginContext pluginContext = this.x;
                if (pluginContext != null && (pluginInfo = pluginContext.getPluginInfo()) != null) {
                    str = pluginInfo.LIZIZ;
                } else {
                    str = null;
                }
                C1456670ntu.LIZJ(strValueOf, str2, str3, str4, str5, str6, str, zIsAnchor);
                return;
            }
        }
        this.r = System.currentTimeMillis();
        String roomId = String.valueOf(Y3());
        boolean zIsAnchor2 = isAnchor();
        String anchorId = this.s;
        String userId = this.f5720t;
        String gameId = this.u;
        String gameName = this.v;
        String gameCategory = this.w;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(gameCategory, "gameCategory");
        C2359291HGy.LIZLLL().sendLog("livesdk_game_full_screen_show", C1456670ntu.LIZ(anchorId, userId, gameId, gameName, gameCategory, roomId, Boolean.valueOf(zIsAnchor2), null, null, null), new Object[0]);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = FullScreenOpenPanel.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        C1465310o7q.LJFF("FullScreenOpenPanel", "onCreate, init view and notify panel created");
        C02OV.LIZ(this, InterfaceC1466620o9x.class);
        overridePendingTransition(0, 0);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d3ff7);
        getWindow().setGravity(80);
        getWindow().setLayout(-1, -1);
        getWindow().setDimAmount(0.0f);
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            getWindow().setAttributes(attributes);
        }
        TimonTransmit.android_view_View_post(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), new Runnable() { // from class: X.0oNC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FullScreenOpenPanel ");
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.a.getWindow()).getWidth());
                sb.append(':');
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.a.getWindow()).getHeight());
                C1465310o7q.LJI(StringBuilderCache.release(sb), "");
                PanelType.PANEL_TYPE_PORTRAIT.updateWH(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.a.getWindow()).getWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.a.getWindow()).getHeight());
                PanelType.PANEL_TYPE_LANDSCAPE.updateWH(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.a.getWindow()).getHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.a.getWindow()).getWidth());
            }
        });
        C1776406ql.LIZ(this);
        this.f = (RoundCornerConstraintLayout) _$_findCachedViewById(R.id.jr6);
        this.g = (ViewGroup) _$_findCachedViewById(R.id.kwr);
        _$_findCachedViewById(R.id.y0d);
        this.h = (ViewGroup) _$_findCachedViewById(R.id.pys);
        this.i = (LiveDoubleColorBallAnimationView) _$_findCachedViewById(R.id.ga__res_0x7f0a2d33);
        ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id.ga__res_0x7f0a2d34);
        this.j = viewGroup;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("doubleBallLoadingLayoutBg");
            viewGroup = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new View.OnClickListener() { // from class: X.04ec
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1191504ec.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1191504ec viewOnClickListenerC1191504ec, View view) {
                String simpleName;
                viewOnClickListenerC1191504ec.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1191504ec.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.pa.FullScreenOpenPanel$initView$1", "com_bytedance_android_live_broadcastgame_opengame_panel_FullScreenOpenPanel$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        TextView textView = (TextView) _$_findCachedViewById(R.id.v6n);
        this.k = textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryBtn");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 278));
        ViewGroup viewGroup3 = (ViewGroup) _$_findCachedViewById(R.id._00b_res_0x7f0aaf9f);
        this.l = viewGroup3;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topRightBtnContainer");
            viewGroup3 = null;
        }
        LayoutParamExtensionsKt.LJ(viewGroup3);
        ViewGroup viewGroup4 = this.l;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topRightBtnContainer");
            viewGroup4 = null;
        }
        viewGroup4.setVisibility(8);
        ViewGroup viewGroup5 = (ViewGroup) _$_findCachedViewById(R.id._0zl_res_0x7f0aaf81);
        this.n = viewGroup5;
        if (viewGroup5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topMessageContainer");
        } else {
            viewGroup2 = viewGroup5;
        }
        viewGroup2.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.i3w), new View.OnClickListener() { // from class: com.bytedance.android.live.broadcastgame.opengame.panel.FullScreenOpenPanel$initView$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, FullScreenOpenPanel$initView$3.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(FullScreenOpenPanel$initView$3 fullScreenOpenPanel$initView$3, View view) throws Throwable {
                String simpleName;
                FullScreenOpenPanel fullScreenOpenPanel = fullScreenOpenPanel$initView$3.a;
                boolean z = fullScreenOpenPanel.o;
                ALambdaS833S0100000_2 aLambdaS833S0100000_2 = new ALambdaS833S0100000_2(fullScreenOpenPanel, 51);
                if (z) {
                    aLambdaS833S0100000_2.invoke();
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(fullScreenOpenPanel$initView$3.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.pa.FullScreenOpenPanel$initView$3", "com_bytedance_android_live_broadcastgame_opengame_panel_FullScreenOpenPanel$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        setPanelType(PanelType.PANEL_TYPE_X_SCREEN);
        int iIntValue = ((Number) this.c.getValue()).intValue();
        F.put(Integer.valueOf(iIntValue), new WeakReference<>(this));
        H.onNext(TuplesKt.to(Integer.valueOf(iIntValue), this));
        showDoubleBallLoading();
        InterfaceC1466620o9x interfaceC1466620o9xX3 = X3();
        if (interfaceC1466620o9xX3 != null) {
            interfaceC1466620o9xX3.onPanelCreate();
        }
    }

    public final void d4(PanelType panelType, boolean z) {
        int i;
        PanelType panelType2 = PanelType.PANEL_TYPE_LANDSCAPE;
        if (panelType == panelType2) {
            i = 0;
        } else {
            i = 1;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, i);
        if (panelType == panelType2) {
            l4(panelType);
            W3(panelType);
            RoundCornerConstraintLayout roundCornerConstraintLayout = this.f;
            if (roundCornerConstraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                roundCornerConstraintLayout = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(roundCornerConstraintLayout, new LinearLayout.LayoutParams(panelType2.getWidth(), panelType2.getHeight()));
            if (!z) {
                k4(panelType);
                return;
            }
            return;
        }
        if (panelType != panelType2) {
            j4(true);
        }
        W3(panelType);
        l4(panelType);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), FullScreenOpenPanel.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.InterfaceC1476460oPp
    public final void LLJJL(PanelType toType, Function1<? super PanelType, Unit> function1) {
        PanelType panelType;
        Intrinsics.checkNotNullParameter(toType, "toType");
        PanelType panelType2 = this.D;
        if (panelType2 == toType) {
            if (function1 != null) {
                function1.invoke(toType);
                return;
            }
            return;
        }
        RxBus rxBusLIZJ = RxBus.LIZJ();
        if (panelType2 == null) {
            panelType = getPanelType();
        } else {
            panelType = panelType2;
        }
        rxBusLIZJ.LIZ(new C1459330nyC(panelType, toType));
        int i = C1474840oND.LIZ[toType.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            if (i == 4) {
                d4(toType, false);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            h4(panelType2, toType);
        }
        this.D = toType;
        if (function1 != null) {
            function1.invoke(toType);
        }
    }

    public final void h4(PanelType panelType, PanelType toPanelType) {
        int height;
        Intrinsics.checkNotNullParameter(toPanelType, "toPanelType");
        if (panelType == toPanelType) {
            return;
        }
        RoundCornerConstraintLayout targetView = null;
        if (panelType == PanelType.PANEL_TYPE_LANDSCAPE) {
            if (toPanelType != PanelType.PANEL_TYPE_PORTRAIT) {
                Z3(true);
            }
            k4(toPanelType);
            W3(toPanelType);
            d4(toPanelType, false);
            RoundCornerConstraintLayout roundCornerConstraintLayout = this.f;
            if (roundCornerConstraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                targetView = roundCornerConstraintLayout;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(targetView, new LinearLayout.LayoutParams(toPanelType.getWidth(), toPanelType.getHeight()));
            return;
        }
        W3(toPanelType);
        showDoubleBallLoading();
        RoundCornerConstraintLayout roundCornerConstraintLayout2 = this.f;
        if (roundCornerConstraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            targetView = roundCornerConstraintLayout2;
        }
        PanelType panelType2 = this.D;
        if (panelType2 != null) {
            height = panelType2.getHeight();
        } else {
            height = toPanelType.getHeight();
        }
        int height2 = toPanelType.getHeight();
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        ValueAnimator duration = ValueAnimator.ofInt(height, height2).setDuration(500L);
        duration.addUpdateListener(new AUListenerS205S0100000_20(targetView, 7));
        duration.start();
        AnimatorUtilsKt.doOnEnd(duration, new ALambdaS253S0300000_30(this, toPanelType, panelType, 21));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        this.B = true;
        super.startActivityForResult(intent, i, bundle);
    }
}
