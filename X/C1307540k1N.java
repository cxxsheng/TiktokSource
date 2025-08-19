package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.teen.api.ITeenHomepageService;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.settings.TeenColdLaunchPreloadExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import t.TimonTransmit;

/* renamed from: X.0k1N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307540k1N extends AbstractC1306500jzh {
    public final View f;
    public final ImageView g;
    public final ImageView h;
    public final ImageView i;
    public ImageView j;
    public int k;
    public Runnable l;

    @Override // X.AbstractC1306500jzh
    public final void LIZ() {
    }

    @Override // X.AbstractC1306500jzh
    public final void LIZIZ() {
    }

    @Override // X.AbstractC1306500jzh
    public final void LIZJ() {
    }

    @Override // X.AbstractC1306500jzh
    public final void LIZLLL() {
    }

    @Override // X.AbstractC1306500jzh
    public final void LJ() {
    }

    @Override // X.AbstractC1306500jzh
    public final void LJFF() {
    }

    @Override // X.AbstractC1306500jzh
    public final void LJI() {
    }

    @Override // X.AbstractC1306500jzh
    public final void LJII() {
    }

    public final int getTabType() {
        return this.k;
    }

    public final void LJIIIIZZ() {
        Runnable runnable = this.l;
        if (runnable != null) {
            View view = this.f;
            if (view != null) {
                TimonTransmit.android_view_View_removeCallbacks(view, runnable);
            }
            runnable.run();
            this.l = null;
        }
    }

    public final void LJIIIZ() {
        if (this.k != 0 && this.j != null) {
            LJIIIIZZ();
            ImageView imageView = this.j;
            Intrinsics.checkNotNull(imageView);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "alpha", 1.0f, 0.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(250L);
            animatorSet.setInterpolator(new InterpolatorC729380ScX(1.782f));
            animatorSet.play(objectAnimatorOfFloat);
            Runnable runnable = new Runnable() { // from class: X.0k1P
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("image: ");
                    sb.append(this.a.j);
                    sb.append(" visibility: GONE");
                    CrashlyticsWrapper.log(4, "publish_icon", StringBuilderCache.release(sb));
                    ImageView imageView2 = this.a.j;
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                    }
                }
            };
            this.l = runnable;
            View view = this.f;
            if (view != null) {
                TimonTransmit.android_view_View_postDelayed(view, runnable, 250L);
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.g, "alpha", 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.g, "scaleX", 1.2f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.g, "scaleY", 1.2f, 1.0f);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.setDuration(200L);
            animatorSet2.setInterpolator(PathInterpolatorCompat.create(0.25f, 0.1f, 0.25f, 1.0f));
            animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat2);
            CrashlyticsWrapper.log(4, "publish_icon", "icon visibility: VISIBLE");
            this.g.setVisibility(0);
            animatorSet.start();
            animatorSet2.start();
            this.k = 0;
        }
    }

    public final void LJIIJJI() {
        final ImageView imageView;
        if (this.k != 0 && this.j != null) {
            LJIIIIZZ();
            if (Intrinsics.areEqual(this.j, this.h)) {
                imageView = this.i;
            } else {
                imageView = this.h;
            }
            CrashlyticsWrapper.log(4, "publish_icon", "替换图片");
            ImageView imageView2 = this.j;
            Intrinsics.checkNotNull(imageView2);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView2, "alpha", 1.0f, 0.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(250L);
            animatorSet.setInterpolator(new InterpolatorC729380ScX(1.782f));
            animatorSet.play(objectAnimatorOfFloat);
            Runnable runnable = new Runnable() { // from class: X.0k1Q
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("old image: ");
                    sb.append(this.a.j);
                    sb.append(" visibility: GONE");
                    CrashlyticsWrapper.log(4, "publish_icon", StringBuilderCache.release(sb));
                    ImageView imageView3 = this.a.j;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                    this.a.j = imageView;
                }
            };
            this.l = runnable;
            View view = this.f;
            if (view != null) {
                TimonTransmit.android_view_View_postDelayed(view, runnable, 250L);
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView, "alpha", 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView, "scaleX", 0.5f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView, "scaleY", 0.5f, 1.0f);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.setDuration(250L);
            animatorSet2.setInterpolator(new InterpolatorC729380ScX(0.666f));
            animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("new image: ");
            sb.append(imageView);
            sb.append(" visibility: VISIBLE");
            CrashlyticsWrapper.log(4, "publish_icon", StringBuilderCache.release(sb));
            imageView.setVisibility(0);
            animatorSet.start();
            animatorSet2.start();
        }
    }

    @Override // X.AbstractC1306500jzh, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ho.bot16.tab.PublishTab", "com_ss_android_ugc_aweme_teen_homepage_bottomview_tab_PublishTab_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1307540k1N(Context context) {
        View viewInflate;
        Activity activity;
        ITeenHomepageService iTeenHomepageService;
        super(context, "TEEN_TAB_PUBLISH");
        Intrinsics.checkNotNullParameter(context, "context");
        if (TeenColdLaunchPreloadExp.LIZIZ("publish_tab") && (activity = UiExtKt.getActivity(context)) != null && (iTeenHomepageService = (ITeenHomepageService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITeenHomepageService.class))) != null && (viewInflate = iTeenHomepageService.LIZIZ(activity, R.layout.__res_0x7f0d367e, "TabNitaView")) != null) {
            addView(viewInflate);
        } else {
            viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d367e, this);
        }
        this.f = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kx__res_0x7f0a4a3a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ljn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.h = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.lko);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.i = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    public final void LJIIJ(int i) {
        ImageView imageView;
        if (i == 1) {
            imageView = this.h;
        } else {
            imageView = this.i;
        }
        this.j = imageView;
        LJIIIIZZ();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.g, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.g, "scaleX", 1.0f, 1.2f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.g, "scaleY", 1.0f, 1.2f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(PathInterpolatorCompat.create(0.25f, 0.1f, 0.25f, 1.0f));
        animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat);
        Runnable runnable = new Runnable() { // from class: X.0k1U
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CrashlyticsWrapper.log(4, "publish_icon", "icon visibility: GONE");
                this.a.g.setVisibility(8);
            }
        };
        this.l = runnable;
        View view = this.f;
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, runnable, 200L);
        }
        ImageView imageView2 = this.j;
        Intrinsics.checkNotNull(imageView2);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView2, "alpha", 0.0f, 1.0f);
        ImageView imageView3 = this.j;
        Intrinsics.checkNotNull(imageView3);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(imageView3, "scaleX", 0.5f, 1.0f);
        ImageView imageView4 = this.j;
        Intrinsics.checkNotNull(imageView4);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(imageView4, "scaleY", 0.5f, 1.0f);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(250L);
        animatorSet2.setInterpolator(new InterpolatorC729380ScX(0.666f));
        animatorSet2.playTogether(objectAnimatorOfFloat5, objectAnimatorOfFloat6, objectAnimatorOfFloat4);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("image: ");
        sb.append(this.j);
        sb.append(" visibility: VISIBLE");
        CrashlyticsWrapper.log(4, "publish_icon", StringBuilderCache.release(sb));
        ImageView imageView5 = this.j;
        if (imageView5 != null) {
            imageView5.setVisibility(0);
        }
        animatorSet2.start();
        animatorSet.start();
    }
}
