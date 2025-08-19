package X;

import Y.AObjectS161S0100000_23;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.locallife.aweme.groupon.container.impl.model.LaunchParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.basic.utils.NearbyUtils;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.container.common.fragment.NearbyContainerFragment;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeExecutor;
import com.ss.android.ugc.aweme.feed.event.RefreshFragmentType;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledFrameLayout;
import com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledImageView;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0cFE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1008610cFE extends C1B2O implements InterfaceC1007590cDa, InterfaceC1008650cFI {
    public NearbyContainerFragment l;

    /* renamed from: m, reason: collision with root package name */
    public View f2789m;
    public DoubleColorBallAnimationView n;
    public View o;
    public DmtTextView p;
    public View q;
    public View r;
    public VisibilityControlledFrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public VisibilityControlledImageView f2790t;
    public C14GN u;
    public boolean v;
    public AnimatorSet x;
    public final C1008600cFD w = new DebounceOnClickListener() { // from class: X.0cFD
        {
            super(500L);
        }

        @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
        public final void doClick(View v) {
            Intrinsics.checkNotNullParameter(v, "v");
            NearbyContainerFragment nearbyContainerFragment = this.a.l;
            if (nearbyContainerFragment != null && nearbyContainerFragment.isActive()) {
                C1008530cF6.LIZ(this.a.getContext(), NearbyPageType.TAB_NEARBY, null, null);
                C16EO.LJI();
                C994330bsC.LJIIIIZZ(false);
            }
        }
    };
    public boolean y = true;

    @Override // X.C1B2O
    public final String getEnterFrom() {
        return "homepage_fresh";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/notmaintenance/staggered/feed/ui/MainPageNearbyFullFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MainPageNearbyFullFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.C1B2O
    public final boolean nf(boolean z) {
        return false;
    }

    @Override // X.C1B2O
    public final void zV() {
        if (!getUserVisibleHint()) {
            return;
        }
        this.c = System.currentTimeMillis();
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null && animatorSet.isRunning()) {
            animatorSet.cancel();
        }
    }

    @Override // X.C1B2O
    public final void AV() {
        if (this.c != -1) {
            final long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
            if (jCurrentTimeMillis > 0) {
                if (Intrinsics.areEqual("nearby", this.d)) {
                    this.d = "homepage_fresh";
                }
                Worker.postWorker(new Runnable() { // from class: X.0cFF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        MobClickHelper.onEvent(this.a.getContext(), "stay_time", this.a.d, jCurrentTimeMillis, 0L);
                        this.a.vV(jCurrentTimeMillis);
                    }
                });
            }
            this.c = -1L;
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (!this.v) {
            NearbyContainerFragment nearbyContainerFragment = this.l;
            if (nearbyContainerFragment != null) {
                nearbyContainerFragment.setUserVisibleHint(true);
            }
            NearbyContainerFragment nearbyContainerFragment2 = this.l;
            if (nearbyContainerFragment2 != null) {
                nearbyContainerFragment2.handlePageResume(false);
            }
            this.v = true;
        }
        SharkMobHelper.LIZJ("unexpected_reach", "MainPageNearbyFullFragment#onResume", "", null);
    }

    @Override // X.InterfaceC1007590cDa
    public final void Qq0(float f) {
        VisibilityControlledImageView visibilityControlledImageView = this.f2790t;
        if (visibilityControlledImageView != null) {
            Intrinsics.checkNotNull(visibilityControlledImageView);
            visibilityControlledImageView.setAlpha(f);
        }
    }

    @Override // X.C1B2O
    public final void handlePageResume(boolean z) {
        super.handlePageResume(z);
        NearbyContainerFragment nearbyContainerFragment = this.l;
        if (nearbyContainerFragment != null) {
            nearbyContainerFragment.handlePageResume(z);
        }
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        super.handlePageStop(z);
        NearbyContainerFragment nearbyContainerFragment = this.l;
        if (nearbyContainerFragment != null) {
            nearbyContainerFragment.handlePageStop(z);
        }
    }

    public final void BV(String str) {
        View view = this.q;
        if (str == null) {
            str = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11300c);
            Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        }
        C0HHR.LIZ(view, str);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LJ(InterfaceC1007590cDa.class, this, activity);
        }
    }

    @Override // X.InterfaceC1007590cDa
    public final void yD0(String str) {
        if (isViewValid() && !TextUtils.isEmpty(str)) {
            DmtTextView dmtTextView = this.p;
            if (dmtTextView != null) {
                dmtTextView.setText(str);
            }
            BV(str);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (getActivity() != null) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
        NearbyContainerFragment nearbyContainerFragment = this.l;
        if (nearbyContainerFragment != null && nearbyContainerFragment.getUserVisibleHint() != z) {
            nearbyContainerFragment.setUserVisibleHint(z);
        }
    }

    @Subscribe
    public final void onSetCityNameEvent(C1006070cB8 c1006070cB8) {
        String str;
        NearbyCities.CityBean cityBean;
        NearbyCities.CityBean cityBean2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSetCityNameEvent: ");
        if (c1006070cB8 != null && (cityBean2 = c1006070cB8.LIZ) != null) {
            str = cityBean2.nearbyTabName;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        if (C01V9.LIZ) {
            String string = getString(R.string.__res_0x7f11300c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            DmtTextView dmtTextView = this.p;
            if (dmtTextView != null) {
                dmtTextView.setText(string);
            }
            BV(string);
            return;
        }
        if (!SimpleLocationHelper.Companion.isLocationEnabled() && C1006140cBF.LJIIIZ() == null) {
            String string2 = getString(R.string.__res_0x7f11300c);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            DmtTextView dmtTextView2 = this.p;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(string2);
            }
            BV(string2);
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ((C1000800c2d) ViewModelProviders.of(activity).get(C1000800c2d.class)).c.setValue(Boolean.TRUE);
        }
        if (c1006070cB8 != null && (cityBean = c1006070cB8.LIZ) != null && !TextUtils.isEmpty(cityBean.nearbyTabName)) {
            DmtTextView dmtTextView3 = this.p;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(c1006070cB8.LIZ.nearbyTabName);
            }
            BV(c1006070cB8.LIZ.nearbyTabName);
        }
    }

    @Subscribe
    public final void onDismissTitleTabEvent(C2209551BTa event) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        long j;
        Intrinsics.checkNotNullParameter(event, "event");
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null && animatorSet.isRunning()) {
            if (this.y == event.LIZ) {
                return;
            } else {
                animatorSet.cancel();
            }
        }
        if (this.s != null && this.r != null && this.f2790t != null) {
            this.y = event.LIZ;
            this.x = new AnimatorSet();
            if (!event.LIZ) {
                if (event.LIZIZ == 0) {
                    VisibilityControlledFrameLayout visibilityControlledFrameLayout = this.s;
                    Intrinsics.checkNotNull(visibilityControlledFrameLayout);
                    VisibilityControlledFrameLayout visibilityControlledFrameLayout2 = this.s;
                    Intrinsics.checkNotNull(visibilityControlledFrameLayout2);
                    VisibilityControlledFrameLayout visibilityControlledFrameLayout3 = this.s;
                    Intrinsics.checkNotNull(visibilityControlledFrameLayout3);
                    int height = visibilityControlledFrameLayout3.getHeight();
                    Intrinsics.checkNotNull(this.r);
                    objectAnimatorOfFloat = ObjectAnimator.ofFloat(visibilityControlledFrameLayout, "translationY", visibilityControlledFrameLayout2.getTranslationY(), -(height + r0.getHeight()));
                    Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
                    VisibilityControlledImageView visibilityControlledImageView = this.f2790t;
                    Intrinsics.checkNotNull(visibilityControlledImageView);
                    VisibilityControlledImageView visibilityControlledImageView2 = this.f2790t;
                    Intrinsics.checkNotNull(visibilityControlledImageView2);
                    VisibilityControlledImageView visibilityControlledImageView3 = this.f2790t;
                    Intrinsics.checkNotNull(visibilityControlledImageView3);
                    int height2 = visibilityControlledImageView3.getHeight();
                    Intrinsics.checkNotNull(this.r);
                    objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(visibilityControlledImageView, "translationY", visibilityControlledImageView2.getTranslationY(), -(height2 + r0.getHeight()));
                    Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
                } else {
                    VisibilityControlledFrameLayout visibilityControlledFrameLayout4 = this.s;
                    Intrinsics.checkNotNull(visibilityControlledFrameLayout4);
                    objectAnimatorOfFloat = ObjectAnimator.ofFloat(visibilityControlledFrameLayout4, "alpha", 1.0f, 0.0f);
                    Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
                    VisibilityControlledImageView visibilityControlledImageView4 = this.f2790t;
                    Intrinsics.checkNotNull(visibilityControlledImageView4);
                    objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(visibilityControlledImageView4, "alpha", 1.0f, 0.0f);
                    Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
                }
            } else {
                VisibilityControlledImageView visibilityControlledImageView5 = this.f2790t;
                Intrinsics.checkNotNull(visibilityControlledImageView5);
                visibilityControlledImageView5.setVisibility(0);
                VisibilityControlledFrameLayout visibilityControlledFrameLayout5 = this.s;
                Intrinsics.checkNotNull(visibilityControlledFrameLayout5);
                visibilityControlledFrameLayout5.setVisibility(0);
                if (event.LIZIZ == 0) {
                    VisibilityControlledFrameLayout visibilityControlledFrameLayout6 = this.s;
                    Intrinsics.checkNotNull(visibilityControlledFrameLayout6);
                    VisibilityControlledFrameLayout visibilityControlledFrameLayout7 = this.s;
                    Intrinsics.checkNotNull(visibilityControlledFrameLayout7);
                    objectAnimatorOfFloat = ObjectAnimator.ofFloat(visibilityControlledFrameLayout6, "translationY", visibilityControlledFrameLayout7.getTranslationY(), 0.0f);
                    Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
                    VisibilityControlledImageView visibilityControlledImageView6 = this.f2790t;
                    Intrinsics.checkNotNull(visibilityControlledImageView6);
                    VisibilityControlledImageView visibilityControlledImageView7 = this.f2790t;
                    Intrinsics.checkNotNull(visibilityControlledImageView7);
                    objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(visibilityControlledImageView6, "translationY", visibilityControlledImageView7.getTranslationY(), 0.0f);
                    Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
                } else {
                    VisibilityControlledFrameLayout visibilityControlledFrameLayout8 = this.s;
                    Intrinsics.checkNotNull(visibilityControlledFrameLayout8);
                    objectAnimatorOfFloat = ObjectAnimator.ofFloat(visibilityControlledFrameLayout8, "alpha", 0.0f, 1.0f);
                    Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
                    VisibilityControlledImageView visibilityControlledImageView8 = this.f2790t;
                    Intrinsics.checkNotNull(visibilityControlledImageView8);
                    objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(visibilityControlledImageView8, "alpha", 0.0f, 1.0f);
                    Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
                }
            }
            AnimatorSet animatorSet2 = this.x;
            if (animatorSet2 != null) {
                if (event.LIZIZ == 0) {
                    j = 300;
                } else {
                    j = 150;
                }
                animatorSet2.setDuration(j);
                animatorSet2.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
                animatorSet2.start();
            }
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        VisibilityControlledImageView visibilityControlledImageView;
        Intrinsics.checkNotNullParameter(view, "view");
        SharkMobHelper.LIZJ("unexpected_reach", "MainPageNearbyFullFragment#onViewCreated", "", null);
        super.onViewCreated(view, bundle);
        this.d = "homepage_fresh";
        String strLIZ = NearbyUtils.LIZ();
        DmtTextView dmtTextView = this.p;
        if (dmtTextView != null) {
            dmtTextView.setText(strLIZ);
        }
        View view2 = this.q;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, this.w);
        }
        BV(strLIZ);
        if (isViewValid() && (visibilityControlledImageView = this.f2790t) != null) {
            UIUtils.updateLayout(visibilityControlledImageView, -3, (int) (UIUtils.getStatusBarHeight(getContext()) + UIUtils.dip2Px(getContext(), 94.0f)));
            visibilityControlledImageView.setVisibility(0);
        }
        CleanModeExecutor.INSTANCE.observeNonHolderClean(this, this.d, new AObjectS161S0100000_23(this, 92));
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Bundle arguments;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d26a7, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Bundle bundle2 = new Bundle(2);
        bundle2.putInt("com.ss.android.ugc.aweme.intent.extra.FEED_TYPE", 7);
        bundle2.putString("com.ss.android.ugc.aweme.intent.extra.EVENT_TYPE", "nearby");
        NearbyContainerFragment nearbyContainerFragmentLIZ = C994430bsM.LIZ(new LaunchParams(NearbyPageType.TAB_NEARBY));
        nearbyContainerFragmentLIZ.setArguments(bundle2);
        this.l = nearbyContainerFragmentLIZ;
        if (getArguments() != null) {
            NearbyContainerFragment nearbyContainerFragment = this.l;
            if (nearbyContainerFragment != null && (arguments = nearbyContainerFragment.getArguments()) != null) {
                arguments.putAll(getArguments());
            } else {
                arguments = getArguments();
            }
            NearbyContainerFragment nearbyContainerFragment2 = this.l;
            if (nearbyContainerFragment2 != null) {
                nearbyContainerFragment2.setArguments(arguments);
            }
        }
        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        NearbyContainerFragment nearbyContainerFragment3 = this.l;
        Intrinsics.checkNotNull(nearbyContainerFragment3);
        fragmentTransactionBeginTransaction.replace(R.id.i53, nearbyContainerFragment3);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.status_bar);
        this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new LinearLayout.LayoutParams(-1, ScreenUtils.getStatusBarHeight()));
        }
        this.f2789m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.i1f);
        this.p = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.llb);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._22b_res_0x7f0abc83);
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.r21);
        this.n = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pxs);
        this.s = (VisibilityControlledFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2au_res_0x7f0ab82b);
        this.f2790t = (VisibilityControlledImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0qb_res_0x7f0aadf7);
        if (C8403039y.LIZ == 3 && C8403039y.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pxu);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pxt);
        }
        this.u = new C14GN(this.n, this.o, this.f2789m, null, null, this.q, 8, 8, RefreshFragmentType.OTHER);
        NearbyContainerFragment nearbyContainerFragment4 = this.l;
        if (nearbyContainerFragment4 != null) {
            nearbyContainerFragment4.Pf(new InterfaceC202449143g() { // from class: X.0cFG
                @Override // X.InterfaceC202449143g
                public final /* synthetic */ void LIZ(boolean z) {
                }

                @Override // X.InterfaceC202449143g
                public final void onRefreshStartManually() {
                    C14GN c14gn = this.LIZ.u;
                    if (c14gn != null) {
                        c14gn.onRefreshStartManually();
                    }
                }

                @Override // X.InterfaceC202449143g
                public final void onReleaseAndRefresh() {
                    C14GN c14gn = this.LIZ.u;
                    if (c14gn != null) {
                        c14gn.onReleaseAndRefresh();
                    }
                }

                @Override // X.InterfaceC202449143g
                public final void onReleaseAndScrollBack() {
                    C14GN c14gn = this.LIZ.u;
                    if (c14gn != null) {
                        c14gn.onReleaseAndScrollBack();
                    }
                }

                @Override // X.InterfaceC202449143g
                public final void onRefreshFinish() {
                    C14GN c14gn = this.LIZ.u;
                    if (c14gn != null) {
                        c14gn.onRefreshFinish();
                    }
                    View view = this.LIZ.q;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                }

                @Override // X.InterfaceC202449143g
                public final void onOverScroll(float f, float f2) {
                    C14GN c14gn = this.LIZ.u;
                    if (c14gn != null) {
                        c14gn.onOverScroll(f, f2);
                    }
                }
            });
        }
        SharkMobHelper.LIZJ("unexpected_reach", "MainPageNearbyFullFragment#onCreateView", "", null);
        this.d = "homepage_fresh";
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
