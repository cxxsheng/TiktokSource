package X;

import Y.AUListenerS0S0100002_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.specact.mesentra.LoadingWebPageActivity;
import com.ss.android.ugc.aweme.specact.mesentra.MessageEntranceManager;
import com.ss.android.ugc.aweme.specact.mesentra.MsgHeaderUEAb;
import com.ss.android.ugc.aweme.specact.mesentra.mf.MultiFestivalActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1ATV, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ATV implements InterfaceC2348861GqH {
    public C2184181ATl a;
    public View b;
    public SmartImageView c;
    public DmtTextView d;
    public FrameLayout e;
    public SmartImageView f;
    public View g;
    public DmtTextView h;
    public View i;
    public C1ATS j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4576m;
    public final float n;
    public final float o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public final int f4577t;
    public final long u;
    public final float v;
    public final List<C1ATZ> w;
    public final float x;
    public boolean y;
    public ValueAnimator z;

    @Override // X.InterfaceC2348861GqH
    public final void LJI() {
    }

    @Override // X.InterfaceC2348861GqH
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC2348861GqH
    public final void LJIIJJI() {
    }

    @Override // X.InterfaceC2348861GqH
    public final void LJIIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC2348861GqH
    public final float LIZIZ() {
        return this.n;
    }

    @Override // X.InterfaceC2348861GqH
    public final int LJIILLIIL() {
        return this.q;
    }

    @Override // X.InterfaceC2348861GqH
    public final float LJFF() {
        return ((C1ATY) MsgHeaderUEAb.LIZIZ.getValue()).LIZ();
    }

    @Override // X.InterfaceC2348861GqH
    public final void LIZ() {
        DmtTextView dmtTextView = this.h;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(4);
        }
        this.y = false;
        Iterator<C1ATZ> it = this.w.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    @Override // X.InterfaceC2348861GqH
    public final void LJII() {
        String strLIZ;
        C2184181ATl c2184181ATl = MessageEntranceManager.LJIILIIL;
        if (c2184181ATl != null && (strLIZ = c2184181ATl.LIZ()) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("activity_id", strLIZ);
            eventMapBuilderNewBuilder.appendParam("show_type", LiveAudienceAvatarConfig.DEFAULT);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("entrance_from_message", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.specact.mesentra.SingleActHeaderControllerOld", "com.ss.android.ugc.aweme.specact.mesentra.SingleActHeaderControllerOld", "onPullDone", "()V", "0");
        }
    }

    @Override // X.InterfaceC2348861GqH
    public final int LJIIZILJ() {
        int screenHeight;
        WindowManager windowManager;
        Display defaultDisplay;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null && (windowManager = currentActivity.getWindowManager()) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getRealMetrics(displayMetrics);
            screenHeight = displayMetrics.heightPixels;
        } else {
            screenHeight = UIUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext());
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the header container height is : ");
        sb.append(screenHeight);
        campaignLogger.d("newpendant", StringBuilderCache.release(sb));
        return screenHeight;
    }

    public final void LJIJ() {
        float fDip2Px;
        View view;
        View view2 = this.k;
        final View view3 = this.l;
        if (!this.f4576m && view2 != null && view2.getVisibility() == 0 && view3 != null && view3.getVisibility() == 0) {
            this.f4576m = true;
            AnimatorSet animatorSet = new AnimatorSet();
            Object parent = view3.getParent();
            if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
                fDip2Px = view.getHeight();
            } else {
                fDip2Px = UIUtils.dip2Px(view3.getContext(), 52.0f);
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100002_1(view2.getTranslationY(), ((fDip2Px - view2.getHeight()) / 2) - view2.getTop(), view2, 3));
            animatorSet.playTogether(ObjectAnimator.ofFloat(view3, "alpha", 1.0f, 0.0f), valueAnimatorOfFloat);
            animatorSet.setDuration(200L);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0eq5
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    view3.setVisibility(8);
                    CampaignLogger.INSTANCE.d("newpendant", "title view container animation end");
                }
            });
            animatorSet.start();
            CampaignLogger.INSTANCE.d("newpendant", "startTitleViewContainerAnimation");
        }
    }

    @Override // X.InterfaceC2348861GqH
    public final void LJIIJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC2348861GqH
    public final void LJIILL(RelativeLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
    }

    @Override // X.InterfaceC2348861GqH
    public final boolean LIZLLL(int i) {
        if (i >= this.o) {
            return true;
        }
        return false;
    }

    public final void LIZJ(C2184181ATl config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        SmartImageView smartImageView = this.c;
        if (smartImageView != null) {
            TimonTransmit.android_view_View_post(smartImageView, new Runnable() { // from class: X.1ATW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(this.a.a.LIZIZ());
                    lightenImageRequestBuilderLoad.into(this.a.c);
                    lightenImageRequestBuilderLoad.display();
                }
            });
        }
        SmartImageView smartImageView2 = this.f;
        if (smartImageView2 != null) {
            TimonTransmit.android_view_View_post(smartImageView2, new Runnable() { // from class: X.1ATX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(this.a.a.LJIIIZ());
                    lightenImageRequestBuilderLoad.into(this.a.f);
                    lightenImageRequestBuilderLoad.display();
                }
            });
        }
    }

    public C1ATV(C2184181ATl setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        this.a = setting;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        this.n = UIUtils.dip2Px(appContextManager.getApplicationContext(), 300.0f);
        float fLIZIZ = ((C1ATY) MsgHeaderUEAb.LIZIZ.getValue()).LIZIZ();
        this.o = UIUtils.dip2Px(appContextManager.getApplicationContext(), fLIZIZ);
        float f = fLIZIZ - 16.0f;
        this.p = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), f);
        this.q = ((int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 80.0f)) + C14HE.LJIILIIL(appContextManager.getApplicationContext());
        int screenWidth = (int) (UIUtils.getScreenWidth(appContextManager.getApplicationContext()) * 0.64f);
        this.r = screenWidth;
        this.s = (int) (screenWidth / 3.0f);
        this.f4577t = LJIIZILJ();
        this.u = 600L;
        this.v = 4.0f;
        this.w = new ArrayList();
        this.x = UIUtils.dip2Px(appContextManager.getApplicationContext(), 300.0f - f);
    }

    @Override // X.InterfaceC2348861GqH
    public final View LJIILIIL(Context context) throws Throwable {
        DmtTextView dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FrameLayout frameLayout;
        SmartImageView smartImageView;
        SmartImageView smartImageView2;
        Intrinsics.checkNotNullParameter(context, "context");
        DmtTextView dmtTextView2 = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3519, null, false);
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kmg);
        } else {
            dmtTextView = null;
        }
        this.d = dmtTextView;
        View view = this.b;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hte);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = this.b;
        if (view2 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.kl1);
        } else {
            frameLayout = null;
        }
        this.e = frameLayout;
        View view3 = this.b;
        if (view3 != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.kla);
        } else {
            smartImageView = null;
        }
        this.c = smartImageView;
        View view4 = this.b;
        if (view4 != null) {
            smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.kmk);
        } else {
            smartImageView2 = null;
        }
        this.f = smartImageView2;
        View view5 = this.b;
        if (view5 != null) {
            dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.kmm);
        }
        this.h = dmtTextView2;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(4);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(this.a.LIZIZ());
        lightenImageRequestBuilderLoad.into(this.c);
        lightenImageRequestBuilderLoad.display();
        SmartImageView smartImageView3 = this.f;
        if (smartImageView3 != null) {
            TimonTransmit.android_view_View_post(smartImageView3, new Runnable() { // from class: X.1ATU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.LayoutParams layoutParams;
                    SmartImageView smartImageView4 = this.a.f;
                    if (smartImageView4 != null) {
                        layoutParams = smartImageView4.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    C1ATV c1atv = this.a;
                    int i = c1atv.r;
                    int i2 = c1atv.s;
                    if (layoutParams != null) {
                        layoutParams.height = i2;
                        layoutParams.width = i;
                    }
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("the title height is : ");
                    sb.append(i2);
                    campaignLogger.e("newpendant", StringBuilderCache.release(sb));
                    SmartImageView smartImageView5 = this.a.f;
                    if (smartImageView5 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView5, layoutParams);
                    }
                }
            });
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(this.a.LJIIIZ());
        lightenImageRequestBuilderLoad2.into(this.f);
        lightenImageRequestBuilderLoad2.display();
        this.j = new C1ATS(context);
        View view6 = this.b;
        Intrinsics.checkNotNull(view6);
        return view6;
    }

    @Override // X.InterfaceC2348861GqH
    public final boolean LJ(float f, int i) {
        if (Math.abs(i) > this.n && f >= 0.0f) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2348861GqH
    public final void LJIIIZ(Context context, boolean z) {
        String strLIZ;
        DmtTextView dmtTextView;
        int height;
        int y;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!TextUtils.isEmpty(this.a.LJ()) && (dmtTextView = this.h) != null && this.f != null) {
            Intrinsics.checkNotNull(dmtTextView);
            dmtTextView.setVisibility(0);
            SmartImageView smartImageView = this.f;
            if (smartImageView != null) {
                height = smartImageView.getHeight();
            } else {
                height = 0;
            }
            SmartImageView smartImageView2 = this.f;
            if (smartImageView2 != null) {
                y = (int) smartImageView2.getY();
            } else {
                y = 0;
            }
            float fDip2Px = y + height + UIUtils.dip2Px(context, 10.0f);
            DmtTextView dmtTextView2 = this.h;
            if (dmtTextView2 != null) {
                dmtTextView2.setY(fDip2Px);
            }
        }
        DmtTextView dmtTextView3 = this.d;
        if (dmtTextView3 != null) {
            dmtTextView3.setVisibility(4);
        }
        int i = this.a.LJIIJJI;
        if (i != 1) {
            if (i == 2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent(context, (Class<?>) MultiFestivalActivity.class));
                Activity activityLIZJ = C1149970fvE.LIZJ(context);
                if (activityLIZJ != null) {
                    activityLIZJ.overridePendingTransition(0, 0);
                }
            }
        } else {
            Intent intent = new Intent(context, (Class<?>) LoadingWebPageActivity.class);
            if (!TextUtils.isEmpty(this.a.LJ())) {
                SmartRouter.buildRoute(context, this.a.LJ()).open();
            } else {
                intent.putExtra("url", this.a.LJFF());
                intent.putExtra("title_url", this.a.LJIIIZ());
                intent.putExtra("bg_url", this.a.LIZIZ());
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                Activity activityLIZJ2 = C1149970fvE.LIZJ(context);
                if (activityLIZJ2 != null) {
                    activityLIZJ2.overridePendingTransition(0, 0);
                }
            }
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jump to web page, the setting version is : ");
        sb.append(this.a.LJIIJJI);
        campaignLogger.d("newpendant", StringBuilderCache.release(sb));
        Iterator<C1ATZ> it = this.w.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
        C2184181ATl c2184181ATl = MessageEntranceManager.LJIILIIL;
        if (c2184181ATl != null && (strLIZ = c2184181ATl.LIZ()) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("activity_id", strLIZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_activity_from_message", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.specact.mesentra.SingleActHeaderControllerOld", "com.ss.android.ugc.aweme.specact.mesentra.SingleActHeaderControllerOld", "onHeaderOpen", "(Landroid/content/Context;Z)V", "0");
            CampaignLogger.INSTANCE.d("newpendant", "enter_activity_from_message");
        }
        LJIJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, java.lang.Integer] */
    @Override // X.InterfaceC2348861GqH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(float r13, int r14) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1ATV.LJIILJJIL(float, int):void");
    }
}
