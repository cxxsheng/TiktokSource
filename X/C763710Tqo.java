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
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.PullUpLayout;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.widgetcompat.RemoteImageView;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Tqo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C763710Tqo extends PopupWindow implements InterfaceC839100Wp7 {
    public final Activity a;
    public final String b;
    public final String c;
    public RemoteImageView d;
    public LinearLayout e;
    public final RunnableC763730Tqq f;
    public final int g;
    public PullUpLayout h;
    public boolean i;
    public TextView j;
    public long k;

    @Override // X.InterfaceC839100Wp7
    public final void LIZ() {
    }

    @Override // X.InterfaceC839100Wp7
    public final void LIZIZ() {
        this.i = false;
        LIZLLL();
    }

    public final PullUpLayout LIZJ() {
        PullUpLayout pullUpLayout = this.h;
        if (pullUpLayout != null) {
            return pullUpLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pullUpLayout");
        return null;
    }

    public final void LIZLLL() {
        if (isShowing() && !this.i) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.cha24", "odis", "java/lang/Exception", ProfileManager.VERSION);
                ToolsLogUtil.e(C0GHI.LIZIZ, e);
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
                this.k = System.currentTimeMillis() + this.g;
                PullUpLayout pullUpLayoutLIZJ2 = LIZJ();
                Intrinsics.checkNotNull(pullUpLayoutLIZJ2);
                TimonTransmit.android_view_View_postDelayed(pullUpLayoutLIZJ2, this.f, this.g);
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.cha24", "s", "android/view/WindowManager$BadTokenException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                CreativeMonitorExperiment.LJII("replace_music_finish_toast_show", new ALambdaS902S0100000_18(this, 189));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C763710Tqo(Activity mContext, String aid, String str, String newMusicId) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(newMusicId, "newMusicId");
        this.a = mContext;
        this.b = aid;
        this.c = newMusicId;
        this.g = ReportExperiment.REPORT_RANDOM_MAX;
        RemoteImageView remoteImageView = null;
        setContentView(LayoutInflater.from(mContext).inflate(R.layout.__res_0x7f0d1f04, (ViewGroup) null));
        View contentView = getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.m6y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RemoteImageView remoteImageView2 = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(remoteImageView2, "<set-?>");
        this.d = remoteImageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.rl_rootview);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.e = linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.u72);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        PullUpLayout pullUpLayout = (PullUpLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullParameter(pullUpLayout, "<set-?>");
        this.h = pullUpLayout;
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._21__res_0x7f0abc7e);
        PullUpLayout pullUpLayoutLIZJ = LIZJ();
        LinearLayout linearLayout2 = this.e;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            linearLayout2 = null;
        }
        pullUpLayoutLIZJ.c = linearLayout2;
        LIZJ().setPullUpListener(this);
        LinearLayout linearLayout3 = this.e;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            linearLayout3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, new FrameLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout4 = this.e;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            linearLayout4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout4, new ACListenerS46S0100000_9(this, 37));
        if (str != null) {
            RemoteImageView remoteImageView3 = this.d;
            if (remoteImageView3 != null) {
                remoteImageView = remoteImageView3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("mImage");
            }
            AVFrescoHelper.bindImage(remoteImageView, str);
        }
        LIZJ().setInternalTouchEventListener(new InterfaceC763780Tqv() { // from class: X.0Tqp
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
                    C763710Tqo c763710Tqo = this.LIZ;
                    c763710Tqo.i = false;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C763710Tqo c763710Tqo2 = this.LIZ;
                    c763710Tqo.k = jCurrentTimeMillis + c763710Tqo2.g;
                    RunnableC763730Tqq runnableC763730Tqq = c763710Tqo2.f;
                    if (runnableC763730Tqq != null) {
                        runnableC763730Tqq.a = false;
                    }
                    LinearLayout linearLayout5 = c763710Tqo2.e;
                    if (linearLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                        linearLayout5 = null;
                    }
                    TimonTransmit.android_view_View_postDelayed(linearLayout5, this.LIZ.f, r0.g);
                    return;
                }
                C763710Tqo c763710Tqo3 = this.LIZ;
                c763710Tqo3.i = true;
                RunnableC763730Tqq runnableC763730Tqq2 = c763710Tqo3.f;
                if (runnableC763730Tqq2 == null) {
                    return;
                }
                runnableC763730Tqq2.a = true;
            }
        });
        if (C763740Tqr.LIZ()) {
            TextView textView = this.j;
            if (textView != null) {
                textView.setText(R.string.__res_0x7f115fb3);
            }
        } else {
            TextView textView2 = this.j;
            if (textView2 != null) {
                textView2.setText(R.string.__res_0x7f115fb1);
            }
        }
        this.f = new RunnableC763730Tqq(this);
        setBackgroundDrawable(new ColorDrawable(0));
        setContentView(getContentView());
        setWidth(UIUtils.getScreenWidth(mContext));
        setHeight(-2);
        update();
        setAnimationStyle(R.style.__res_0x7f120ae3);
    }
}
