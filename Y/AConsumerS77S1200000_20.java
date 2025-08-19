package Y;

import X.C0XJU;
import X.C0XP2;
import X.C0XP6;
import X.C1BQX;
import X.C395330FVg;
import X.C849830XFi;
import X.C852830XQw;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsNitaView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarFragmentV2;
import com.ss.android.ugc.aweme.sidebar.ProfileSideBarFragment;
import com.ss.android.ugc.aweme.sidebar.SideBarNestedScrollView;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarDarkBgSetting;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarLoadOptV1AB;
import com.ss.android.ugc.aweme.sidebar.viewmodel.ProfileSideBarViewModel;
import io.reactivex.functions.Consumer;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class AConsumerS77S1200000_20 implements Consumer {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws Throwable {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS77S1200000_20 aConsumerS77S1200000_20, Object obj) {
        if (!((ProfileSideBarFragment) aConsumerS77S1200000_20.l1).isDestroyed()) {
            ProfileSideBarViewModel profileSideBarViewModel = ((ProfileSideBarFragment) aConsumerS77S1200000_20.l1).l;
            if (profileSideBarViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                profileSideBarViewModel = null;
            }
            Pair<C0XP2, C0XP2> pairYk1 = profileSideBarViewModel.Yk1();
            if (pairYk1 != null) {
                ProfileSideBarFragment profileSideBarFragment = (ProfileSideBarFragment) aConsumerS77S1200000_20.l1;
                profileSideBarFragment.zV(pairYk1);
                profileSideBarFragment.EV(pairYk1);
            }
            DoubleColorBallAnimationView doubleColorBallAnimationView = ((ProfileSideBarFragment) aConsumerS77S1200000_20.l1).D;
            if (doubleColorBallAnimationView != null) {
                doubleColorBallAnimationView.stopAnimate();
            }
            DoubleColorBallAnimationView doubleColorBallAnimationView2 = ((ProfileSideBarFragment) aConsumerS77S1200000_20.l1).D;
            if (doubleColorBallAnimationView2 != null) {
                doubleColorBallAnimationView2.setVisibility(8);
            }
            C0XP6 c0xp6 = C0XP6.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadView from:");
            sb.append(aConsumerS77S1200000_20.s0);
            sb.append(" end");
            c0xp6.LIZJ("ProfileSideBarFragment", StringBuilderCache.release(sb));
            Runnable runnable = (Runnable) aConsumerS77S1200000_20.l2;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        C0XP6 c0xp62 = C0XP6.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("loadView from:");
        sb2.append(aConsumerS77S1200000_20.s0);
        sb2.append(" failed by destroy");
        c0xp62.LIZJ("ProfileSideBarFragment", StringBuilderCache.release(sb2));
    }

    public static final void accept$1(AConsumerS77S1200000_20 aConsumerS77S1200000_20, Object obj) throws Throwable {
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        LinearLayout linearLayout;
        SideBarNestedScrollView sideBarNestedScrollView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup2;
        C395330FVg c395330FVgLIZIZ = C852830XQw.LIZIZ();
        if (c395330FVgLIZIZ != null) {
            c395330FVgLIZIZ.LIZIZ("thread_switch");
        }
        if (!((HomeSideBarFragmentV2) aConsumerS77S1200000_20.l1).isDestroyed() && ((HomeSideBarFragmentV2) aConsumerS77S1200000_20.l1).getActivity() != null) {
            if (((HomeSideBarFragmentV2) aConsumerS77S1200000_20.l1).P) {
                C395330FVg c395330FVgLIZIZ2 = C852830XQw.LIZIZ();
                if (c395330FVgLIZIZ2 != null) {
                    c395330FVgLIZIZ2.LIZJ("dispatch_create");
                }
                ((HomeSideBarFragmentV2) aConsumerS77S1200000_20.l1).x.LJIILIIL();
                C395330FVg c395330FVgLIZIZ3 = C852830XQw.LIZIZ();
                if (c395330FVgLIZIZ3 != null) {
                    c395330FVgLIZIZ3.LIZIZ("dispatch_create");
                }
                final HomeSideBarFragmentV2 homeSideBarFragmentV2 = (HomeSideBarFragmentV2) aConsumerS77S1200000_20.l1;
                HomeSideBarContainerViewModel homeSideBarContainerViewModel = null;
                if (!homeSideBarFragmentV2.f12656O && homeSideBarFragmentV2.isViewValid()) {
                    homeSideBarFragmentV2.f12656O = true;
                    View view = homeSideBarFragmentV2.getView();
                    if (view instanceof ViewGroup) {
                        viewGroup = (ViewGroup) view;
                    } else {
                        viewGroup = null;
                    }
                    if (SideBarLoadOptV1AB.LIZ()) {
                        AbsNitaView absNitaView = (AbsNitaView) Nita.INSTANCE.getNitaView("SideBarContainerNitaView");
                        FragmentActivity fragmentActivityRequireActivity = homeSideBarFragmentV2.requireActivity();
                        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = absNitaView.getView(R.layout.__res_0x7f0d15a4, fragmentActivityRequireActivity, true);
                        if (viewGroup != null) {
                            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        }
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(homeSideBarFragmentV2.requireContext()), R.layout.__res_0x7f0d15a3, viewGroup, true);
                    }
                    C1BQX c1bqx = C1BQX.LIZIZ;
                    c1bqx.LIZLLL("HomeSideBarFragV2", "initRootView");
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d0e);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    }
                    HomeSideBarContainerViewModel homeSideBarContainerViewModel2 = homeSideBarFragmentV2.z;
                    if (homeSideBarContainerViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                        homeSideBarContainerViewModel2 = null;
                    }
                    if (homeSideBarContainerViewModel2.kl1()) {
                        if (HomeSideBarDarkBgSetting.LIZ()) {
                            i = R.color.__res_0x7f060e02;
                        } else {
                            i = R.color.__res_0x7f060e01;
                        }
                    } else {
                        i = R.color.__res_0x7f060e03;
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(homeSideBarFragmentV2.requireContext(), i));
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.emv)) != null) {
                        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = DuxUnitExtensionKt.dp2px(C849830XFi.LJI());
                        ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = DuxUnitExtensionKt.dp2px(C849830XFi.LJI());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, linearLayout.getLayoutParams());
                    } else {
                        linearLayout = null;
                    }
                    homeSideBarFragmentV2.E = linearLayout;
                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) && (viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) != null) {
                        viewGroup2.setDescendantFocusability(393216);
                    }
                    int statusBarHeight = UIUtils.getStatusBarHeight(homeSideBarFragmentV2.getContext());
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._00y_res_0x7f0aafb6)) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new LinearLayout.LayoutParams(-1, statusBarHeight));
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("initStatusBarView, height:");
                    sb.append(statusBarHeight);
                    sb.append(" dp:");
                    sb.append(DuxUnitExtensionKt.LIZ(Integer.valueOf(statusBarHeight)));
                    c1bqx.LIZLLL("HomeSideBarFragV2", StringBuilderCache.release(sb));
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                        sideBarNestedScrollView = (SideBarNestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.sr_);
                    } else {
                        sideBarNestedScrollView = null;
                    }
                    homeSideBarFragmentV2.S = sideBarNestedScrollView;
                    if (sideBarNestedScrollView != null) {
                        sideBarNestedScrollView.setScrollStateChangedListener(new C0XJU() { // from class: X.0XRV
                            @Override // X.C0XJU
                            public final void onStateChanged(int i2) {
                                if (i2 == 2) {
                                    homeSideBarFragmentV2.wV();
                                }
                            }
                        });
                    }
                }
                HomeSideBarFragmentV2 homeSideBarFragmentV22 = (HomeSideBarFragmentV2) aConsumerS77S1200000_20.l1;
                HomeSideBarContainerViewModel homeSideBarContainerViewModel3 = homeSideBarFragmentV22.z;
                if (homeSideBarContainerViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                } else {
                    homeSideBarContainerViewModel = homeSideBarContainerViewModel3;
                }
                homeSideBarFragmentV22.FV(homeSideBarContainerViewModel.bl1());
                DoubleColorBallAnimationView doubleColorBallAnimationView = ((HomeSideBarFragmentV2) aConsumerS77S1200000_20.l1).H;
                if (doubleColorBallAnimationView != null) {
                    doubleColorBallAnimationView.stopAnimate();
                }
                DoubleColorBallAnimationView doubleColorBallAnimationView2 = ((HomeSideBarFragmentV2) aConsumerS77S1200000_20.l1).H;
                if (doubleColorBallAnimationView2 != null) {
                    doubleColorBallAnimationView2.setVisibility(8);
                }
                C1BQX c1bqx2 = C1BQX.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadView from:");
                sb2.append(aConsumerS77S1200000_20.s0);
                sb2.append(" end");
                c1bqx2.LIZLLL("HomeSideBarFragV2", StringBuilderCache.release(sb2));
            }
            C395330FVg c395330FVgLIZIZ4 = C852830XQw.LIZIZ();
            if (c395330FVgLIZIZ4 != null) {
                c395330FVgLIZIZ4.LIZIZ("load_page_view_all");
            }
            Runnable runnable = (Runnable) aConsumerS77S1200000_20.l2;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        C1BQX c1bqx3 = C1BQX.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("loadView from:");
        sb3.append(aConsumerS77S1200000_20.s0);
        sb3.append(" failed by destroy");
        c1bqx3.LIZLLL("HomeSideBarFragV2", StringBuilderCache.release(sb3));
    }

    public AConsumerS77S1200000_20(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
    }
}
