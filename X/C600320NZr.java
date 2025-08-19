package X;

import Y.AConsumerS101S0100000_14;
import Y.AFunctionS447S0100000_14;
import Y.AObjectS152S0100000_14;
import Y.AObjectS97S0101000_6;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.rxjava.ECObservable;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.setting.ECStoreSettings;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.shopping.store.tabkit.TabKitPresenter;
import com.bytedance.android.shopping.store.tabkit.view.MixTabLayout;
import com.bytedance.android.ui.base.widget.tablayout.ECTabLayout;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0NZr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C600320NZr extends ECShopBasePresenter implements ByteXGenericLifecycleObserver {
    public ImmersionBar r;
    public FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f1862t;
    public boolean u;
    public Disposable v;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
            return;
        }
        if (event == Lifecycle.Event.ON_START) {
            onStart();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        Disposable disposable = this.v;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        i0().getLifecycle().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if ((W() || X()) && !e0()) {
            d0().getClass();
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        ImmersionBar immersionBar = this.r;
        if (immersionBar != null) {
            immersionBar.destroy();
        }
        C0O0X.LIZJ("shop_visit_seconds", PostActionType.END_DURATION);
    }

    public final void Q0() {
        C598100NRd value;
        List<C598120NRf> list;
        TabKitPresenter tabKitPresenter;
        MixTabLayout mixTabLayout;
        if (!this.u && isFullScreen() && (value = d0().p.getValue()) != null && (list = value.LIZIZ) != null && !list.isEmpty()) {
            final HorizontalScrollView nativeTabLayout = null;
            if ((!false) && list != null) {
                Fragment fragment = this.a;
                if (fragment instanceof AbstractC603220NeX) {
                    AbstractC603220NeX abstractC603220NeX = (AbstractC603220NeX) fragment;
                    if (abstractC603220NeX != null && (tabKitPresenter = abstractC603220NeX.e) != null && (mixTabLayout = tabKitPresenter.f) != null) {
                        nativeTabLayout = mixTabLayout.getNativeTabLayout();
                    }
                } else {
                    nativeTabLayout = (HorizontalScrollView) getQuery().find(R.id.g_y_res_0x7f0a32c7).view();
                }
                final int i = 0;
                boolean z = false;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    final C598120NRf c598120NRf = (C598120NRf) obj;
                    String str = c598120NRf.LJJI;
                    if (!z && str != null && !StringsKt__StringsKt.isBlank(str)) {
                        String strLJII = c0().LJII(M0(c598120NRf.LIZLLL), GeckoXAdapter.INVALID_BUCKET_ID);
                        if (Intrinsics.areEqual(strLJII, GeckoXAdapter.INVALID_BUCKET_ID) || !Intrinsics.areEqual(strLJII, ProfileManager.VERSION)) {
                            TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.0NdP
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    TabLayout tabLayout;
                                    TabLayout.Tab tabAt;
                                    View customView;
                                    ECTabLayout eCTabLayout;
                                    ECTabLayout.Tab tabAt2;
                                    View customView2;
                                    if (this.a.a instanceof InterfaceC603750NfO) {
                                        HorizontalScrollView horizontalScrollView = nativeTabLayout;
                                        if ((horizontalScrollView instanceof ECTabLayout) && (eCTabLayout = (ECTabLayout) horizontalScrollView) != null && i < eCTabLayout.getTabCount() && (tabAt2 = eCTabLayout.getTabAt(i)) != null && (customView2 = tabAt2.getCustomView()) != null) {
                                            this.a.S0(customView2, c598120NRf);
                                            return;
                                        }
                                        return;
                                    }
                                    HorizontalScrollView horizontalScrollView2 = nativeTabLayout;
                                    if (!(horizontalScrollView2 instanceof TabLayout) || (tabLayout = (TabLayout) horizontalScrollView2) == null || i >= tabLayout.getTabCount() || (tabAt = tabLayout.getTabAt(i)) == null || (customView = tabAt.getCustomView()) == null) {
                                        return;
                                    }
                                    this.a.S0(customView, c598120NRf);
                                }
                            });
                            z = true;
                        }
                    }
                    i = i2;
                }
                if (!Intrinsics.areEqual(d0().B4.getValue(), Boolean.TRUE)) {
                    d0().B4.LIZ(Boolean.FALSE);
                }
                this.u = true;
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        Long lValueOf;
        long jLIZIZ;
        Disposable disposable;
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("product_list_pitaya");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("intervalTime=");
        Lazy lazy = ECStoreSettings.LIZ;
        C600330NZs c600330NZs = (C600330NZs) lazy.getValue();
        if (c600330NZs != null) {
            lValueOf = Long.valueOf(c600330NZs.LIZIZ());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        C600330NZs c600330NZs2 = (C600330NZs) lazy.getValue();
        if (c600330NZs2 != null) {
            jLIZIZ = c600330NZs2.LIZIZ();
        } else {
            jLIZIZ = 10;
        }
        Disposable disposable2 = this.v;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.v) != null) {
            disposable.dispose();
        }
        Observable<R> map = ECObservable.interval(0L, jLIZIZ, TimeUnit.SECONDS).map(new AFunctionS447S0100000_14(AFLambdaS368S0000000_14.get$arr$(148), 5));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        this.v = SchedulerUtilKt.io2main(map).subscribe(new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(149), 53), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(150), 53));
    }

    public C600320NZr(Fragment fragment) {
        super(fragment);
    }

    public final void R0(int i) {
        Activity activity;
        Window window;
        Context context = getQContext().context();
        if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, i);
        }
    }

    public final String M0(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ec_store_flag_");
        sb.append(i);
        sb.append("_hint_displayed_");
        sb.append((String) this.c.getValue());
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ColorDrawable colorDrawable;
        int iX0;
        Object objCreateFailure;
        ImmersionBar immersionBarWith;
        i0().getLifecycle().addObserver(this);
        boolean zE0 = e0();
        R0(C363000E4x.LIZLLL(R.color.__res_0x7f060b5d, getQContext().context()));
        d0().G.LIZIZ(i0(), new AObjectS152S0100000_14(this, 85), false);
        View view = getView();
        ViewGroup viewGroup = null;
        if (zE0) {
            colorDrawable = null;
        } else {
            colorDrawable = new ColorDrawable(C363000E4x.LIZLLL(R.color.__res_0x7f060b5b, getQContext().context()));
        }
        C363000E4x.LJ(view, colorDrawable);
        if (d0().Dl1()) {
            int statusBarHeight = StatusBarUtils.getStatusBarHeight(getQContext().activity());
            View viewLIZ = C0NMO.LIZ(getQuery().find(R.id.g5t));
            if (viewLIZ != null) {
                C0DU9.LIZLLL(viewLIZ, statusBarHeight + C357840Dtj.LIZIZ(44));
            }
        }
        if (!d0().Cl1() && !d0().Dl1()) {
            if (this.r == null) {
                if (!d0().f.getOpenByFragment()) {
                    Activity activityFindActivity = ECUIExtensionsKt.findActivity(getQContext().context());
                    if (activityFindActivity != null) {
                        immersionBarWith = ImmersionBar.with(activityFindActivity);
                    } else {
                        immersionBarWith = null;
                    }
                    this.r = immersionBarWith;
                } else {
                    DialogFragment dialogFragmentB0 = b0();
                    if (dialogFragmentB0 != null) {
                        try {
                            objCreateFailure = ImmersionBar.with(dialogFragmentB0);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hom.pre.ECShopRootPresenter", "instabar", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        this.r = (ImmersionBar) objCreateFailure;
                    }
                }
            }
            ImmersionBar immersionBar = this.r;
            if (immersionBar != null && (!e0())) {
                immersionBar.statusBarDarkFont(true);
                immersionBar.init();
            }
        }
        if (d0().f.isPreview()) {
            View view2 = getQuery().find(R.id.g_x_res_0x7f0a3316).view();
            view2.setVisibility(0);
            C0OCV c0ocv = new C0OCV(getQContext().context(), PluginResourcesKt.string(getQContext().context(), R.string.__res_0x7f11833f));
            int i = C363000E4x.LIZ;
            view2.setBackground(c0ocv);
        }
        d0().y2.LIZIZ(i0(), new AObjectS97S0101000_6(StatusBarUtils.getStatusBarHeight(getQContext().activity()), getQuery().find(R.id.g8__res_0x7f0a3283).view(), 1), false);
        this.s = (FrameLayout) getQuery().find(R.id.g_k).view();
        View view3 = getQuery().find(R.id.g83).view();
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams != null && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (!zE0 && !D0()) {
                iX0 = x0();
            } else {
                iX0 = 0;
            }
            marginLayoutParams.bottomMargin = iX0;
        }
        view3.requestLayout();
        ViewGroup viewGroup2 = (ViewGroup) getQuery().find(R.id.g_x_res_0x7f0a32c6).view();
        ViewGroup.LayoutParams layoutParams2 = viewGroup2.getLayoutParams();
        layoutParams2.height = x0();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams2);
        viewGroup2.setBackgroundColor(C363000E4x.LIZLLL(R.color.__res_0x7f060b3c, getQContext().context()));
        this.f1862t = viewGroup2;
        d0().f7288m.LIZIZ(i0(), new AObjectS152S0100000_14(this, 77), false);
        if (D0()) {
            ViewGroup viewGroup3 = this.f1862t;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootTabBarContainer");
            } else {
                viewGroup = viewGroup3;
            }
            viewGroup.setVisibility(8);
        }
        d0().f7289t.LIZIZ(i0(), new AObjectS152S0100000_14(this, 78), false);
        d0().k4.LIZIZ(i0(), new AObjectS152S0100000_14(this, 79), false);
        d0().n4.LIZIZ(i0(), new AObjectS152S0100000_14(this, 80), false);
        d0().p.LIZIZ(i0(), new AObjectS152S0100000_14(this, 81), false);
    }

    public final void S0(View view, C598120NRf c598120NRf) {
        long jLongValue;
        int i = c598120NRf.LIZLLL;
        SharedPrefHelper sharedPrefHelperC0 = c0();
        sharedPrefHelperC0.LJIIIZ(ProfileManager.VERSION, M0(i));
        sharedPrefHelperC0.LIZ();
        d0().B4.LIZ(Boolean.TRUE);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C345090DYa c345090DYa = new C345090DYa(context, i0());
        FrameLayout container = this.s;
        if (container == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tipsContainer");
            container = null;
        }
        String str = c598120NRf.LJJI;
        if (str == null) {
            str = "";
        }
        Long l = c598120NRf.LJJIFFI;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = PageSessionHandleDelay.DEFAULT;
        }
        Long lValueOf = Long.valueOf(jLongValue);
        Intrinsics.checkNotNullParameter(container, "container");
        c345090DYa.h = view;
        c345090DYa.i = container;
        c345090DYa.j = str;
        c345090DYa.k = lValueOf;
        C600710NaU.LIZ.LIZ(i0()).LIZ(C600390NZy.d, c345090DYa);
    }
}
