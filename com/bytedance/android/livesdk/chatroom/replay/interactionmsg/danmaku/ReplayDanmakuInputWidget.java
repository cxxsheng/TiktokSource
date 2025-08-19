package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku;

import X.AbstractC1711206gF;
import X.AnonymousClass0701;
import X.AnonymousClass0731;
import X.AnonymousClass0753;
import X.C06NI;
import X.C06YM;
import X.C06YQ;
import X.C07HR;
import X.C07SE;
import X.C1442720nXP;
import X.C1449730nii;
import X.C1478810oTc;
import X.C1621630sBy;
import X.C1696306dq;
import X.C1704406f9;
import X.C1704806fD;
import X.C1704906fE;
import X.C1724406iN;
import X.C1724606iP;
import X.C1725806ib;
import X.C1726006id;
import X.C1726206if;
import X.C1726806il;
import X.C1741306l6;
import X.C1899907Pm;
import X.C289910BHu;
import X.InterfaceC1034210cuW;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1669606Yx;
import X.InterfaceC1702406ep;
import X.InterfaceC1705106fG;
import X.InterfaceC1711406gH;
import X.InterfaceC1711506gI;
import X.InterfaceC1726106ie;
import X.InterfaceC1726506ii;
import X.InterfaceC1732506jg;
import X.InterfaceC1819206xf;
import X.InterfaceC918970Zue;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import Y.AUListenerS191S0100000_3;
import Y.AUListenerS210S0200000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.ReplayMessageTracer;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.ReplayCommentPresenter;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.ReplayCommentStatisticLog;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.ReplayDanmakuInputWidget;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.dialog.ReplayDanmakuInputDialog;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.widget.ReplayBottomRightToolbarWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.info.WidgetInfo;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS118S0110000_3;
import kotlin.jvm.internal.ALambdaS74S0110000_3;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class ReplayDanmakuInputWidget extends LiveRecyclableWidget implements AnonymousClass0753, InterfaceC1711506gI, InterfaceC1726506ii {
    public View a;
    public TextView b;
    public View c;
    public LottieAnimationView d;
    public ImageView e;
    public FragmentActivity f;
    public ReplayCommentPresenter h;
    public CompositeDisposable k;
    public C07HR l;

    /* renamed from: m, reason: collision with root package name */
    public AnimatorSet f6298m;
    public AnimatorSet n;
    public InterfaceC1705106fG o;
    public final int g = 38;
    public String i = "";
    public final C1726806il j = new C1726806il();

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AnonymousClass0753
    public final Context getViewContext() {
        return this.context;
    }

    @Override // X.InterfaceC1711506gI
    public final void onChange() {
        InterfaceC1705106fG interfaceC1705106fG = this.o;
        if (interfaceC1705106fG != null) {
            interfaceC1705106fG.dismiss();
        }
        this.o = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        InterfaceC1705106fG interfaceC1705106fG;
        super.onResume();
        InterfaceC1705106fG interfaceC1705106fG2 = this.o;
        if (interfaceC1705106fG2 != null && interfaceC1705106fG2.isDialogShowing() && (interfaceC1705106fG = this.o) != null) {
            interfaceC1705106fG.onResume();
        }
    }

    public final boolean Ig() {
        if (C1704806fD.LIZ(this.dataCenter)) {
            if (!C1704806fD.LIZIZ(this.dataCenter)) {
                return true;
            }
            return false;
        }
        PluginProperty<VideoResolutionItem> pluginProperty = AnonymousClass0731.LIZ;
        Boolean boolLIZ = AnonymousClass0731.LJII.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        return boolLIZ.booleanValue();
    }

    @Override // X.AnonymousClass0753
    public final void Lc() {
        Episode episodeLJI;
        IRoomAuthStatus roomAuthStatus;
        int i;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (episodeLJI = DataCenterExtensionsKt.LJI(dataCenter)) != null && (roomAuthStatus = episodeLJI.getRoomAuthStatus()) != null) {
            boolean zIsEnableChat = roomAuthStatus.isEnableChat();
            View view = this.contentView;
            if (zIsEnableChat) {
                i = 0;
            } else {
                i = 8;
            }
            UIUtils.setViewVisibility(view, i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ReplayDanmakuInputWidget canCommentStatusChanged: ");
            sb.append(zIsEnableChat);
            ReplayMessageTracer.LIZIZ(StringBuilderCache.release(sb));
            this.dataCenter.lambda$put$1("data_room_comment_status", Boolean.valueOf(zIsEnableChat));
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C1726006id.class);
        if (!abstractC1711206gFLIZ.LJ()) {
            if (abstractC1711206gFLIZ.LJII() && abstractC1711206gFLIZ.LJIIL()) {
                return R.layout.__res_0x7f0d40dd;
            }
            if (abstractC1711206gFLIZ.LJIIL()) {
                return R.layout.__res_0x7f0d40de;
            }
            return R.layout.__res_0x7f0d40dc;
        }
        return R.layout.__res_0x7f0d40dd;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1705106fG interfaceC1705106fG;
        LottieAnimationView lottieAnimationView = this.d;
        if (lottieAnimationView != null) {
            lottieAnimationView.setAnimation("");
        }
        CompositeDisposable compositeDisposable = this.k;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.k = null;
        InterfaceC1726106ie interfaceC1726106ieLIZ = C1704906fE.LIZ();
        if (interfaceC1726106ieLIZ != null) {
            interfaceC1726106ieLIZ.LIZIZ(this);
        }
        ReplayCommentPresenter replayCommentPresenter = this.h;
        if (replayCommentPresenter != null) {
            replayCommentPresenter.LJFF();
        }
        InterfaceC1705106fG interfaceC1705106fG2 = this.o;
        if (interfaceC1705106fG2 != null && interfaceC1705106fG2.isDialogShowing() && (interfaceC1705106fG = this.o) != null) {
            interfaceC1705106fG.dismiss();
        }
        InterfaceC1705106fG interfaceC1705106fG3 = this.o;
        if (interfaceC1705106fG3 != null) {
            interfaceC1705106fG3.onDestroy();
        }
        this.o = null;
        InterfaceC1711406gH interfaceC1711406gHLIZIZ = ReplayRoomFragmentScopeUtil.LIZIZ();
        if (interfaceC1711406gHLIZIZ != null) {
            interfaceC1711406gHLIZIZ.LIZ(this);
        }
    }

    public final void Jg(boolean z) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLIZIZ;
        if (C1704806fD.LIZ(this.dataCenter) && (interfaceC1162204ZtLIZIZ = AnonymousClass0701.LIZIZ().LIZIZ(this.dataCenter)) != null) {
            interfaceC1162204ZtLIZIZ.setValue(Boolean.valueOf(!z));
        }
        PluginProperty<VideoResolutionItem> pluginProperty = AnonymousClass0731.LIZ;
        PluginProperty<Boolean> pluginProperty2 = AnonymousClass0731.LJII;
        Boolean boolValueOf = Boolean.valueOf(z);
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, boolValueOf);
    }

    @Override // X.AnonymousClass0753
    public final void kI0(C07SE c07se) {
        InterfaceC1162704Zy<IMessageManager> interfaceC1162704ZyJl1;
        IMessageManager value;
        this.j.LJFF = "";
        ReplayMessageTracer.LIZIZ("ReplayDanmakuInputWidget insert seek message manager");
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1162704ZyJl1 = replayDataContextLIZIZ.jl1()) != null && (value = interfaceC1162704ZyJl1.getValue()) != null) {
            value.insertMessage(c07se, true);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        FragmentActivity fragmentActivity;
        this.a = findViewById(R.id.root_view);
        this.b = (TextView) findViewById(R.id.tv_hint);
        this.c = findViewById(R.id._3_r_res_0x7f0ac49f);
        this.d = (LottieAnimationView) findViewById(R.id.j9a);
        this.e = (ImageView) findViewById(R.id.mum);
        Context context = this.context;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        this.f = fragmentActivity;
        this.h = new ReplayCommentPresenter();
        Object obj = this.dataCenter.get("log_enter_live_source", "");
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.i = (String) obj;
    }

    public final void Lg(int i) {
        String str;
        InterfaceC1702406ep<InterfaceC1732506jg> interfaceC1702406epEl1;
        InterfaceC1732506jg value;
        DataCenter dataCenter = this.dataCenter;
        if (i != 1 && i != 2) {
            str = "unknown";
        } else {
            str = "send_barrage";
        }
        ReplayCommentStatisticLog.LIZIZ(dataCenter, str);
        FragmentActivity fragmentActivity = this.f;
        if (fragmentActivity == null || Ig()) {
            return;
        }
        InterfaceC1819206xf interfaceC1819206xfLIZJ = C1704906fE.LIZJ();
        if (interfaceC1819206xfLIZJ != null && !interfaceC1819206xfLIZJ.LJIJ(this.dataCenter, PaidInteractEntry.CONTROL_ENTRY_DANMAKU)) {
            return;
        }
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter2 = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter2);
        if (replayDataContextLIZIZ != null && (interfaceC1702406epEl1 = replayDataContextLIZIZ.el1()) != null && (value = interfaceC1702406epEl1.getValue()) != null) {
            Boolean bool = Boolean.TRUE;
            if (value.LIZJ(bool, bool, true)) {
                return;
            }
        }
        if (this.j.LIZJ) {
            ReplayMessageTracer.LIZIZ("ReplayDanmakuInputWidget show input dialog failed due to banned");
            C1478810oTc.LIZ(fragmentActivity, R.string.__res_0x7f11adb8);
            return;
        }
        DataCenter dataCenter3 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
        Episode episodeLJI = DataCenterExtensionsKt.LJI(dataCenter3);
        if (episodeLJI == null) {
            return;
        }
        ReplayDanmakuInputDialog replayDanmakuInputDialog = new ReplayDanmakuInputDialog();
        DataCenter dataCenter4 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter4, "dataCenter");
        C1726806il c1726806il = this.j;
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        replayDanmakuInputDialog.setDialogParam(C1899907Pm.LIZ(i, episodeLJI, dataCenter4, c1726806il, ReplayRoomFragmentScopeUtil.LIZ(C1726006id.class).LJIIL(), new ALambdaS118S0110000_3(this, true, 1), new ALambdaS74S0110000_3(true, this, 5)));
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        replayDanmakuInputDialog.show(supportFragmentManager, "ReplayDanmakuInputWidget");
        C1724406iN.LIZLLL(this.dataCenter);
        C1724406iN.LIZIZ(this.dataCenter);
        ReplayMessageTracer.LIZIZ("ReplayDanmakuInputWidget show input dialog success");
    }

    @Override // X.AnonymousClass0753
    public final void e8(Exception exc) {
        int errorCode;
        if (exc instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) exc;
            errorCode = apiServerException.getErrorCode();
            if (AnonymousClass0701.LJIILIIL().LIZLLL() == errorCode) {
                if (isViewValid()) {
                    this.j.LIZJ = true;
                }
                C1478810oTc.LIZIZ(this.f, apiServerException.getPrompt());
            } else if (AnonymousClass0701.LJIILIIL().LIZIZ() == errorCode) {
                this.j.LJFF = "";
                C1478810oTc.LIZIZ(this.f, apiServerException.getPrompt());
            } else if (errorCode == AnonymousClass0701.LJIILIIL().LJFF()) {
                FragmentActivity fragmentActivity = this.f;
                if (!(fragmentActivity instanceof Activity)) {
                    fragmentActivity = null;
                }
                C1449730nii.LIZ(fragmentActivity, new InterfaceC1034210cuW() { // from class: X.06ic
                    @Override // X.InterfaceC1034210cuW
                    public final void LIZ(boolean z) {
                        if (this.LIZ.isViewValid() && z) {
                            this.LIZ.Lg(0);
                        }
                    }
                }, new View.OnClickListener() { // from class: X.06fd
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1707406fd.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1707406fd viewOnClickListenerC1707406fd, View view) {
                        viewOnClickListenerC1707406fd.getClass();
                        C1706406fT.LIZ().LIZIZ(view.getContext());
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1707406fd.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.ReplayDanmakuInputWidget$onMessageSendFailed$2", "com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_ReplayDanmakuInputWidget$onMessageSendFailed$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            } else {
                C1478810oTc.LIZIZ(this.f, apiServerException.getPrompt());
            }
            if (C1442720nXP.LIZIZ(apiServerException)) {
                C1724606iP.LIZ().LJFF(this.f, new ALambdaS886S0100000_2(this, 76));
            }
        } else {
            C1741306l6.LIZ(R.string.__res_0x7f11ad93);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ReplayDanmakuInputWidget unknown exception ");
            sb.append(exc);
            ReplayMessageTracer.LIZIZ(StringBuilderCache.release(sb));
            errorCode = -1;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ReplayDanmakuInputWidget send danmaku failed with error code: ");
        sb2.append(errorCode);
        ReplayMessageTracer.LIZIZ(StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        CompositeDisposable compositeDisposable;
        TextView textView;
        TextView textView2;
        LottieAnimationView lottieAnimationView;
        Episode episodeLIZ;
        IRoomAuthStatus roomAuthStatus;
        ViewGroup.LayoutParams layoutParams3;
        boolean z;
        int i2;
        Episode episodeLIZ2;
        IRoomAuthStatus roomAuthStatus2;
        C06YM c06ymProvideVSPlayerViewControlService;
        C06YQ c06yq;
        String str;
        if (this.f == null) {
            return;
        }
        ReplayCommentPresenter replayCommentPresenter = this.h;
        if (replayCommentPresenter != null) {
            replayCommentPresenter.LJI(this);
        }
        LottieAnimationView lottieAnimationView2 = this.d;
        if (lottieAnimationView2 != null) {
            ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
            AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C1726006id.class);
            if (!abstractC1711206gFLIZ.LJ() && !abstractC1711206gFLIZ.LJIIL()) {
                str = "vs_danmaku/images";
            } else {
                str = "vs_danmaku/images_landscape_opt";
            }
            lottieAnimationView2.setImageAssetsFolder(str);
        }
        ReplayFragmentScope replayFragmentScope2 = ReplayRoomFragmentScopeUtil.LIZ;
        C1726006id c1726006id = (C1726006id) ReplayRoomFragmentScopeUtil.LIZ(C1726006id.class);
        if (!c1726006id.LJ() && !c1726006id.LJIIL()) {
            i = c1726006id.LIZJ;
        } else {
            i = c1726006id.LIZLLL;
        }
        this.l = new C07HR(i);
        if (C1704806fD.LIZ(this.dataCenter)) {
            Jg(!C1704806fD.LIZIZ(this.dataCenter));
        }
        InterfaceC1711406gH interfaceC1711406gHLIZIZ = ReplayRoomFragmentScopeUtil.LIZIZ();
        if (interfaceC1711406gHLIZIZ != null) {
            interfaceC1711406gHLIZIZ.LIZLLL(this);
        }
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null && (c06ymProvideVSPlayerViewControlService = interfaceC1669606YxLJ.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            AbstractC1711206gF abstractC1711206gFLIZ2 = ReplayRoomFragmentScopeUtil.LIZ(C06NI.class);
            ViewGroup containerView = this.containerView;
            Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
            abstractC1711206gFLIZ2.getClass();
            if (abstractC1711206gFLIZ2.LJIIL()) {
                c06yq = new C06YQ(0.0f, containerView, null, PlayerViewControl.KEY.LandscapeDanmakuSend, PlayerViewControl.Style.HIDE, PlayerViewControl.Type.ALPHA, false, false, false);
            } else {
                c06yq = new C06YQ(0.0f, containerView, null, PlayerViewControl.KEY.LandscapeDanmakuSend, PlayerViewControl.Style.HIDE, PlayerViewControl.Type.BOTTOM, false, false, false);
            }
            c06ymProvideVSPlayerViewControlService.LIZIZ(c06yq);
        }
        TextView textView3 = this.b;
        if (textView3 != null) {
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null && (episodeLIZ2 = DataCenterExtensionsKt.LIZ(dataCenter)) != null && (roomAuthStatus2 = episodeLIZ2.getRoomAuthStatus()) != null && roomAuthStatus2.isEnableChat()) {
                z = true;
            } else {
                z = false;
            }
            TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZ;
            if (z) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            textView3.setVisibility(i2);
        }
        Boolean boolValueOf = null;
        if (((C1725806ib) ReplayRoomFragmentScopeUtil.LIZ(C1725806ib.class)).LJIILLIIL()) {
            View view = this.a;
            if (view != null) {
                view.setBackground(this.l);
            }
            TextView textView4 = this.b;
            if (textView4 != null) {
                textView4.setBackground(null);
            }
            View view2 = this.c;
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJIIIZ(view2);
            }
        } else {
            TextView textView5 = this.b;
            if (textView5 != null) {
                textView5.setBackground(this.l);
            }
            View view3 = this.a;
            if (view3 != null) {
                view3.setBackground(null);
            }
            View view4 = this.c;
            if (view4 != null) {
                UtilityKotlinExtentionsKt.LJII(view4);
            }
        }
        TextView textView6 = this.b;
        if (textView6 != null) {
            layoutParams = textView6.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        } else {
            layoutParams2 = null;
        }
        int i3 = -1;
        if (layoutParams2 != null) {
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null && !DataCenterExtensionsKt.LIZLLL(dataCenter2, true)) {
                layoutParams2.width = -2;
                layoutParams2.leftMargin = C1621630sBy.LIZJ(6.0f);
                layoutParams2.rightMargin = C1621630sBy.LIZJ(12.0f);
            } else {
                layoutParams2.width = -1;
                layoutParams2.leftMargin = 0;
                layoutParams2.rightMargin = C1621630sBy.LIZJ(0.0f);
            }
        }
        View view5 = this.a;
        if (view5 != null && (layoutParams3 = view5.getLayoutParams()) != null) {
            DataCenter dataCenter3 = this.dataCenter;
            if (dataCenter3 != null && !DataCenterExtensionsKt.LIZLLL(dataCenter3, true)) {
                i3 = -2;
            }
            layoutParams3.width = i3;
        }
        TextView textView7 = this.b;
        if (textView7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView7, new ACListenerS40S0100000_2(this, 573));
        }
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null && (episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter4)) != null && (roomAuthStatus = episodeLIZ.getRoomAuthStatus()) != null) {
            boolValueOf = Boolean.valueOf(roomAuthStatus.isEnableDanmaku());
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && (lottieAnimationView = this.d) != null) {
            UtilityKotlinExtentionsKt.LJIIJ(lottieAnimationView, false);
        }
        if (!((C1725806ib) ReplayRoomFragmentScopeUtil.LIZ(C1725806ib.class)).LJIILL(boolValueOf)) {
            ImageView imageView = this.e;
            if (imageView != null) {
                UtilityKotlinExtentionsKt.LJII(imageView);
            }
        } else {
            ImageView imageView2 = this.e;
            if (imageView2 != null) {
                UtilityKotlinExtentionsKt.LJIIIZ(imageView2);
            }
            ReplayCommentStatisticLog.LJFF(0, this.dataCenter);
            ImageView imageView3 = this.e;
            if (imageView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS41S0100000_3(this, 124));
            }
        }
        Kg(Ig(), false);
        LottieAnimationView lottieAnimationView3 = this.d;
        if (lottieAnimationView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(lottieAnimationView3, C1726206if.LIZ(new ALambdaS887S0100000_3(this, 297)));
        }
        if (this.f != null && (textView2 = this.b) != null) {
            textView2.setText("发个弹幕一起聊");
        }
        this.k = new CompositeDisposable();
        InterfaceC1726106ie interfaceC1726106ieLIZ = C1704906fE.LIZ();
        if (interfaceC1726106ieLIZ != null) {
            interfaceC1726106ieLIZ.LIZ(this);
        }
        ((InterfaceC918970Zue) C1696306dq.LIZ().followStateChanged().as(autoDispose())).LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 298), 163));
        Lc();
        ReplayCommentStatisticLog.LIZJ(this.dataCenter);
        ReplayCommentStatisticLog.LJ(this.dataCenter);
        if (AnonymousClass0701.LJIIIZ().LIZ() && (textView = this.b) != null) {
            TimonTransmit.android_view_View_postDelayed(textView, new Runnable() { // from class: X.06Z2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final ReplayDanmakuInputWidget replayDanmakuInputWidget = this.a;
                    TextView textView8 = replayDanmakuInputWidget.b;
                    if (textView8 != null) {
                        TimonTransmit.android_view_View_post(textView8, new Runnable() { // from class: X.06Z1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                WidgetInfo widgetInfo;
                                ReplayDanmakuInputWidget replayDanmakuInputWidget2 = replayDanmakuInputWidget;
                                TextView textView9 = replayDanmakuInputWidget2.b;
                                if (textView9 == null || replayDanmakuInputWidget2.isScreenPortrait() || (widgetInfo = replayDanmakuInputWidget.getWidgetInfo(ReplayBottomRightToolbarWidget.class)) == null) {
                                    return;
                                }
                                int[] iArr = new int[2];
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(textView9, iArr);
                                if (replayDanmakuInputWidget.isScreenPortrait()) {
                                    if (iArr[0] + textView9.getWidth() > widgetInfo.getLocationOnScreen()[0]) {
                                        C1669806Yz.LJFF(textView9, (widgetInfo.getLocationOnScreen()[0] - iArr[0]) + 30);
                                    }
                                } else {
                                    int contentViewWidth = widgetInfo.getLocationOnScreen()[0] + widgetInfo.getContentViewWidth();
                                    int i4 = iArr[0];
                                    if (contentViewWidth > i4) {
                                        C1669806Yz.LJFF(textView9, (((i4 + textView9.getWidth()) - widgetInfo.getLocationOnScreen()[0]) - widgetInfo.getContentViewWidth()) + 30);
                                    }
                                }
                                if (replayDanmakuInputWidget.isScreenPortrait()) {
                                    textView9.setPadding(0, 0, UtilityKotlinExtentionsKt.LIZJ(2), 0);
                                }
                            }
                        });
                    }
                }
            }, 100L);
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLIZIZ = AnonymousClass0701.LIZIZ().LIZIZ(this.dataCenter);
        if (interfaceC1162204ZtLIZIZ != null && (observableOnValueChanged = interfaceC1162204ZtLIZIZ.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 299), 163))) != null && (compositeDisposable = this.k) != null) {
            compositeDisposable.add(disposableSubscribe);
        }
    }

    public final void Kg(boolean z, boolean z2) {
        Drawable background;
        Drawable background2;
        TextView textView = this.b;
        if (textView == null) {
            return;
        }
        if (z) {
            LottieAnimationView lottieAnimationView = this.d;
            if (lottieAnimationView != null) {
                lottieAnimationView.setAnimation("vs_danmaku/vs_danmaku_close.json");
            }
            if (!z2) {
                textView.setAlpha(0.0f);
                ImageView imageView = this.e;
                if (imageView != null) {
                    imageView.setAlpha(0.0f);
                }
                ImageView imageView2 = this.e;
                if (imageView2 != null) {
                    UtilityKotlinExtentionsKt.LJII(imageView2);
                }
                ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
                if (((C1725806ib) ReplayRoomFragmentScopeUtil.LIZ(C1725806ib.class)).LJIILLIIL()) {
                    View view = this.a;
                    if (view != null && (background2 = view.getBackground()) != null) {
                        background2.setAlpha(0);
                    }
                    View view2 = this.c;
                    if (view2 != null) {
                        view2.setAlpha(0.0f);
                    }
                }
            } else {
                TextView textView2 = this.b;
                if (textView2 != null) {
                    int width = textView2.getWidth();
                    ValueAnimator duration = ValueAnimator.ofInt(width, width - UtilityKotlinExtentionsKt.LIZJ(100)).setDuration(500L);
                    duration.addUpdateListener(new AUListenerS191S0100000_3(this, 18));
                    ValueAnimator duration2 = ValueAnimator.ofInt(255, 0).setDuration(300L);
                    duration2.addUpdateListener(new AUListenerS210S0200000_3(textView2, this, 2));
                    AnimatorSet animatorSet = this.f6298m;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.f6298m = animatorSet2;
                    animatorSet2.playTogether(duration, duration2);
                    AnimatorSet animatorSet3 = this.f6298m;
                    if (animatorSet3 != null) {
                        TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.06ia
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                ImageView imageView3 = this.a.e;
                                if (imageView3 != null) {
                                    UtilityKotlinExtentionsKt.LJII(imageView3);
                                }
                            }
                        });
                    }
                    AnimatorSet animatorSet4 = this.f6298m;
                    if (animatorSet4 != null) {
                        animatorSet4.start();
                    }
                }
            }
            C07HR c07hr = this.l;
            if (c07hr != null) {
                c07hr.LIZJ = -1;
                c07hr.invalidateSelf();
            }
        } else {
            LottieAnimationView lottieAnimationView2 = this.d;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setAnimation("vs_danmaku/vs_danmaku_open.json");
            }
            if (!z2) {
                textView.setAlpha(1.0f);
                ImageView imageView3 = this.e;
                if (imageView3 != null) {
                    imageView3.setAlpha(1.0f);
                }
                ReplayFragmentScope replayFragmentScope2 = ReplayRoomFragmentScopeUtil.LIZ;
                if (((C1725806ib) ReplayRoomFragmentScopeUtil.LIZ(C1725806ib.class)).LJIILLIIL()) {
                    View view3 = this.a;
                    if (view3 != null && (background = view3.getBackground()) != null) {
                        background.setAlpha(this.g);
                    }
                    View view4 = this.c;
                    if (view4 != null) {
                        view4.setAlpha(1.0f);
                    }
                }
            } else {
                TextView textView3 = this.b;
                if (textView3 != null) {
                    int width2 = textView3.getWidth();
                    ValueAnimator duration3 = ValueAnimator.ofInt(width2 - UtilityKotlinExtentionsKt.LIZJ(100), width2).setDuration(500L);
                    duration3.addUpdateListener(new AUListenerS191S0100000_3(this, 17));
                    ValueAnimator duration4 = ValueAnimator.ofInt(0, 255).setDuration(300L);
                    duration4.setStartDelay(150L);
                    duration4.addUpdateListener(new AUListenerS210S0200000_3(textView3, this, 1));
                    AnimatorSet animatorSet5 = this.n;
                    if (animatorSet5 != null) {
                        animatorSet5.cancel();
                    }
                    AnimatorSet animatorSet6 = new AnimatorSet();
                    this.n = animatorSet6;
                    animatorSet6.playTogether(duration3, duration4);
                    AnimatorSet animatorSet7 = this.n;
                    if (animatorSet7 != null) {
                        TimonTransmit.android_animation_Animator_addListener(animatorSet7, new AnimatorListenerAdapter() { // from class: X.06iZ
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                C07HR c07hr2 = this.a.l;
                                if (c07hr2 != null) {
                                    c07hr2.LIZJ = -1;
                                    c07hr2.invalidateSelf();
                                }
                            }

                            /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onAnimationStart(android.animation.Animator r5) {
                                /*
                                    r4 = this;
                                    java.lang.String r0 = "animation"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                                    com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.ReplayDanmakuInputWidget r3 = r4.a
                                    r3.getClass()
                                    com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope r0 = com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil.LIZ
                                    java.lang.Class<X.06ib> r0 = X.C1725806ib.class
                                    X.06gF r2 = com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil.LIZ(r0)
                                    X.06ib r2 = (X.C1725806ib) r2
                                    com.bytedance.ies.sdk.widgets.DataCenter r0 = r3.dataCenter
                                    if (r0 == 0) goto L3d
                                    com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r0 = com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt.LIZ(r0)
                                    if (r0 == 0) goto L3d
                                    com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus r0 = r0.getRoomAuthStatus()
                                    if (r0 == 0) goto L3d
                                    boolean r1 = r0.isEnableDanmaku()
                                    r0 = 1
                                    if (r1 != r0) goto L3d
                                L2b:
                                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                                    boolean r0 = r2.LJIILL(r0)
                                    if (r0 == 0) goto L3c
                                    android.widget.ImageView r0 = r3.e
                                    if (r0 == 0) goto L3c
                                    com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt.LJIIIZ(r0)
                                L3c:
                                    return
                                L3d:
                                    r0 = 0
                                    goto L2b
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1725606iZ.onAnimationStart(android.animation.Animator):void");
                            }
                        });
                    }
                    AnimatorSet animatorSet8 = this.n;
                    if (animatorSet8 != null) {
                        animatorSet8.start();
                    }
                }
            }
        }
        LottieAnimationView lottieAnimationView3 = this.d;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.playAnimation();
        }
    }

    @Override // X.InterfaceC1726506ii
    public final void l6(int i, String source, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (i == 1) {
            return;
        }
        Kg(z, false);
    }
}
