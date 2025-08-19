package X;

import Y.ACListenerS46S0100000_9;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.PullUpLayout;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.widgetcompat.RemoteImageView;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Tqk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C763670Tqk extends PopupWindow implements InterfaceC839100Wp7 {
    public final Activity a;
    public final String b;
    public RemoteImageView c;
    public LinearLayout d;
    public final RunnableC763690Tqm e;
    public final int f;
    public PullUpLayout g;
    public boolean h;
    public View i;
    public View j;
    public LinearLayout k;
    public long l;

    @Override // X.InterfaceC839100Wp7
    public final void LIZ() {
    }

    @Override // X.InterfaceC839100Wp7
    public final void LIZIZ() {
        this.h = false;
        LIZLLL();
    }

    public final PullUpLayout LIZJ() {
        PullUpLayout pullUpLayout = this.g;
        if (pullUpLayout != null) {
            return pullUpLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pullUpLayout");
        return null;
    }

    public final void LIZLLL() {
        if (isShowing() && !this.h) {
            try {
                Activity activity = this.a;
                if (activity != null) {
                    Intrinsics.checkNotNull(activity);
                    if (!activity.isFinishing()) {
                        PullUpLayout pullUpLayoutLIZJ = LIZJ();
                        Intrinsics.checkNotNull(pullUpLayoutLIZJ);
                        pullUpLayoutLIZJ.LIZ(0.0f, true);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.liv222", "odis", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void LJ() {
        PullUpLayout pullUpLayoutLIZJ = LIZJ();
        Intrinsics.checkNotNull(pullUpLayoutLIZJ);
        pullUpLayoutLIZJ.LIZIZ();
        Activity activity = this.a;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            if (!activity.isFinishing() && !isShowing()) {
                this.l = System.currentTimeMillis() + this.f;
                PullUpLayout pullUpLayoutLIZJ2 = LIZJ();
                Intrinsics.checkNotNull(pullUpLayoutLIZJ2);
                TimonTransmit.android_view_View_postDelayed(pullUpLayoutLIZJ2, this.e, this.f);
                if (getContentView().getParent() != null) {
                    ViewParent parent = getContentView().getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, getContentView());
                }
                try {
                    Activity activity2 = this.a;
                    Intrinsics.checkNotNull(activity2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity2.getWindow()), 48, 0, -UIUtils.getStatusBarHeight(this.a));
                } catch (WindowManager.BadTokenException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.liv222", "s", "android/view/WindowManager$BadTokenException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C763670Tqk(FragmentActivity mContext, String aid, String url) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(url, "url");
        this.a = mContext;
        this.b = aid;
        this.f = ReportExperiment.REPORT_RANDOM_MAX;
        LinearLayout linearLayout = null;
        setContentView(LayoutInflater.from(mContext).inflate(R.layout.__res_0x7f0d227f, (ViewGroup) null));
        View contentView = getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.m6y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RemoteImageView remoteImageView = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(remoteImageView, "<set-?>");
        this.c = remoteImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.rl_rootview);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        LinearLayout linearLayout2 = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(linearLayout2, "<set-?>");
        this.d = linearLayout2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.u72);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        PullUpLayout pullUpLayout = (PullUpLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullParameter(pullUpLayout, "<set-?>");
        this.g = pullUpLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.msn);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._1z6_res_0x7f0ab5dd);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.pfl);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.otg);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.pdi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        LinearLayout linearLayout3 = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        Intrinsics.checkNotNullParameter(linearLayout3, "<set-?>");
        this.k = linearLayout3;
        PullUpLayout pullUpLayoutLIZJ = LIZJ();
        LinearLayout linearLayout4 = this.d;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            linearLayout4 = null;
        }
        pullUpLayoutLIZJ.c = linearLayout4;
        LIZJ().setPullUpListener(this);
        LinearLayout linearLayout5 = this.d;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            linearLayout5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout5, new FrameLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout6 = this.d;
        if (linearLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            linearLayout6 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout6, new ACListenerS46S0100000_9(this, 36));
        RemoteImageView remoteImageView2 = this.c;
        if (remoteImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mImage");
            remoteImageView2 = null;
        }
        AVFrescoHelper.bindImage(remoteImageView2, url);
        LIZJ().setInternalTouchEventListener(new InterfaceC763780Tqv() { // from class: X.0Tql
            @Override // X.InterfaceC763780Tqv
            public final void onTouchEvent(MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action == 2) {
                            this.LIZ.h = true;
                            return;
                        }
                        return;
                    }
                    C763670Tqk c763670Tqk = this.LIZ;
                    c763670Tqk.h = false;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C763670Tqk c763670Tqk2 = this.LIZ;
                    c763670Tqk.l = jCurrentTimeMillis + c763670Tqk2.f;
                    RunnableC763690Tqm runnableC763690Tqm = c763670Tqk2.e;
                    if (runnableC763690Tqm != null) {
                        runnableC763690Tqm.a = false;
                    }
                    LinearLayout linearLayout7 = c763670Tqk2.d;
                    if (linearLayout7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                        linearLayout7 = null;
                    }
                    TimonTransmit.android_view_View_postDelayed(linearLayout7, this.LIZ.e, r0.f);
                    return;
                }
                C763670Tqk c763670Tqk3 = this.LIZ;
                c763670Tqk3.h = true;
                RunnableC763690Tqm runnableC763690Tqm2 = c763670Tqk3.e;
                if (runnableC763690Tqm2 == null) {
                    return;
                }
                runnableC763690Tqm2.a = true;
            }
        });
        LinearLayout linearLayout7 = this.k;
        if (linearLayout7 != null) {
            linearLayout = linearLayout7;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("llBg");
        }
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f080e09);
        this.e = new RunnableC763690Tqm(this);
        setBackgroundDrawable(new ColorDrawable(0));
        setContentView(getContentView());
        setWidth(UIUtils.getScreenWidth(mContext));
        setHeight(-2);
        update();
        setAnimationStyle(R.style.__res_0x7f120ae3);
    }
}
