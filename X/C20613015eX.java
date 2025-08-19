package X;

import Y.ACListenerS42S0100000_4;
import Y.AObserverS259S0100000_29;
import Y.AObserverS265S0100000_35;
import Y.ATListenerS612S0100000_1;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.BottomActionTracker;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.service.experiment.PushGuideReverseExperiment;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.PushPermissionButtonStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.15eX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20613015eX extends AbstractC816780VuD {
    public View o;
    public Integer p;
    public ObjectAnimator q;
    public boolean r;
    public final String n = "push_guidance";
    public final Lazy s = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(825));

    public final void W(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(getQContext().context(), 8.0f));
        View view = this.o;
        if (view != null) {
            view.setBackground(gradientDrawable);
        }
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM != null) {
            QLiveData<Boolean> qLiveData = feedItemFragmentVM.b;
            if (qLiveData != null) {
                qLiveData.observe(fragment, new AObserverS259S0100000_29(this, 124));
            }
            QLiveData<Integer> qLiveData2 = feedItemFragmentVM.e;
            if (qLiveData2 != null) {
                qLiveData2.observe(fragment, new AObserverS265S0100000_35(this, 2));
            }
        }
    }

    public final void tryMobFeedButtonShow(boolean z) {
        View view;
        if (this.n != null && this.r && hasBind()) {
            if (!z || ((view = this.o) != null && view.getVisibility() == 0)) {
                this.r = false;
                Lazy lazy = BottomActionTracker.LIZ;
                BottomActionTracker.LIZLLL(this.n, this.videoItemParams.getAweme(), this.videoItemParams.getEventType(), null, null, false, null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.Integer r2 = r7.p
            java.lang.String r3 = ""
            if (r2 == 0) goto L71
            int r1 = r2.intValue()
            r0 = 1
            if (r1 != r0) goto L5d
            java.lang.String r4 = "only_friend"
        Lf:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "homepage_hot"
            r2.appendParam(r1, r0)
            java.lang.String r0 = "event_type"
            r2.appendParam(r0, r8)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.j
            if (r0 == 0) goto L2a
            java.lang.String r0 = r0.getAid()
            if (r0 == 0) goto L2a
            r3 = r0
        L2a:
            java.lang.String r0 = "group_id"
            r2.appendParam(r0, r3)
            java.lang.String r1 = "guide_type"
            java.lang.String r0 = "video"
            r2.appendParam(r1, r0)
            java.lang.String r1 = "related_action"
            java.lang.String r0 = "feed_video"
            r2.appendParam(r1, r0)
            java.lang.String r0 = "selection_type"
            r2.appendParam(r0, r4)
            java.lang.String r1 = "show_reason"
            java.lang.String r0 = "feed_bottom_action"
            r2.appendParam(r1, r0)
            java.lang.String r0 = "out_app_notify_guide"
            java.util.Map r1 = r2.builder()
            java.lang.String r2 = "com.ss.android.ugc.aweme.widget.genericbtn.push.FeedBottomPushGuideButtonPresenter"
            java.lang.String r3 = "com.ss.android.ugc.aweme.widget.genericbtn.push.FeedBottomPushGuideButtonPresenter"
            java.lang.String r4 = "mobButtonEvent"
            java.lang.String r5 = "(Ljava/lang/String;)V"
            java.lang.String r6 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
            return
        L5d:
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto L67
            java.lang.String r4 = "only_message"
            goto Lf
        L67:
            int r1 = r2.intValue()
            r0 = 3
            if (r1 != r0) goto L71
            java.lang.String r4 = "all"
            goto Lf
        L71:
            r4 = r3
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20613015eX.V(java.lang.String):void");
    }

    @Override // X.AbstractC816780VuD, X.InterfaceC816740Vu9
    public final boolean handleModuleVisibility(int i) {
        if (i == 0) {
            V("show");
            tryMobFeedButtonShow(false);
            ObjectAnimator objectAnimator = this.q;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            W(Color.argb(15, 255, 255, 255));
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.o, "alpha", 0.15f, 1.0f);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.setStartDelay(PageSessionHandleDelay.DEFAULT);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.15eY
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    this.a.W(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFE2C55"));
                }
            });
            objectAnimatorOfFloat.start();
            this.q = objectAnimatorOfFloat;
        }
        return false;
    }

    @Override // X.C818380Vwn
    public final void initView(View rootView) {
        Integer numValueOf;
        PushPermissionButtonStruct pushPermissionButtonStruct;
        PushPermissionButtonStruct pushPermissionButtonStruct2;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Aweme aweme = this.j;
        String str = null;
        if (aweme != null && (pushPermissionButtonStruct2 = aweme.pushPermissionButton) != null) {
            numValueOf = Integer.valueOf(pushPermissionButtonStruct2.pushPermissionButtonEnum);
        } else {
            numValueOf = null;
        }
        this.p = numValueOf;
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u82);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.bqb);
        if (textView != null) {
            Aweme aweme2 = this.j;
            if (aweme2 != null && (pushPermissionButtonStruct = aweme2.pushPermissionButton) != null) {
                str = pushPermissionButtonStruct.pushPermissionButtonCopywriting;
            }
            textView.setText(str);
        }
        View view = this.o;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 588));
        }
        View view2 = this.o;
        if (view2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view2, new ATListenerS612S0100000_1(view2, 5));
        }
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        Aweme aweme;
        PushPermissionButtonStruct pushPermissionButtonStruct;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        String eventType = videoItemParams.getEventType();
        Aweme aweme2 = videoItemParams.getAweme();
        Integer numLIZ = this.f2351m.LIZ(videoItemParams);
        C784110Uic c784110Uic = BottomActionReverseConfig.LIZ;
        if (BottomActionReverseConfig.LIZIZ(aweme2, numLIZ, eventType, this.n) || (aweme = videoItemParams.getAweme()) == null || (pushPermissionButtonStruct = aweme.pushPermissionButton) == null || (numValueOf = Integer.valueOf(pushPermissionButtonStruct.pushPermissionButtonEnum)) == null) {
            return false;
        }
        if ((numValueOf.intValue() != 1 && numValueOf.intValue() != 2 && numValueOf.intValue() != 3) || PushGuideReverseExperiment.LIZ()) {
            return false;
        }
        return true;
    }
}
