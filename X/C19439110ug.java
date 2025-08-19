package X;

import Y.AUListenerS222S0100000_38;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.socialnotice.fans.FollowRequestPresenter;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.FollowRequestView$dismiss$1;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.UserVerify;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.views.DmtGradientDrawableTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* renamed from: X.10ug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19439110ug extends LinearLayout implements InterfaceC19335310dw {
    public Map<Integer, View> a;
    public final FollowRequestPresenter b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public Function0<Unit> j;
    public C19442610vF k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f3963m;
    public Integer n;
    public String o;
    public String p;
    public User q;
    public final int r;
    public final ValueAnimator s;

    /* renamed from: t, reason: collision with root package name */
    public final ValueAnimator f3964t;

    public final User getMUser() {
        return this.q;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        EventBusWrapper.register(this);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        EventBusWrapper.unregister(this);
        super.onDetachedFromWindow();
    }

    private final AvatarImageWithVerify getMAiHead() {
        return (AvatarImageWithVerify) this.c.getValue();
    }

    private final DmtGradientDrawableTextView getMApproveButton() {
        return (DmtGradientDrawableTextView) this.f.getValue();
    }

    private final DmtTextView getMRefuseButton() {
        return (DmtTextView) this.g.getValue();
    }

    private final DmtTextView getMTvId() {
        return (DmtTextView) this.e.getValue();
    }

    private final DmtTextView getMTvName() {
        return (DmtTextView) this.d.getValue();
    }

    public final ConstraintLayout getMApproveAndRefuseLayout() {
        return (ConstraintLayout) this.h.getValue();
    }

    public final FollowUserButton getMFollowBtn() {
        return (FollowUserButton) this.i.getValue();
    }

    @Override // X.InterfaceC19335310dw
    public final void od0() {
        String str = this.f3963m;
        if (str == null) {
            str = "";
        }
        EventBusWrapper.post(new C110V(str));
    }

    @Override // X.InterfaceC19343410fF
    public final void de0() throws Resources.NotFoundException {
        String uid;
        int followStatus;
        int followerStatus;
        User user;
        User user2;
        int i = this.b.a;
        int followerReqStatus = 0;
        if (i != 1) {
            if (i == 2) {
                if (!this.l) {
                    C19442610vF c19442610vF = this.k;
                    if (c19442610vF != null) {
                        c19442610vF.LJ(this.q);
                    }
                    this.l = true;
                }
                FollowUserButton mFollowBtn = getMFollowBtn();
                if (mFollowBtn != null) {
                    mFollowBtn.LJIIIZ(0, 1);
                }
                this.s.start();
                this.f3964t.start();
                User user3 = this.q;
                if (user3 != null) {
                    user3.setFollowerReqStatus(0);
                }
                User user4 = this.q;
                if (user4 != null) {
                    user4.setFollowerStatus(1);
                }
                User user5 = this.q;
                if (user5 != null && user5.getFollowStatus() == 1 && (user = this.q) != null && user.getFollowerStatus() == 1 && (user2 = this.q) != null) {
                    user2.setFollowStatus(2);
                }
                FollowStatus followStatus2 = new FollowStatus();
                User user6 = this.q;
                if (user6 != null) {
                    uid = user6.getUid();
                } else {
                    uid = null;
                }
                followStatus2.setUserId(uid);
                User user7 = this.q;
                if (user7 != null) {
                    followStatus = user7.getFollowStatus();
                } else {
                    followStatus = 0;
                }
                followStatus2.setFollowStatus(followStatus);
                User user8 = this.q;
                if (user8 != null) {
                    followerStatus = user8.getFollowerStatus();
                } else {
                    followerStatus = 0;
                }
                followStatus2.setFollowerStatus(followerStatus);
                User user9 = this.q;
                if (user9 != null) {
                    followerReqStatus = user9.getFollowerReqStatus();
                }
                followStatus2.setFollowReqStatus(followerReqStatus);
                C556160Lkp.LIZ.LJJII(followStatus2);
                return;
            }
            return;
        }
        User user10 = this.q;
        if (user10 != null) {
            user10.setFollowerReqStatus(0);
        }
        EventBusWrapper.post(new C504120Jj5());
        Integer num = this.n;
        if (num == null) {
            return;
        }
        num.intValue();
        String str = this.f3963m;
        if (str == null) {
            str = "";
        }
        EventBusWrapper.post(new C110V(str));
    }

    public final void setMUser(User user) {
        this.q = user;
    }

    @Override // X.InterfaceC19335310dw
    public final void Pa1(String str) {
        this.o = "others_homepage";
        this.p = str;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDismissFollowReq(C19439610ul event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Override // X.InterfaceC19335310dw
    public void setOnExitListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.j = listener;
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.diy.FollowRequestView", "com_ss_android_ugc_aweme_socialnotice_view_diyview_FollowRequestView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC19343410fF
    public final void J60(Exception exc) {
        ApiException apiException;
        C819590Vyk.LJFF(getContext(), exc, R.string.__res_0x7f110b41);
        if ((exc instanceof ApiServerException) && (apiException = (ApiException) exc) != null && apiException.getErrorCode() == 3078) {
            String str = this.f3963m;
            if (str == null) {
                str = "";
            }
            EventBusWrapper.post(new C110V(str));
            User user = this.q;
            if (user != null) {
                user.setFollowerReqStatus(0);
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new FollowRequestView$dismiss$1(0L, this, null), 2, null);
        }
    }

    @Override // X.InterfaceC19335310dw
    public final void ac1(User user) {
        String customVerify;
        String enterpriseVerifyReason;
        Integer numValueOf;
        String weiboVerify;
        if (user == null) {
            return;
        }
        this.q = user;
        UrlModel avatarThumb = user.getAvatarThumb();
        User user2 = this.q;
        UserCertInfo accountCertInfoStruct = null;
        if (user2 != null) {
            customVerify = user2.getCustomVerify();
        } else {
            customVerify = null;
        }
        User user3 = this.q;
        if (user3 != null) {
            enterpriseVerifyReason = user3.getEnterpriseVerifyReason();
        } else {
            enterpriseVerifyReason = null;
        }
        User user4 = this.q;
        if (user4 != null) {
            numValueOf = Integer.valueOf(user4.getVerificationType());
        } else {
            numValueOf = null;
        }
        User user5 = this.q;
        if (user5 != null) {
            weiboVerify = user5.getWeiboVerify();
        } else {
            weiboVerify = null;
        }
        User user6 = this.q;
        if (user6 != null) {
            accountCertInfoStruct = user6.getAccountCertInfoStruct();
        }
        UserVerify userVerify = new UserVerify(avatarThumb, customVerify, enterpriseVerifyReason, numValueOf, weiboVerify, accountCertInfoStruct);
        AvatarImageWithVerify mAiHead = getMAiHead();
        if (mAiHead != null) {
            mAiHead.setUserData(userVerify);
        }
        User user7 = this.q;
        DmtTextView mTvName = getMTvName();
        if (mTvName != null) {
            String strLIZIZ = "";
            if (user7 != null) {
                strLIZIZ = UserNameUtils.LIZIZ(user7, "");
            }
            mTvName.setText(strLIZIZ);
        }
        DmtTextView mTvId = getMTvId();
        if (mTvId != null) {
            mTvId.setText(getContext().getResources().getString(R.string.__res_0x7f1163ca));
        }
        C19442610vF c19442610vF = new C19442610vF((InterfaceC1382030lxW) getMFollowBtn(), (InterfaceC19442910vI) new C19321610bj() { // from class: X.10uh
            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZ() {
                return 19;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final void LJ(int i, User user8) throws Resources.NotFoundException {
                if (i == 0) {
                    C2242281Cil.LJI("follow_cancel", "inner_message_follow_card", user8, "homepage_message", null);
                    return;
                }
                this.LIZ.getMFollowBtn().LJIIIZ(i, 1);
                if (this.LIZ.f3964t.isRunning()) {
                    C19439110ug c19439110ug = this.LIZ;
                    c19439110ug.getClass();
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new FollowRequestView$dismiss$1(1000L, c19439110ug, null), 2, null);
                } else {
                    C19439110ug c19439110ug2 = this.LIZ;
                    c19439110ug2.getClass();
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new FollowRequestView$dismiss$1(0L, c19439110ug2, null), 2, null);
                }
                this.LIZ.getClass();
                C19442610vF c19442610vF2 = this.LIZ.k;
                if (c19442610vF2 != null && !TextUtils.equals(c19442610vF2.f3966t, "follow_by_click") && !TextUtils.isEmpty(c19442610vF2.f3966t)) {
                    return;
                }
                C19439110ug c19439110ug3 = this.LIZ;
                C2242281Cil.LJI("follow", c19439110ug3.o, user8, c19439110ug3.p, Integer.valueOf(i));
            }
        }, false);
        this.k = c19442610vF;
        c19442610vF.e = new InterfaceC19443510vO() { // from class: X.08yu
            @Override // X.InterfaceC19443510vO
            public final void LIZ(FollowStatus followStatus) {
                Intrinsics.checkNotNullParameter(followStatus, "followStatus");
                if (followStatus.getFollowStatus() != 0) {
                    C19439110ug c19439110ug = this.LIZ;
                    c19439110ug.getClass();
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new FollowRequestView$dismiss$1(0L, c19439110ug, null), 2, null);
                }
            }
        };
    }

    public C19439110ug(FragmentActivity fragmentActivity) throws Throwable {
        super(fragmentActivity);
        this.a = new LinkedHashMap();
        FollowRequestPresenter followRequestPresenter = new FollowRequestPresenter();
        this.b = followRequestPresenter;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 798));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 804));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 803));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 800));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 802));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 799));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 801));
        int iDip2Px = (int) UIUtils.dip2Px(fragmentActivity, 64.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(fragmentActivity, 72.0f);
        this.r = iDip2Px2;
        int iDip2Px3 = (int) UIUtils.dip2Px(fragmentActivity, 80.0f);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iDip2Px2, 0);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.setDuration(250L);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.10ui
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ConstraintLayout mApproveAndRefuseLayout = this.a.getMApproveAndRefuseLayout();
                if (mApproveAndRefuseLayout != null) {
                    mApproveAndRefuseLayout.setVisibility(8);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ConstraintLayout mApproveAndRefuseLayout = this.a.getMApproveAndRefuseLayout();
                if (mApproveAndRefuseLayout != null) {
                    mApproveAndRefuseLayout.setVisibility(4);
                }
                ConstraintLayout mApproveAndRefuseLayout2 = this.a.getMApproveAndRefuseLayout();
                int i = this.a.r;
                if (mApproveAndRefuseLayout2 != null) {
                    mApproveAndRefuseLayout2.getLayoutParams().width = i;
                    mApproveAndRefuseLayout2.requestLayout();
                }
            }
        });
        valueAnimatorOfInt.addUpdateListener(new AUListenerS222S0100000_38(this, 5));
        this.s = valueAnimatorOfInt;
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(iDip2Px, iDip2Px3);
        valueAnimatorOfInt2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt2.setDuration(250L);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt2, new AnimatorListenerAdapter() { // from class: X.10uj
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                FollowUserButton mFollowBtn = this.a.getMFollowBtn();
                if (mFollowBtn != null) {
                    mFollowBtn.setVisibility(0);
                }
            }
        });
        valueAnimatorOfInt2.addUpdateListener(new AUListenerS222S0100000_38(this, 4));
        this.f3964t = valueAnimatorOfInt2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragmentActivity), R.layout.__res_0x7f0d04ed, this, true);
        setTag("follow_req");
        DmtTextView mRefuseButton = getMRefuseButton();
        if (mRefuseButton != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, mRefuseButton, new ALambdaS511S0200000_38(mRefuseButton, this, 158));
            String strLIZIZ = RelationService.INSTANCE.abService().getButtonText().LIZIZ();
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                Intrinsics.checkNotNull(strLIZIZ);
                mRefuseButton.setText(strLIZIZ);
            }
        }
        DmtGradientDrawableTextView mApproveButton = getMApproveButton();
        if (mApproveButton != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, mApproveButton, new ALambdaS511S0200000_38(mApproveButton, this, 159));
            String strLIZ = RelationService.INSTANCE.abService().getButtonText().LIZ();
            if (strLIZ != null && strLIZ.length() != 0) {
                Intrinsics.checkNotNull(strLIZ);
                mApproveButton.setText(strLIZ);
            }
        }
        followRequestPresenter.LJJ(this);
    }

    @Override // X.InterfaceC19335310dw
    public final void oQ0(int i, String str) {
        this.f3963m = str;
        this.n = Integer.valueOf(i);
    }
}
