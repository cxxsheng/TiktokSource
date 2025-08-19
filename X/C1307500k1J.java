package X;

import Y.AUListenerS212S0100000_28;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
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

/* renamed from: X.0k1J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307500k1J extends AbstractC1306500jzh {
    public final boolean f;
    public final ImageView g;
    public final View h;
    public final ImageView i;

    @Override // X.AbstractC1306500jzh
    public final void LJ() {
    }

    @Override // X.AbstractC1306500jzh
    public final void LJI() {
    }

    @Override // X.AbstractC1306500jzh
    public final void LIZ() {
        this.i.setVisibility(8);
    }

    @Override // X.AbstractC1306500jzh
    public final void LJII() {
        this.i.setVisibility(0);
    }

    @Override // X.AbstractC1306500jzh
    public final void LIZIZ() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS212S0100000_28(this, 35));
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.start();
    }

    @Override // X.AbstractC1306500jzh
    public final void LIZJ() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS212S0100000_28(this, 36));
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.start();
    }

    @Override // X.AbstractC1306500jzh
    public final void LJFF() {
        ImageView refreshTab = getRefreshTab();
        if (refreshTab != null && refreshTab.getVisibility() == 0) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS212S0100000_28(this, 37));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0k1I
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ImageView refreshTab2 = this.a.getRefreshTab();
                    if (refreshTab2 != null) {
                        refreshTab2.setVisibility(4);
                    }
                }
            });
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.setDuration(200L);
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS212S0100000_28(this, 38));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0k1L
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
            animatorSet.start();
        }
    }

    @Override // X.AbstractC1306500jzh
    public final void LIZLLL() {
        if (this.f) {
            TextView mTabTitle = getMTabTitle();
            if (mTabTitle != null) {
                mTabTitle.setVisibility(8);
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getRefreshTab(), "scaleX", 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getRefreshTab(), "scaleY", 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(getRefreshTab(), "alpha", 0.0f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
            animatorSet.setDuration(100L);
            animatorSet.start();
            ImageView refreshTab = getRefreshTab();
            if (refreshTab != null) {
                refreshTab.setVisibility(0);
            }
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(getRefreshTab(), "scaleX", 1.0f, 0.8f, 1.0f);
            objectAnimatorOfFloat4.setDuration(200L);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(getRefreshTab(), "scaleY", 1.0f, 0.8f, 1.0f);
            objectAnimatorOfFloat5.setDuration(200L);
            final ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(getRefreshTab(), "rotation", 0.0f, -360.0f);
            objectAnimatorOfFloat6.setDuration(650L);
            objectAnimatorOfFloat6.setRepeatMode(1);
            objectAnimatorOfFloat6.setRepeatCount(1000);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat6, new AnimatorListenerAdapter() { // from class: X.0k1K
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationRepeat(animation);
                    if (!this.a.b) {
                        objectAnimatorOfFloat6.setRepeatCount(0);
                    }
                }
            });
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.play(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5);
            animatorSet2.start();
            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.03bH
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

    public final void setRightIcon(int i) {
        this.g.setImageResource(i);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ho.bot16.tab.NormalTab", "com_ss_android_ugc_aweme_teen_homepage_bottomview_tab_NormalTab_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1307500k1J(Context ctx, int i, boolean z, String tabType) {
        View viewInflate;
        IHomepageDotService iHomepageDotServiceLIZIZ;
        Activity activity;
        ITeenHomepageService iTeenHomepageService;
        super(ctx, tabType);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        this.f = z;
        if (TeenColdLaunchPreloadExp.LIZIZ("normal_tab") && (activity = UiExtKt.getActivity(getContext())) != null && (iTeenHomepageService = (ITeenHomepageService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITeenHomepageService.class))) != null && (viewInflate = iTeenHomepageService.LIZIZ(activity, R.layout.__res_0x7f0d367d, "TabNitaView")) != null) {
            addView(viewInflate);
        } else {
            viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d367d, this);
        }
        setMTabTitle((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0we_res_0x7f0aaefe));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zvm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zu4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        setMTabRefresh((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zvk));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ztz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.i = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        TextView mTabTitle = getMTabTitle();
        if (mTabTitle != null) {
            mTabTitle.setText(i);
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomepageDotService.class, false);
        if (serviceFromMap != null) {
            iHomepageDotServiceLIZIZ = (IHomepageDotService) serviceFromMap;
        } else {
            iHomepageDotServiceLIZIZ = HomepageDotServiceImp.LIZIZ();
        }
        getContext();
        iHomepageDotServiceLIZIZ.LIZ();
    }
}
