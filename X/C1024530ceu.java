package X;

import Y.ACListenerS60S0100000_23;
import Y.AObserverS253S0100000_23;
import Y.ATListenerS629S0100000_23;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0ceu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C1024530ceu extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public View f2818m;
    public View n;
    public TextView o;
    public View p;
    public View q;
    public boolean r;
    public final String s = "BackHomePresenter";

    public void X() {
    }

    public String Y() {
        return "default";
    }

    public int a0() {
        return 0;
    }

    public final String W() {
        String aid;
        String aid2;
        Aweme aweme = this.k;
        if (aweme == null || (aid2 = aweme.getAid()) == null) {
            Aweme aweme2 = this.j;
            if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                return "";
            }
            return aid;
        }
        return aid2;
    }

    public final void b0(boolean z) {
        CleanModeCommand cleanModeCommand = new CleanModeCommand(true, this.s);
        cleanModeCommand.LIZJ();
        cleanModeCommand.LIZLLL();
        cleanModeCommand.LIZ();
        cleanModeCommand.LJFF = false;
        if (z) {
            CleanModeServiceImpl.LJJIIJZLJL().toggleCleanMode(this.c, "homepage_familiar", cleanModeCommand);
        } else {
            CleanModeServiceImpl.LJJIIJZLJL().toggleCleanMode(this.c, "homepage_familiar", cleanModeCommand.LJ());
        }
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        QLiveData<Integer> qLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.f) != null) {
            qLiveData2.observe(fragment, new AObserverS253S0100000_23(this, 17));
        }
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData = c1655810t56.h) != null) {
            qLiveData.observe(fragment, new AObserverS253S0100000_23(this, 18));
        }
    }

    public void V(boolean z) {
        C1318760kJT c1318760kJT;
        QLiveData<Boolean> qLiveData;
        View view = this.f2818m;
        if (view == null || view.getVisibility() != 0 || this.r) {
            return;
        }
        this.r = true;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.n, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.q, "alpha", 0.5f, 0.0f);
        objectAnimatorOfFloat2.setDuration(300L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.start();
        animatorSet.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0cet
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.r = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                String aid;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view2 = this.a.f2818m;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                this.a.X();
                View view3 = this.a.n;
                if (view3 != null) {
                    view3.setAlpha(1.0f);
                }
                View view4 = this.a.q;
                if (view4 != null) {
                    view4.setAlpha(0.5f);
                }
                this.a.r = false;
                int iA0 = this.a.a0();
                VideoItemParams videoItemParams = this.a.d;
                if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                EventBusWrapper.post(new C1023760cdf(1, iA0, aid));
            }
        });
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData = c1655810t56.k) != null) {
            qLiveData.setValue(Boolean.TRUE);
        }
        VideoItemParams videoItemParams = this.d;
        if (videoItemParams != null && (c1318760kJT = videoItemParams.mDataCenter) != null) {
            c1318760kJT.bl1(Boolean.TRUE, "key_last_read_view_dismiss");
        }
        b0(false);
    }

    @Override // X.C818380Vwn
    public void initView(View rootView) {
        TextView textView;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.f2818m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.root);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.content);
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.des);
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.bkj);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.bkk);
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.bku);
        if (BaseMainPageExperimentHelper.LIZ() && FamiliarTabService.INSTANCE.baseService().LLILLJJLI()) {
            imageView.setVisibility(8);
            imageView2.setVisibility(0);
            TextView textView2 = this.o;
            if (textView2 != null) {
                textView2.setText("回推荐页");
            }
            if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn() && (textView = this.o) != null) {
                textView.setText("回探索页");
            }
        } else {
            imageView.setVisibility(0);
            imageView2.setVisibility(8);
            TextView textView3 = this.o;
            if (textView3 != null) {
                textView3.setText("回首页");
            }
        }
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.p5w);
        View view = this.p;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS60S0100000_23(this, 4));
        }
        View view2 = this.p;
        if (view2 != null) {
            C1362860lSb.LIZJ(view2);
        }
        View view3 = this.q;
        if (view3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view3, new ATListenerS629S0100000_23(this, 5));
        }
        View view4 = this.q;
        if (view4 != null) {
            view4.setBackgroundColor(0);
        }
    }

    public void Z(boolean z) {
        int iDip2Px;
        ViewGroup.LayoutParams layoutParams;
        int awemeType;
        String authorUid;
        String aid;
        String requestId;
        String aid2;
        Aweme aweme;
        User author;
        View view = this.f2818m;
        if (view == null || view.getVisibility() != 0) {
            View view2 = this.f2818m;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            View view3 = this.n;
            if (view3 != null) {
                view3.setAlpha(1.0f);
            }
            View view4 = this.q;
            if (view4 != null) {
                view4.setAlpha(0.5f);
            }
            int i = C14HE.LJIIL;
            if (C920003bv.LIZ.LJIIIIZZ) {
                iDip2Px = 0;
            } else {
                iDip2Px = (int) UIUtils.dip2Px(this.a, C14HE.LJIIJ(getQContext().context()));
            }
            View view5 = this.n;
            Integer numValueOf = null;
            if (view5 != null) {
                layoutParams = view5.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.bottomMargin = iDip2Px;
            View view6 = this.n;
            if (view6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, layoutParams2);
            }
            String source = Y();
            Aweme aweme2 = this.j;
            Intrinsics.checkNotNullParameter(source, "source");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_familiar");
            eventMapBuilderNewBuilder.appendParam("source", source);
            if (aweme2 != null) {
                awemeType = aweme2.getAwemeType();
            } else {
                awemeType = 0;
            }
            eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
            if (aweme2 != null) {
                authorUid = aweme2.getAuthorUid();
            } else {
                authorUid = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            if (aweme2 != null) {
                requestId = aweme2.getRequestId();
            } else {
                requestId = null;
            }
            eventMapBuilderNewBuilder.appendParam("request_id", requestId);
            C2254131D4m.LIZ.getClass();
            eventMapBuilderNewBuilder.appendParam("familiar_video_index", String.valueOf(C2254131D4m.LIZLLL()));
            if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
                numValueOf = Integer.valueOf(author.getFollowStatus());
            }
            eventMapBuilderNewBuilder.appendParam("relation_tag", numValueOf);
            eventMapBuilderNewBuilder.appendParam("view_type", 1);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_return_guide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.ReturnGuideStatistics", "com.ss.android.ugc.aweme.feed.statistics.ReturnGuideStatistics", "mobShowReturnGuide", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;I)V", "0");
            int iA0 = a0();
            VideoItemParams videoItemParams = this.d;
            if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null || (aid2 = aweme.getAid()) == null) {
                aid2 = "";
            }
            EventBusWrapper.post(new C1023760cdf(0, iA0, aid2));
        }
        b0(true);
    }
}
