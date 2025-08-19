package X;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.widget.PullUpLayout;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.publish.ui.CanShowPopupWindow;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Tqg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class ViewOnClickListenerC763630Tqg extends PopupWindow implements View.OnClickListener, CanShowPopupWindow, InterfaceC839100Wp7 {
    public final Activity a;
    public final int b;
    public final View.OnClickListener c;
    public final int d;
    public final View e;
    public TextView f;
    public RemoteImageView g;
    public PullUpLayout h;
    public boolean i;
    public long j;
    public final RunnableC763650Tqi k;
    public LinearLayout l;

    @Override // X.InterfaceC839100Wp7
    public final void LIZ() {
    }

    @Override // X.InterfaceC839100Wp7
    public final void LIZIZ() {
        this.i = false;
        LIZLLL();
    }

    public final void LIZLLL() {
        if (isShowing() && !this.i) {
            try {
                Activity activity = this.a;
                if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                    PullUpLayout pullUpLayout = this.h;
                    if (pullUpLayout != null) {
                        pullUpLayout.LIZ(0.0f, true);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.qui4", "odis", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.publish.ui.CanShowPopupWindow
    public final void show() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        CreativeMonitorExperiment.LJII("fast_save_notice", new ALambdaS902S0100000_18(this, 207));
        Object systemService = C765500Tth.LIZIZ().getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (accessibilityManager.isTouchExplorationEnabled() & accessibilityManager.isEnabled()) {
            CreativeStyleToastFactory.LIZLLL(C765500Tth.LIZIZ(), C765500Tth.LIZIZ().getResources().getString(R.string.__res_0x7f11775f), CreativeStyleToastFactory.ToastScene.PUBLISH);
        }
        PullUpLayout pullUpLayout = this.h;
        if (pullUpLayout != null) {
            pullUpLayout.LIZIZ();
        }
        Activity activity = this.a;
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed() && !isShowing()) {
            this.j = System.currentTimeMillis() + this.d;
            PullUpLayout pullUpLayout2 = this.h;
            Intrinsics.checkNotNull(pullUpLayout2);
            TimonTransmit.android_view_View_postDelayed(pullUpLayout2, this.k, this.d);
            if (this.e.getParent() != null) {
                ViewParent parent = this.e.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.e);
            }
            Activity activity2 = this.a;
            if (activity2 != null && (window = activity2.getWindow()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 48, 0, -UIUtils.getStatusBarHeight(C765500Tth.LIZIZ()));
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZJ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC763630Tqg.class.getName());
            LIZJ(this, view);
        }
    }

    public static void LIZJ(ViewOnClickListenerC763630Tqg viewOnClickListenerC763630Tqg, View view) {
        viewOnClickListenerC763630Tqg.getClass();
        CreativeMonitorExperiment.LJII("fast_save_notice", new ALambdaS902S0100000_18(viewOnClickListenerC763630Tqg, 206));
        String simpleName = null;
        if (viewOnClickListenerC763630Tqg.b == 2 && viewOnClickListenerC763630Tqg.a != null) {
            InterfaceC751460TSz interfaceC751460TSzDraftBoxService = AVServiceImpl.LIZIZ().draftBoxService();
            Activity activity = viewOnClickListenerC763630Tqg.a;
            if (activity != null) {
                interfaceC751460TSzDraftBoxService.enterDraftBoxPage(activity, null);
            }
        }
        View.OnClickListener onClickListener = viewOnClickListenerC763630Tqg.c;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        viewOnClickListenerC763630Tqg.LIZLLL();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC763630Tqg.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.qui4", "com_ss_android_ugc_aweme_shortvideo_ui_QuickSaveSuccessPopView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ViewOnClickListenerC763630Tqg(int i, Activity activity, View.OnClickListener onClickListener) {
        super(activity);
        this.a = activity;
        this.b = i;
        this.c = onClickListener;
        this.d = ReportExperiment.REPORT_RANDOM_MAX;
        Object systemService = C765500Tth.LIZIZ().getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.__res_0x7f0d33ca, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.e = viewInflate;
        this.l = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rl_rootview);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3h__res_0x7f0abfa6);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.m6y);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.ui.RemoteImageView");
        RemoteImageView remoteImageView = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.g = remoteImageView;
        if (remoteImageView != null) {
            remoteImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.pdi);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._13__res_0x7f0ab684);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u72);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.widget.PullUpLayout");
        PullUpLayout pullUpLayout = (PullUpLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.h = pullUpLayout;
        if (pullUpLayout != null) {
            pullUpLayout.c = this.l;
            pullUpLayout.setPullUpListener(this);
        }
        PullUpLayout pullUpLayout2 = this.h;
        if (pullUpLayout2 != null) {
            pullUpLayout2.setInternalTouchEventListener(new InterfaceC763780Tqv() { // from class: X.0Tqh
                @Override // X.InterfaceC763780Tqv
                public final void onTouchEvent(MotionEvent motionEvent) {
                    int action = motionEvent.getAction();
                    if (action != 0) {
                        if (action != 1) {
                            if (action == 2) {
                                this.LIZ.i = true;
                                return;
                            }
                            return;
                        }
                        ViewOnClickListenerC763630Tqg viewOnClickListenerC763630Tqg = this.LIZ;
                        viewOnClickListenerC763630Tqg.i = false;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ViewOnClickListenerC763630Tqg viewOnClickListenerC763630Tqg2 = this.LIZ;
                        viewOnClickListenerC763630Tqg.j = jCurrentTimeMillis + viewOnClickListenerC763630Tqg2.d;
                        RunnableC763650Tqi runnableC763650Tqi = viewOnClickListenerC763630Tqg2.k;
                        Intrinsics.checkNotNull(runnableC763650Tqi);
                        runnableC763650Tqi.a = false;
                        ViewOnClickListenerC763630Tqg viewOnClickListenerC763630Tqg3 = this.LIZ;
                        LinearLayout linearLayout = viewOnClickListenerC763630Tqg3.l;
                        if (linearLayout == null) {
                            return;
                        }
                        TimonTransmit.android_view_View_postDelayed(linearLayout, viewOnClickListenerC763630Tqg3.k, viewOnClickListenerC763630Tqg3.d);
                        return;
                    }
                    ViewOnClickListenerC763630Tqg viewOnClickListenerC763630Tqg4 = this.LIZ;
                    viewOnClickListenerC763630Tqg4.i = true;
                    RunnableC763650Tqi runnableC763650Tqi2 = viewOnClickListenerC763630Tqg4.k;
                    if (runnableC763650Tqi2 == null) {
                        return;
                    }
                    runnableC763650Tqi2.a = true;
                }
            });
        }
        setBackgroundDrawable(new ColorDrawable(0));
        this.k = new RunnableC763650Tqi(this);
        setContentView(viewInflate);
        setWidth(UIUtils.getScreenWidth(C765500Tth.LIZIZ()));
        setHeight(-2);
        update();
        setAnimationStyle(R.style.__res_0x7f120ae3);
    }
}
