package X;

import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.widget.PullUpLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemeModel;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creative.PublishModel;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Tqc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C763590Tqc extends PopupWindow implements InterfaceC839100Wp7 {
    public final Activity a;
    public final boolean b;
    public final BaseShortVideoContext c;
    public final EditAwemeModel d;
    public final Aweme e;
    public final PullUpLayout f;
    public final SimpleDraweeView g;
    public final FrameLayout h;
    public final ImageView i;
    public final TextView j;
    public final TextView k;
    public final ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final RunnableC763610Tqe f2291m;
    public final int n;
    public long o;
    public boolean p;

    @Override // X.InterfaceC839100Wp7
    public final void LIZ() {
    }

    @Override // X.InterfaceC839100Wp7
    public final void LIZIZ() {
        this.p = false;
        LIZJ();
    }

    public final void LIZJ() {
        if (isShowing() && !this.p) {
            try {
                if (!this.a.isFinishing()) {
                    this.f.LIZ(0.0f, true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.upd.edi22", "odis", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LJ() {
        this.f.LIZIZ();
        if (this.a.isFinishing() || isShowing()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = this.n;
        this.o = jCurrentTimeMillis + i;
        if (this.b) {
            TimonTransmit.android_view_View_postDelayed(this.f, this.f2291m, i);
        }
        if (this.f.getParent() != null) {
            ViewParent parent = this.f.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.f);
        }
        try {
            LIZLLL();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.a.getWindow()), 48, 0, -UIUtils.getStatusBarHeight(this.a));
        } catch (WindowManager.BadTokenException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.upd.edi22", "s", "android/view/WindowManager$BadTokenException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LIZLLL() {
        String coverImagePath;
        PublishModel publishModel;
        if (this.b) {
            this.k.setVisibility(8);
            this.l.setVisibility(8);
            ImageView imageView = this.i;
            imageView.setBackground(ContextCompat.getDrawable(this.a, R.drawable.__res_0x7f08591d));
            imageView.setImageResource(R.drawable.__res_0x7f08591b);
            this.j.setText(this.a.getString(R.string.__res_0x7f1129c7));
        } else {
            this.k.setVisibility(0);
            this.l.setVisibility(0);
            ImageView imageView2 = this.i;
            imageView2.setBackground(ContextCompat.getDrawable(this.a, R.drawable.__res_0x7f0806ed));
            imageView2.setImageResource(R.drawable.__res_0x7f0806c7);
            this.j.setText(this.a.getString(R.string.__res_0x7f1129c3));
        }
        FrameLayout frameLayout = this.h;
        frameLayout.setOutlineProvider(new C834480Whf((int) UIUtils.dip2Px(this.a, 2.0f)));
        frameLayout.setClipToOutline(true);
        int iDip2Px = (int) UIUtils.dip2Px(this.a, 48.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(this.a, 62.0f);
        BaseShortVideoContext baseShortVideoContext = this.c;
        if (baseShortVideoContext == null || (publishModel = baseShortVideoContext.getPublishModel()) == null || (coverImagePath = publishModel.getCoverImagePath()) == null) {
            coverImagePath = "";
        }
        if (FileUtils.LIZJ(coverImagePath)) {
            AVFrescoHelper.bindImage(this.g, Uri.fromFile(new File(coverImagePath)).toString(), iDip2Px, iDip2Px2);
            return;
        }
        UrlModel urlModelLIZIZ = C749750TMk.LIZIZ(this.e.getVideo());
        if (urlModelLIZIZ == null) {
            return;
        }
        AVFrescoHelper.bindImage(this.g, urlModelLIZIZ, iDip2Px, iDip2Px2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C763590Tqc(Activity activity, Aweme aweme, BaseShortVideoContext baseShortVideoContext, EditAwemeModel editAwemeModel, boolean z) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.a = activity;
        this.b = z;
        this.c = baseShortVideoContext;
        this.d = editAwemeModel;
        this.e = aweme;
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d0f46, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.widget.PullUpLayout");
        PullUpLayout pullUpLayout = (PullUpLayout) viewInflate;
        this.f = pullUpLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pullUpLayout, R.id.lpe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.b3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.i20);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.h = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.k1b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.i = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.tv_tips);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.j = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._218_res_0x7f0abc7c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.k = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.l = imageView;
        this.f2291m = new RunnableC763610Tqe(this);
        this.n = ReportExperiment.REPORT_RANDOM_MAX;
        pullUpLayout.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        pullUpLayout.setPullUpListener(this);
        pullUpLayout.setInternalTouchEventListener(new InterfaceC763780Tqv() { // from class: X.0Tqd
            @Override // X.InterfaceC763780Tqv
            public final void onTouchEvent(MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action == 2) {
                            this.LIZ.p = true;
                            return;
                        }
                        return;
                    }
                    C763590Tqc c763590Tqc = this.LIZ;
                    c763590Tqc.p = false;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C763590Tqc c763590Tqc2 = this.LIZ;
                    int i = c763590Tqc2.n;
                    c763590Tqc.o = jCurrentTimeMillis + i;
                    RunnableC763610Tqe runnableC763610Tqe = c763590Tqc2.f2291m;
                    runnableC763610Tqe.a = false;
                    TimonTransmit.android_view_View_postDelayed(c763590Tqc2.f, runnableC763610Tqe, i);
                    return;
                }
                C763590Tqc c763590Tqc3 = this.LIZ;
                c763590Tqc3.p = true;
                c763590Tqc3.f2291m.a = true;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 3988));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 3989));
        setBackgroundDrawable(new ColorDrawable(0));
        setContentView(pullUpLayout);
        setWidth(UIUtils.getScreenWidth(activity));
        setHeight(-2);
        update();
        setAnimationStyle(R.style.__res_0x7f120ae3);
    }
}
