package X;

import X.C0XNL;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.PullUpLayout;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TcK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C754730TcK extends PopupWindow implements InterfaceC839100Wp7 {
    public final FragmentActivity a;
    public final View b;
    public RelativeLayout c;
    public ImageView d;
    public PullUpLayout e;

    @Override // X.InterfaceC839100Wp7
    public final void LIZ() {
    }

    @Override // X.InterfaceC839100Wp7
    public final void LIZIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
    }

    public final void LIZJ() {
        if (this.a.isFinishing()) {
            return;
        }
        PullUpLayout pullUpLayout = this.e;
        Intrinsics.checkNotNull(pullUpLayout);
        pullUpLayout.LIZIZ();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.a.getWindow()), 48, 0, -UIUtils.getStatusBarHeight(C765500Tth.LIZIZ()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.liv248", "s", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        if (isShowing() && !this.a.isFinishing()) {
            PullUpLayout pullUpLayout = this.e;
            Intrinsics.checkNotNull(pullUpLayout);
            if (pullUpLayout.hasWindowFocus()) {
                PullUpLayout pullUpLayout2 = this.e;
                Intrinsics.checkNotNull(pullUpLayout2);
                pullUpLayout2.LIZ(0.0f, true);
            }
        }
        try {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                super.dismiss();
                return;
            }
            if (C1261570ipE.LIZIZ()) {
                C851540XLx.LIZ(this);
            }
            super.dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.liv248", "dis", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C754730TcK(FragmentActivity mFragmentActivity, String url) {
        super(mFragmentActivity);
        Intrinsics.checkNotNullParameter(mFragmentActivity, "mFragmentActivity");
        Intrinsics.checkNotNullParameter(url, "url");
        this.a = mFragmentActivity;
        Object systemService = C765500Tth.LIZIZ().getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.__res_0x7f0d1ff2, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.b = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rl_rootview);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.widget.RelativeLayout");
        this.c = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        AVFrescoHelper.bindImage((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.b3), url);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u72);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.widget.PullUpLayout");
        PullUpLayout pullUpLayout = (PullUpLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.e = pullUpLayout;
        Intrinsics.checkNotNull(pullUpLayout);
        pullUpLayout.c = this.c;
        PullUpLayout pullUpLayout2 = this.e;
        Intrinsics.checkNotNull(pullUpLayout2);
        pullUpLayout2.setPullUpListener(this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iv_close);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "null cannot be cast to non-null type android.widget.ImageView");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNull(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_tips), "null cannot be cast to non-null type android.widget.TextView");
        ImageView imageView = this.d;
        Intrinsics.checkNotNull(imageView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.LiveUploadFailedPopView$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, LiveUploadFailedPopView$initView$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(LiveUploadFailedPopView$initView$1 liveUploadFailedPopView$initView$1, View view) {
                String simpleName;
                liveUploadFailedPopView$initView$1.getClass();
                CreativeMonitorExperiment.LJII("publish_retry", AFLambdaS354S0000000_2.get$arr$(167));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(liveUploadFailedPopView$initView$1.a);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(liveUploadFailedPopView$initView$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.LiveUploadFailedPopView$initView$1", "com_ss_android_ugc_aweme_shortvideo_ui_LiveUploadFailedPopView$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        setBackgroundDrawable(new ColorDrawable(0));
        setContentView(viewInflate);
        setWidth(UIUtils.getScreenWidth(C765500Tth.LIZIZ()));
        setHeight(-2);
        setAnimationStyle(R.style.__res_0x7f120ae3);
    }
}
