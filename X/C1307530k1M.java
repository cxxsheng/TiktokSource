package X;

import Y.AUListenerS189S0100000_1;
import Y.AUListenerS212S0100000_28;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.homepage.ui.view.dot.HomepageDotServiceImp;
import com.ss.android.ugc.aweme.main.dot.IHomepageDotService;
import com.ss.android.ugc.aweme.teen.api.ITeenHomepageService;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.settings.TeenColdLaunchPreloadExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import t.TimonTransmit;

/* renamed from: X.0k1M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307530k1M extends AbstractC1306500jzh {
    public final boolean f;
    public final ImageView g;
    public final RemoteImageView h;
    public final View i;
    public final View j;
    public int k;
    public boolean l;

    @Override // X.AbstractC1306500jzh
    public final void LJ() {
    }

    @Override // X.AbstractC1306500jzh
    public final void LJI() {
    }

    @Override // X.AbstractC1306500jzh
    public final void LIZ() {
        this.g.setVisibility(8);
    }

    @Override // X.AbstractC1306500jzh
    public final void LJII() {
        IHomepageDotService iHomepageDotServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomepageDotService.class, false);
        if (serviceFromMap != null) {
            iHomepageDotServiceLIZIZ = (IHomepageDotService) serviceFromMap;
        } else {
            iHomepageDotServiceLIZIZ = HomepageDotServiceImp.LIZIZ();
        }
        getContext();
        iHomepageDotServiceLIZIZ.LIZ();
        this.g.setVisibility(0);
    }

    @Override // X.AbstractC1306500jzh
    public final void LIZIZ() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS212S0100000_28(this, 32));
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.start();
    }

    @Override // X.AbstractC1306500jzh
    public final void LIZJ() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS212S0100000_28(this, 33));
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.start();
    }

    @Override // X.AbstractC1306500jzh
    public final void LJFF() {
        final ImageView mTabRefresh = getMTabRefresh();
        if (mTabRefresh != null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(mTabRefresh, 366));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03fW
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    mTabRefresh.setVisibility(4);
                }
            });
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.setDuration(200L);
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS212S0100000_28(this, 34));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0k1S
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    TextView mTabTitle = this.a.getMTabTitle();
                    if (mTabTitle != null) {
                        mTabTitle.setVisibility(0);
                    }
                }
            });
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(valueAnimatorOfFloat).before(valueAnimatorOfFloat2);
            if (this.k == 0) {
                animatorSet.setStartDelay(300L);
            }
            this.k = -1;
            animatorSet.start();
        }
    }

    @Override // X.AbstractC1306500jzh
    public final void LIZLLL() {
        ImageView mTabRefresh = getMTabRefresh();
        if (mTabRefresh != null && this.f) {
            ImageView mTabRefresh2 = getMTabRefresh();
            if (mTabRefresh2 != null) {
                TextView mTabTitle = getMTabTitle();
                if (mTabTitle != null) {
                    mTabTitle.setVisibility(8);
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(mTabRefresh2, "scaleX", 0.0f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(mTabRefresh2, "scaleY", 0.0f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(mTabRefresh2, "alpha", 0.0f, 1.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
                animatorSet.setDuration(100L);
                animatorSet.start();
                mTabRefresh2.setVisibility(0);
            }
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(mTabRefresh, "scaleX", 1.0f, 0.8f, 1.0f);
            objectAnimatorOfFloat4.setDuration(200L);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(mTabRefresh, "scaleY", 1.0f, 0.8f, 1.0f);
            objectAnimatorOfFloat5.setDuration(200L);
            final ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(mTabRefresh, "rotation", 0.0f, -360.0f);
            objectAnimatorOfFloat6.setDuration(650L);
            objectAnimatorOfFloat6.setRepeatMode(1);
            objectAnimatorOfFloat6.setRepeatCount(1000);
            this.k = 0;
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat6, new AnimatorListenerAdapter() { // from class: X.0k1R
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.k++;
                    super.onAnimationRepeat(animation);
                    if (!this.a.b) {
                        objectAnimatorOfFloat6.setRepeatCount(0);
                    }
                }
            });
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.play(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5);
            animatorSet2.start();
            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.03bG
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    objectAnimatorOfFloat6.start();
                }
            });
        }
    }

    public final void LJIIIIZZ() {
        if (this.l || this.i.getVisibility() != 0) {
            return;
        }
        this.j.setVisibility(0);
        TextView mTabTitle = getMTabTitle();
        if (mTabTitle != null) {
            mTabTitle.setVisibility(0);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.i, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.i, "scaleX", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.i, "scaleY", 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new InterpolatorC729380ScX(0.666f));
        animatorSet.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat);
        animatorSet.setDuration(704L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.j, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.j, "scaleX", 1.2f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.j, "scaleY", 1.2f, 1.0f);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setInterpolator(new InterpolatorC729380ScX(1.782f));
        animatorSet2.play(objectAnimatorOfFloat5).with(objectAnimatorOfFloat6).with(objectAnimatorOfFloat4);
        animatorSet2.setDuration(492L);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(animatorSet, animatorSet2);
        TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.0k1O
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.i.setVisibility(8);
                TextView mTabTitle2 = this.a.getMTabTitle();
                if (mTabTitle2 != null) {
                    mTabTitle2.setVisibility(0);
                }
                C1307530k1M c1307530k1M = this.a;
                if (!c1307530k1M.c) {
                    TextView mTabTitle3 = c1307530k1M.getMTabTitle();
                    if (mTabTitle3 != null) {
                        mTabTitle3.setAlpha(0.6f);
                        return;
                    }
                    return;
                }
                TextView mTabTitle4 = c1307530k1M.getMTabTitle();
                if (mTabTitle4 == null) {
                    return;
                }
                mTabTitle4.setAlpha(1.0f);
            }
        });
        animatorSet3.start();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ho.bot16.tab.AvatarTab", "com_ss_android_ugc_aweme_teen_homepage_bottomview_tab_AvatarTab_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTabText(String str) {
        CharSequence text;
        TextView mTabTitle = getMTabTitle();
        CharSequence text2 = null;
        if (mTabTitle != null) {
            text = mTabTitle.getText();
        } else {
            text = null;
        }
        if (!TextUtils.isEmpty(text)) {
            TextView mTabTitle2 = getMTabTitle();
            if (mTabTitle2 != null) {
                text2 = mTabTitle2.getText();
            }
            if (TextUtils.equals(text2, str)) {
                return;
            }
        }
        TextView mTabTitle3 = getMTabTitle();
        if (mTabTitle3 != null) {
            mTabTitle3.setText(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1307530k1M(Context context, String textResId) {
        View viewInflate;
        Activity activity;
        ITeenHomepageService iTeenHomepageService;
        super(context, "TEEN_TAB_DISCOVER");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(textResId, "textResId");
        this.f = true;
        this.k = -1;
        if (TeenColdLaunchPreloadExp.LIZIZ("avatar_tab") && (activity = UiExtKt.getActivity(context)) != null && (iTeenHomepageService = (ITeenHomepageService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITeenHomepageService.class))) != null && (viewInflate = iTeenHomepageService.LIZIZ(activity, R.layout.__res_0x7f0d367c, "TabNitaView")) != null) {
            addView(viewInflate);
        } else {
            viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d367c, this);
        }
        setMTabTitle((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0we_res_0x7f0aaefe));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nnn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView mTabTitle = getMTabTitle();
        if (mTabTitle != null) {
            mTabTitle.setText(textResId);
        }
        setMTabRefresh((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zvk));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bc4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ztz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zt8), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zvx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }
}
