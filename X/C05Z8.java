package X;

import Y.ACListenerS40S0100000_2;
import Y.AUListenerS190S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailAwemeQModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.05Z8, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05Z8 extends QPresenter {
    public static final /* synthetic */ int d = 0;
    public View a;
    public View b;
    public Aweme c;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        View view = this.a;
        if (view != null) {
            view.clearAnimation();
        }
        View view2 = this.b;
        if (view2 != null) {
            view2.clearAnimation();
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.rkv);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.rkw);
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.requestLayout();
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        View view2 = this.b;
        if ((view2 != null && view2.getVisibility() == 0) || !(qModel instanceof DetailAwemeQModel)) {
            return;
        }
        DetailAwemeQModel detailAwemeQModel = (DetailAwemeQModel) qModel;
        if (detailAwemeQModel.getAweme().isSeriesAweme()) {
            this.c = detailAwemeQModel.getAweme();
        }
        View view3 = this.a;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 3359));
        }
        View view4 = this.a;
        if (view4 != null) {
            TimonTransmit.android_view_View_postDelayed(view4, new Runnable() { // from class: X.05Z3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.LayoutParams layoutParams;
                    final C05Z8 c05z8 = this.a;
                    View view5 = c05z8.b;
                    ViewGroup.LayoutParams layoutParams2 = null;
                    if (view5 != null) {
                        layoutParams = view5.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        layoutParams2 = layoutParams;
                    }
                    View view6 = c05z8.b;
                    if (view6 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, layoutParams2);
                    }
                    ValueAnimator valueAnimatorOfInt = ObjectAnimator.ofInt(0, UnitUtils.dp2px(118.0d));
                    valueAnimatorOfInt.setDuration(300L);
                    valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
                    valueAnimatorOfInt.addUpdateListener(new AUListenerS190S0100000_2(c05z8, 34));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.05Z4
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            ViewGroup.LayoutParams layoutParams3;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            View view7 = c05z8.b;
                            if (view7 != null && (layoutParams3 = view7.getLayoutParams()) != null) {
                                layoutParams3.width = 1;
                            }
                            View view8 = c05z8.b;
                            if (view8 != null) {
                                view8.requestLayout();
                            }
                            View view9 = c05z8.b;
                            if (view9 != null) {
                                view9.setVisibility(0);
                            }
                        }
                    });
                    valueAnimatorOfInt.start();
                }
            }, 400L);
        }
        Map<? extends String, ? extends String> mapLJFF = MobTrackerChain.Companion.LJFF("playlet", "more_playlet_button_show", this.c, true, 16);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(mapLJFF);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("more_playlet_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDiscoverLogger", "com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDiscoverLogger", "mobMorePlayletButtonShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }
}
