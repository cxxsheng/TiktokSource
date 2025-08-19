package com.bytedance.android.live.liveinteract.voicechat.toolbar;

import X.AbstractC1128204Mr;
import X.C04QC;
import X.C078W;
import X.C07BP;
import X.C0C3E;
import X.C0C58;
import X.C0CID;
import X.C0Q6X;
import X.C0XNL;
import X.C1430690nE0;
import X.C1438100nPx;
import X.C1621630sBy;
import X.C1888507Lc;
import X.C2320471Fla;
import X.C289910BHu;
import X.C292570BSa;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C313830CBu;
import X.InterfaceC1162204Zt;
import X.InterfaceC309820ByT;
import Y.AConsumerS94S0100000_6;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.voicechat.toolbar.ToolbarInteractSceneBehavior;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class ToolbarInteractSceneBehavior implements C078W, Observer<KVData> {
    public final LifecycleOwner a;
    public View b;
    public boolean c;
    public boolean d;
    public Context e;
    public C1438100nPx f;
    public final CompositeDisposable g;
    public View h;
    public IRoom i;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    public final void LIZIZ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        View view = this.b;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4p__res_0x7f0ac739)) != null) {
            if (LiveInfraPluginProperties.LIZJ.LIZ().booleanValue()) {
                i = 0;
            } else {
                i = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        }
    }

    @Override // X.C078W
    public final void setAlpha(float f) {
        View view = this.b;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public ToolbarInteractSceneBehavior(LifecycleOwner mLifecycleOwner) {
        Intrinsics.checkNotNullParameter(mLifecycleOwner, "mLifecycleOwner");
        this.a = mLifecycleOwner;
        this.g = new CompositeDisposable();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarInteractSceneBehavior.class.getName());
            LIZ(this, view);
        }
    }

    public final void LIZJ(String str) {
        C1438100nPx c1438100nPx = this.f;
        if (c1438100nPx != null && c1438100nPx.LJII()) {
            c1438100nPx.LIZLLL();
        }
        View viewInflate = LayoutInflater.from(this.e).inflate(R.layout.__res_0x7f0d3c7b, (ViewGroup) null);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2hz_res_0x7f0ab94a);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.m7h);
        textView.setText(str);
        C1438100nPx c1438100nPx2 = new C1438100nPx(this.e);
        c1438100nPx2.d = viewInflate;
        c1438100nPx2.e = 0;
        c1438100nPx2.f6901m = 5L;
        c1438100nPx2.l = true;
        c1438100nPx2.LIZ();
        this.f = c1438100nPx2;
        View view = this.b;
        if (view != null) {
            c1438100nPx2.LJIIIIZZ(view, 1, 0, C1621630sBy.LIZJ(1.0f), C1621630sBy.LIZJ(-4.0f));
            if (this.c) {
                UIUtils.updateLayoutMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (int) (view.getX() + (view.getWidth() / 2)), -3, -3, -3);
            }
        }
    }

    @Override // X.C078W
    public final void qd(AbstractC1128204Mr command) {
        Intrinsics.checkNotNullParameter(command, "command");
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, command);
        if (command instanceof C07BP) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a6dc);
            Intrinsics.checkNotNull(strLJJIII);
            LIZJ(strLJJIII);
            View view = this.b;
            if (view != null) {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playSequentially(AnimatorUtilsKt.scaleAnimatorOf(view, 0.1f).setDuration(500L), AnimatorUtilsKt.scaleAnimatorOf(view, 1.0f).setDuration(500L));
                animatorSet.start();
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        KVData kVData = (KVData) obj;
        ViewGroup.LayoutParams layoutParams = null;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "data_video_talk_dot_with_number_show")) {
            String str = (String) kVData.getData();
            if (str == null) {
                str = "";
            }
            View view = this.h;
            if (view instanceof TextView) {
                textView = (TextView) view;
            } else {
                textView = null;
            }
            if (TextUtils.isEmpty(str)) {
                if (textView != null) {
                    textView.setVisibility(8);
                }
                LIZIZ();
                return;
            }
            if (textView != null) {
                textView.setText(str);
            }
            int measuredWidth = 0;
            if (textView != null) {
                textView.setVisibility(0);
            }
            View view2 = this.b;
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._4p__res_0x7f0ac739)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            if (!this.c) {
                return;
            }
            if (textView != null) {
                textView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                layoutParams = textView.getLayoutParams();
                if (layoutParams != null) {
                    if (textView != null) {
                        measuredWidth = textView.getMeasuredWidth();
                    }
                    layoutParams.width = measuredWidth;
                }
            }
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) layoutParams).gravity = 48;
            }
            if (textView == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        View view2 = this.b;
        if (view2 != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.kzx)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.h);
        }
        this.g.clear();
    }

    public static void LIZ(ToolbarInteractSceneBehavior toolbarInteractSceneBehavior, View v) {
        toolbarInteractSceneBehavior.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        HashMap map = new HashMap();
        map.put("action_type", "click");
        map.put("function_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkService().getFunctionType());
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_function_icon", map, IRoom.class);
        C0C58.LJIIL().LJJIFFI = "live_room_show";
        View view = toolbarInteractSceneBehavior.h;
        if (view != null) {
            view.setVisibility(8);
        }
        C0C3E c0c3eLIZ = C292570BSa.LIZ();
        if (c0c3eLIZ != null && c0c3eLIZ.LIZJ() == 8) {
            InterfaceC309820ByT.LJJJJL.getClass();
            InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
            if (interfaceC309820ByTLIZ != null && interfaceC309820ByTLIZ.r6()) {
                InterfaceC309820ByT interfaceC309820ByTLIZ2 = C313830CBu.LIZ();
                if (interfaceC309820ByTLIZ2 != null) {
                    interfaceC309820ByTLIZ2.showInviteAndPermitDialog(false, "room_mode_panel", -1);
                }
            } else {
                C0C3E c0c3eLIZ2 = C292570BSa.LIZ();
                if (c0c3eLIZ2 != null) {
                    c0c3eLIZ2.qh();
                }
            }
        } else {
            C0C3E c0c3eLIZ3 = C292570BSa.LIZ();
            if (c0c3eLIZ3 != null) {
                c0c3eLIZ3.Xg(true);
            }
        }
        LivePluginSPIManager.LJFF.getClass();
        C2320471Fla c2320471Fla = (C2320471Fla) LivePluginSPIManager.LIZLLL(IMiddlewareBroadcastService.class);
        c2320471Fla.LJ(new C04QC<IMiddlewareBroadcastService>() { // from class: X.0C6J
            @Override // X.C04QC
            public final void onSuccess(IMiddlewareBroadcastService iMiddlewareBroadcastService, String track) {
                IMiddlewareBroadcastService service = iMiddlewareBroadcastService;
                Intrinsics.checkNotNullParameter(service, "service");
                Intrinsics.checkNotNullParameter(track, "track");
                service.justReportRoomEvent(9, 0L, 19, "");
            }
        });
        c2320471Fla.LIZ.LIZ();
        c2320471Fla.LJI();
        c2320471Fla.requireByUser("ToolbarInteractSceneBehavior");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + toolbarInteractSceneBehavior.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.to.ToolbarInteractSceneBehavior", "com_bytedance_android_live_liveinteract_voicechat_toolbar_ToolbarInteractSceneBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        View view2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJl1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        FrameLayout frameLayout;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = view;
        this.e = view.getContext();
        this.c = DataCenterMiddlewareExKt.middlewareCommon(dataCenter).isAnchor();
        if (C309360Bxj.LIZJ() && C309430Bxq.LJIIL()) {
            if (C309430Bxq.LJ() == 0 && LinkPanelUtilKt.LIZLLL() == 0) {
                dataCenter.observe("data_video_talk_dot_with_number_show", this);
            }
            LIZIZ();
            Context context = this.e;
            if (context != null) {
                frameLayout = new FrameLayout(context);
            } else {
                frameLayout = null;
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C1621630sBy.LIZJ(28.0f), C1621630sBy.LIZJ(14.0f));
            layoutParams.leftMargin = C1621630sBy.LIZJ(22.0f);
            layoutParams.setMarginStart(C1621630sBy.LIZJ(22.0f));
            layoutParams.topMargin = C1621630sBy.LIZJ(-6.0f);
            View view3 = this.b;
            if (view3 != null) {
                viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.kzx);
                if (viewGroup != null) {
                    UtilityKotlinExtentionsKt.LJIL(viewGroup);
                    viewGroup.addView(frameLayout, layoutParams);
                }
            } else {
                viewGroup = null;
            }
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            TextView textView = new TextView(this.e);
            textView.setGravity(17);
            textView.setTextSize(9.0f);
            textView.setTypeface(textView.getTypeface(), 1);
            textView.setPadding(C1621630sBy.LIZJ(5.0f), 0, C1621630sBy.LIZJ(5.0f), 0);
            textView.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086f84));
            this.h = textView;
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, C1621630sBy.LIZJ(14.0f));
            layoutParams2.gravity = 17;
            if ((frameLayout instanceof ViewGroup) && frameLayout != null) {
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                frameLayout.addView(this.h, layoutParams2);
            }
            if (viewGroup != null) {
                viewGroup.setClipChildren(false);
                viewGroup.setClipToPadding(false);
            }
            View view4 = this.b;
            if ((view4 instanceof ViewGroup) && (viewGroup3 = (ViewGroup) view4) != null) {
                viewGroup3.setClipChildren(false);
            }
            View view5 = this.b;
            if ((view5 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view5) != null) {
                viewGroup2.setClipToPadding(false);
            }
            View view6 = this.h;
            if (view6 != null) {
                view6.setVisibility(8);
            }
        }
        IRoom iRoom = (IRoom) dataCenter.get("data_enter_room", (String) null);
        this.i = iRoom;
        if (iRoom == null) {
            this.i = (IRoom) dataCenter.get("data_room", (String) null);
        }
        PluginProperty<String> pluginProperty = LiveInfraPluginProperties.LIVE_START_SOURCE;
        if (TextUtils.equals(pluginProperty.LIZ(), ProfileManager.VERSION)) {
            C289910BHu.LJ(pluginProperty, "");
            this.d = true;
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0C6K
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ToolbarInteractSceneBehavior toolbarInteractSceneBehavior = this.a;
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119361);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    toolbarInteractSceneBehavior.LIZJ(strLJJIII);
                }
            });
        }
        if (!this.d && C0Q6X.LJ() && this.c) {
            PluginProperty<Boolean> pluginProperty2 = LiveInfraPluginProperties.INTERACT_AUDIENCE_TIPS_SHOW;
            if (!pluginProperty2.LIZ().booleanValue()) {
                C289910BHu.LJ(pluginProperty2, Boolean.TRUE);
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0C6L
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ToolbarInteractSceneBehavior toolbarInteractSceneBehavior = this.a;
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119ac9);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                        toolbarInteractSceneBehavior.LIZJ(strLJJIII);
                    }
                });
            }
        }
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null && (interfaceC1162204ZtJl1 = interactiveSongContextLIZIZ.jl1()) != null && (observableOnValueChanged = interfaceC1162204ZtJl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(149), 210))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.g);
        }
        View view7 = this.b;
        if (view7 != null) {
            TimonTransmit.android_view_View_post(view7, new Runnable() { // from class: X.0BSF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HashMap map = new HashMap();
                    map.put("action_type", "show");
                    map.put("function_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkService().getFunctionType());
                    MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_function_icon", map, IRoom.class);
                }
            });
        }
        if (DataCenterMiddlewareExKt.getMiddlewareLiveMode(dataCenter) == LiveMode.AUDIO) {
            this.g.add(RxBus.LIZJ().LIZIZ(C1430690nE0.class).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 439), 210)));
        }
        if (C309360Bxj.LJ()) {
            InterfaceC309820ByT.LJJJJL.getClass();
            InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
            if (interfaceC309820ByTLIZ != null && interfaceC309820ByTLIZ.r6() && (view2 = this.b) != null) {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ObjectAnimator.ofFloat(view2, "scaleX", 0.0f, 1.0f).setDuration(300L), ObjectAnimator.ofFloat(view2, "scaleY", 0.0f, 1.0f).setDuration(300L), ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 0.8f).setDuration(300L));
                animatorSet.start();
            }
        }
    }
}
