package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.contact.ui.BigContactGuideView;
import com.ss.android.ugc.aweme.feed.experiment.FollowFeedEmptyRecUserOpt;
import com.ss.android.ugc.aweme.hotsoon.feed.follow.ab.HtsFollowTwoColumnsAb;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.core.adapter.RecUserAdapter;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10dH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19331210dH extends FrameLayout implements AnonymousClass1400 {
    public final Fragment a;
    public final String b;
    public DmtDefaultView c;
    public View d;
    public View e;
    public boolean f;
    public View g;
    public boolean h;
    public boolean i;
    public boolean j;
    public final RecyclerView k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f3943m;
    public final Lazy n;

    @Override // X.AnonymousClass1400
    public View getEmptyView() {
        return this;
    }

    @Override // X.AnonymousClass1400
    public final void onPause() {
        this.h = false;
    }

    @Override // X.AnonymousClass1400
    public /* bridge */ /* synthetic */ void onProfileFollowEvent(C928630aAE c928630aAE) {
        C19331410dJ.LIZ(this, c928630aAE);
    }

    @Override // X.AnonymousClass1400
    public final void LIZ() {
        LIZJ();
    }

    public final String getEnterFrom() {
        return this.b;
    }

    public final Fragment getFragment() {
        return this.a;
    }

    static {
        new Object() { // from class: X.10dK
        };
    }

    private final C0FGY getMEmptyAdapter() {
        return (C0FGY) this.n.getValue();
    }

    public final C104P getMRecUserConfig() {
        return (C104P) this.l.getValue();
    }

    public final InterfaceC19329010cv getMRecUserListModule() {
        return (InterfaceC19329010cv) this.f3943m.getValue();
    }

    public static boolean LIZIZ() {
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && curUser.getFollowingCount() > 0) {
            return false;
        }
        return true;
    }

    public final int getRecommendType() {
        if (FollowFeedEmptyRecUserOpt.LIZ() && ((Number) FollowFeedEmptyRecUserOpt.LIZ.getValue()).intValue() == 1) {
            return 44;
        }
        return 2;
    }

    @Override // X.AnonymousClass1400
    public final void onResume() {
        if (!this.h && getVisibility() == 0) {
            if (this.i != (!ComplianceServiceProvider.businessService().isPersonalRecommendOn())) {
                this.i = !ComplianceServiceProvider.businessService().isPersonalRecommendOn();
                LIZJ();
            } else if (this.j != LIZIZ()) {
                this.j = LIZIZ();
                LIZJ();
            }
        }
        this.h = true;
    }

    public final void LIZJ() {
        int i;
        InterfaceC19329010cv mRecUserListModule;
        int i2;
        DmtDefaultView dmtDefaultView = null;
        if (!AccountProxyService.userService().isLogin()) {
            View view = this.g;
            if (view != null) {
                view.setVisibility(8);
            }
            DmtDefaultView dmtDefaultView2 = this.c;
            if (dmtDefaultView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDefaultView");
                dmtDefaultView2 = null;
            }
            ViewGroup.LayoutParams layoutParams = dmtDefaultView2.getLayoutParams();
            if (UIUtils.getScreenHeight(getContext()) <= C1102804Cx.LIZ(getContext(), 640.0f)) {
                layoutParams.height = C1102804Cx.LIZ(getContext(), 440.0f);
            } else {
                layoutParams.height = C1102804Cx.LIZ(getContext(), 460.0f);
            }
            DmtDefaultView dmtDefaultView3 = this.c;
            if (dmtDefaultView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDefaultView");
                dmtDefaultView3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtDefaultView3, layoutParams);
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            builder.placeHolderDrawable(ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f0840be));
            builder.title(R.string.__res_0x7f11635d);
            builder.desc(R.string.__res_0x7f1131ce);
            DmtDefaultStatus dmtDefaultStatus = builder.LIZ;
            dmtDefaultStatus.LJIIL = R.color.ConstTextInverse;
            dmtDefaultStatus.LJIJJ = true;
            builder.button(ButtonStyle.SOLID, R.string.__res_0x7f11b49f, new View.OnClickListener() { // from class: X.08Ms
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC2147508Ms.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC2147508Ms viewOnClickListenerC2147508Ms, View view2) {
                    String simpleName;
                    viewOnClickListenerC2147508Ms.getClass();
                    if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
                        AccountProxyService.showLogin(viewOnClickListenerC2147508Ms.a.getFragment().getActivity(), "homepage_follow", "click_follow_tab");
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC2147508Ms.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.gu.FeedFollowEmptyGuideView$initUnLoginView$status$1", "com_ss_android_ugc_aweme_feed_guide_FeedFollowEmptyGuideView$initUnLoginView$status$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            DmtDefaultView dmtDefaultView4 = this.c;
            if (dmtDefaultView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDefaultView");
                dmtDefaultView4 = null;
            }
            dmtDefaultView4.setStatus(dmtDefaultStatusBuild);
            DmtDefaultView dmtDefaultView5 = this.c;
            if (dmtDefaultView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDefaultView");
            } else {
                dmtDefaultView = dmtDefaultView5;
            }
            dmtDefaultView.LIZJ(Boolean.valueOf(!HtsFollowTwoColumnsAb.LIZ()));
            InterfaceC19329010cv mRecUserListModule2 = getMRecUserListModule();
            if (mRecUserListModule2 != null) {
                mRecUserListModule2.reset();
            }
            InterfaceC19329010cv mRecUserListModule3 = getMRecUserListModule();
            if (mRecUserListModule3 != null) {
                mRecUserListModule3.LJIIJJI(false);
            }
            this.f = false;
            return;
        }
        C19343610fH c19343610fH = C19343610fH.LIZIZ;
        if (c19343610fH.LIZIZ().LIZ() || (FollowFeedEmptyRecUserOpt.LIZ() && ((Number) FollowFeedEmptyRecUserOpt.LIZ.getValue()).intValue() == 1)) {
            View view2 = this.e;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLine");
                view2 = null;
            }
            view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06009d));
            DmtDefaultView dmtDefaultView6 = this.c;
            if (dmtDefaultView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDefaultView");
                dmtDefaultView6 = null;
            }
            ViewGroup.LayoutParams layoutParams2 = dmtDefaultView6.getLayoutParams();
            layoutParams2.height = C1102804Cx.LIZ(getContext(), 360.0f);
            DmtDefaultView dmtDefaultView7 = this.c;
            if (dmtDefaultView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDefaultView");
                dmtDefaultView7 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtDefaultView7, layoutParams2);
            if (LIZIZ()) {
                i = R.string.__res_0x7f1132ba;
            } else {
                i = R.string.__res_0x7f1131e2;
            }
            DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getContext());
            builder2.LIZLLL(R.drawable.__res_0x7f0840ab);
            builder2.title(i);
            builder2.desc(R.string.__res_0x7f11630e);
            DmtDefaultStatus dmtDefaultStatusBuild2 = builder2.build();
            DmtDefaultView dmtDefaultView8 = this.c;
            if (dmtDefaultView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDefaultView");
                dmtDefaultView8 = null;
            }
            dmtDefaultView8.setStatus(dmtDefaultStatusBuild2);
            DmtDefaultView dmtDefaultView9 = this.c;
            if (dmtDefaultView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDefaultView");
            } else {
                dmtDefaultView = dmtDefaultView9;
            }
            dmtDefaultView.LIZJ(Boolean.valueOf(!HtsFollowTwoColumnsAb.LIZ()));
            if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                InterfaceC19329010cv mRecUserListModule4 = getMRecUserListModule();
                if (mRecUserListModule4 != null) {
                    mRecUserListModule4.reset();
                }
                InterfaceC19329010cv mRecUserListModule5 = getMRecUserListModule();
                if (mRecUserListModule5 != null) {
                    mRecUserListModule5.LJIIJJI(false);
                }
                this.f = false;
            } else if (!this.f && (mRecUserListModule = getMRecUserListModule()) != null) {
                mRecUserListModule.LJIIIIZZ(new C104Q() { // from class: X.10dI
                    @Override // X.C104Q
                    public final void LIZIZ() {
                        InterfaceC19329010cv mRecUserListModule6 = this.LIZ.getMRecUserListModule();
                        if (mRecUserListModule6 != null) {
                            mRecUserListModule6.LJIIJJI(true);
                        }
                        InterfaceC19329010cv mRecUserListModule7 = this.LIZ.getMRecUserListModule();
                        if (mRecUserListModule7 != null) {
                            mRecUserListModule7.showLoadMoreLoading();
                        }
                    }

                    @Override // X.C104Q
                    public final void LIZ(Throwable throwable) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        InterfaceC19329010cv mRecUserListModule6 = this.LIZ.getMRecUserListModule();
                        if (mRecUserListModule6 != null) {
                            mRecUserListModule6.LJIIJJI(false);
                        }
                    }

                    @Override // X.C104Q
                    public final void LIZJ(boolean z) {
                        int i3;
                        InterfaceC19329010cv mRecUserListModule6 = this.LIZ.getMRecUserListModule();
                        if (mRecUserListModule6 != null) {
                            mRecUserListModule6.LJIIJJI(!z);
                        }
                        View view3 = this.LIZ.e;
                        if (view3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mLine");
                            view3 = null;
                        }
                        if (z) {
                            i3 = 8;
                        } else {
                            i3 = 0;
                        }
                        view3.setVisibility(i3);
                        this.LIZ.f = true;
                    }
                }, false, false);
            }
            View view3 = this.g;
            if (view3 != null) {
                view3.setVisibility(8);
                return;
            }
            return;
        }
        View view4 = this.g;
        if (view4 != null) {
            view4.setVisibility(0);
            View view5 = this.g;
            if (view5 != null) {
                view5.bringToFront();
            }
        } else {
            InterfaceC19333710dg interfaceC19333710dgLIZ = c19343610fH.LIZ();
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            BigContactGuideView bigContactGuideViewLJFF = interfaceC19333710dgLIZ.LJFF(context2, new C19330710dC(this.b));
            if (!HtsFollowTwoColumnsAb.LIZ()) {
                bigContactGuideViewLJFF.LJ();
            }
            bigContactGuideViewLJFF.LIZLLL((int) C085A.LIZIZ(44));
            bigContactGuideViewLJFF.setOnCheckContactClick(new ALambdaS850S0100000_19(this, 429));
            if (HtsFollowTwoColumnsAb.LIZ()) {
                i2 = R.color.white;
            } else {
                i2 = R.color.ConstBGInverse;
            }
            bigContactGuideViewLJFF.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i2));
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
            InterfaceC19331610dL interfaceC19331610dLDowngradeService = RelationService.INSTANCE.downgradeService();
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            marginLayoutParams.bottomMargin = interfaceC19331610dLDowngradeService.LIZ(context3);
            addView(bigContactGuideViewLJFF, marginLayoutParams);
            this.g = bigContactGuideViewLJFF;
        }
        DmtDefaultView dmtDefaultView10 = this.c;
        if (dmtDefaultView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDefaultView");
        } else {
            dmtDefaultView = dmtDefaultView10;
        }
        dmtDefaultView.LIZJ(Boolean.valueOf(!HtsFollowTwoColumnsAb.LIZ()));
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        int visibility = getVisibility();
        super.setVisibility(i);
        if (visibility != i && i == 0) {
            LIZJ();
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.gu.FeedFollowEmptyGuideView", "com_ss_android_ugc_aweme_feed_guide_FeedFollowEmptyGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19331210dH(Fragment fragment) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        Resources resources;
        super(fragment.requireContext());
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = "homepage_follow";
        RecyclerView recyclerView = new RecyclerView(getContext());
        this.k = recyclerView;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, ReportExperiment.MASK_REPORT));
        this.f3943m = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 241));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 239));
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(getContext(), 1));
        addView(recyclerView, new ViewGroup.LayoutParams(-1, -1));
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = (int) UIUtils.dip2Px(getContext(), 88.0f);
                Context context = getContext();
                int i2 = C14HE.LJIIL;
                C14HE c14he = C920003bv.LIZ;
                FragmentActivity activity = fragment.getActivity();
                c14he.getClass();
                marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(context, C14HE.LJIIIZ(activity));
            }
        } else {
            marginLayoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, marginLayoutParams);
        if (getMRecUserListModule() != null) {
            C19343610fH c19343610fH = C19343610fH.LIZIZ;
            C0FGY mEmptyAdapter = getMEmptyAdapter();
            InterfaceC19329010cv mRecUserListModule = getMRecUserListModule();
            RecUserAdapter recUserAdapterAdapter = mRecUserListModule != null ? mRecUserListModule.adapter() : null;
            Intrinsics.checkNotNull(recUserAdapterAdapter);
            recyclerView.setAdapter(c19343610fH.LJI(mEmptyAdapter, recUserAdapterAdapter));
            InterfaceC19329010cv mRecUserListModule2 = getMRecUserListModule();
            if (mRecUserListModule2 != null) {
                mRecUserListModule2.LJIIJJI(false);
            }
        } else {
            recyclerView.setAdapter(getMEmptyAdapter());
        }
        if (HtsFollowTwoColumnsAb.LIZ()) {
            i = R.color.white;
        } else {
            i = R.color.ConstBGInverse;
        }
        Context context2 = fragment.getContext();
        if (context2 != null && (resources = context2.getResources()) != null) {
            setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i));
        }
    }
}
