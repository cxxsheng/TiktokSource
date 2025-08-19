package X;

import Y.AObserverS256S0100000_26;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.commodity.helper.CommodityHasMoreTabHelper;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchHeaderBackgroundConfig;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.legou.biz.api.goldbooster.ILegouGoldBoosterBizService;
import com.ss.android.ugc.aweme.search.common.ECSearchFragment;
import com.ss.android.ugc.aweme.search.common.ambient.helper.ECBgScrollHelper;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.tab.ECSearchTabViewModel;
import com.ss.android.ugc.aweme.search.common.tab.ECTabFeedManager;
import com.ss.android.ugc.aweme.search.common.tab.OnECTabFeedPageChangeListener;
import com.ss.android.ugc.aweme.search.common.tab.guide.ECTabGuideHelper;
import com.ss.android.ugc.aweme.search.common.viewpager.customview.ECLazyRtlViewPager;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.settings.SearchTabIndexRollbackSwitchSettings;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gZc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1175010gZc extends AmeBaseFragment {
    public static final /* synthetic */ int p = 0;
    public ECSearchParam c;
    public C1174820gZJ d;
    public C1174840gZL e;
    public C1174450gYi f;
    public ViewPager g;
    public ViewGroup h;
    public DmtTabLayout j;
    public ECSearchTabViewModel k;
    public OnECTabFeedPageChangeListener l;

    /* renamed from: m, reason: collision with root package name */
    public C1175030gZe f2977m;
    public C1175040gZf n;
    public final C1175120gZn o = new C1175120gZn();

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/common/ECSearchContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ECSearchContainerFragment";
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        DmtTabLayout dmtTabLayout = this.j;
        if (dmtTabLayout != null) {
            BV(dmtTabLayout.getSelectedTabPosition());
        }
    }

    public final Fragment uV() {
        C1174820gZJ c1174820gZJ = this.d;
        if (c1174820gZJ == null) {
            return null;
        }
        return c1174820gZJ.g;
    }

    public final View wV() {
        Fragment fragmentVV = vV();
        if (fragmentVV != null) {
            return fragmentVV.getView();
        }
        return null;
    }

    public final Fragment vV() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null && !parentFragment.isDetached() && (parentFragment instanceof ECSearchFragment)) {
            return parentFragment;
        }
        return null;
    }

    public final void zV() {
        int i;
        C1175040gZf c1175040gZf = this.n;
        if (c1175040gZf != null) {
            int iLIZIZ = c1175040gZf.LIZIZ();
            if (iLIZIZ != 0) {
                if (iLIZIZ == 1 && (i = c1175040gZf.LJI) > 0) {
                    View view = c1175040gZf.LIZIZ;
                    if (view != null) {
                        view.scrollBy(0, -i);
                    }
                    c1175040gZf.LJ(0);
                    return;
                }
                return;
            }
            c1175040gZf.LJ(0);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    public final void BV(int i) {
        this.l.j = i;
        this.k.Yk1().setValue(Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        if (this.c == null && getArguments() != null) {
            this.c = (ECSearchParam) getArguments().getSerializable("result_param");
        }
        if (getActivity() != null) {
            getActivity();
            this.k = C2038507rw.LIZ(getParentFragment());
        }
    }

    public final void CV(boolean z) {
        View view;
        int measuredHeight;
        Integer numValueOf;
        ViewGroup viewGroup = this.h;
        boolean z2 = false;
        if (viewGroup != null) {
            if (viewGroup.getVisibility() != 0 && z) {
                this.h.setVisibility(0);
            } else if (this.h.getVisibility() != 8 && !z) {
                this.h.setVisibility(8);
            }
        }
        if (SearchTabIndexRollbackSwitchSettings.LIZIZ(this.c)) {
            DmtTabLayout dmtTabLayout = this.j;
            if (dmtTabLayout != null) {
                if (dmtTabLayout.getVisibility() != 0 && z) {
                    this.j.setVisibility(0);
                } else if (this.j.getVisibility() != 8 && !z) {
                    this.j.setVisibility(8);
                }
            }
            C1175030gZe c1175030gZe = this.f2977m;
            if (c1175030gZe != null && (view = c1175030gZe.LIZIZ) != null && view.getMeasuredHeight() != 0) {
                View view2 = c1175030gZe.LIZIZ;
                if (view2 != null) {
                    measuredHeight = view2.getMeasuredHeight();
                } else {
                    measuredHeight = 0;
                }
                int i = measuredHeight + c1175030gZe.LJII;
                ViewGroup viewGroup2 = c1175030gZe.LIZ;
                if (viewGroup2 != null && viewGroup2.getVisibility() == 8) {
                    z2 = true;
                }
                Integer numValueOf2 = null;
                if (z2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("resetViewpagerHeight tab不可见 rootView ");
                    View view3 = c1175030gZe.LIZIZ;
                    if (view3 != null) {
                        numValueOf2 = Integer.valueOf(view3.getMeasuredHeight());
                    }
                    sb.append(numValueOf2);
                    sb.append(" totalSlideUp ");
                    sb.append(c1175030gZe.LJII);
                    StringBuilderCache.release(sb);
                    c1175030gZe.LJIIIZ(i);
                    return;
                }
                int i2 = i - c1175030gZe.LJI;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("resetViewpagerHeight tab不可见 rootView ");
                View view4 = c1175030gZe.LIZIZ;
                if (view4 != null) {
                    numValueOf = Integer.valueOf(view4.getMeasuredHeight());
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                sb2.append(" tempTabLayoutContainerHeight ");
                sb2.append(c1175030gZe.LJI);
                sb2.append(" tabLayoutContainerHeight ");
                ViewGroup viewGroup3 = c1175030gZe.LIZ;
                if (viewGroup3 != null) {
                    numValueOf2 = Integer.valueOf(viewGroup3.getMeasuredHeight());
                }
                sb2.append(numValueOf2);
                sb2.append(" totalSlideUp ");
                sb2.append(c1175030gZe.LJII);
                StringBuilderCache.release(sb2);
                c1175030gZe.LJIIIZ(i2);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:199:0x011b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x015b  */
    /* JADX WARN: Type inference failed for: r2v22, types: [androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r2v25, types: [androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r2v28, types: [androidx.fragment.app.Fragment] */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onEvent(X.C1175130gZo r18) {
        /*
            Method dump skipped, instructions count: 972
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1175010gZc.onEvent(X.0gZo):void");
    }

    public final void AV(int i, boolean z) {
        if (i < 0) {
            C1174860gZN c1174860gZN = new C1174860gZN();
            c1174860gZN.LJ("jump_search_tab_index_invalid");
            c1174860gZN.LIZLLL();
            i = 0;
        } else {
            C1174820gZJ c1174820gZJ = this.d;
            if (c1174820gZJ != null && i >= c1174820gZJ.getCount()) {
                i = this.d.getCount() - 1;
            }
        }
        if (this.g != null) {
            C1174770gZE c1174770gZELIZ = C1174180gYH.LIZ(getParentFragment());
            if (c1174770gZELIZ != null) {
                if (!z) {
                    c1174770gZELIZ.LIZ = false;
                } else {
                    c1174770gZELIZ.LIZIZ = true;
                }
            }
            this.g.setCurrentItem(i, false);
        }
    }

    public final void xV(int i, ECSearchParam eCSearchParam) {
        this.c = eCSearchParam;
        C1174820gZJ c1174820gZJ = this.d;
        c1174820gZJ.getClass();
        ArrayList arrayList = new ArrayList(c1174820gZJ.f);
        T t2 = this.d.g;
        if (this.g.getCurrentItem() != i && t2 != 0) {
            t2.setUserVisibleHint(false);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC1175140gZp) it.next()).kn(eCSearchParam);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        int iDp2px;
        int measuredHeight;
        int measuredHeight2;
        int measuredHeight3;
        ECSearchParam eCSearchParam;
        SearchEnterParam searchEnterParam;
        int iZ80;
        ECTabFeedManager eCTabFeedManagerLIZ;
        ECBgScrollHelper eCBgScrollHelper;
        String tabType;
        TabFeedModel tabFeedModelZk1;
        super.onViewCreated(view, bundle);
        if (getActivity() == null) {
            this.e = new C1174840gZL(null, this.c);
        } else {
            getActivity();
            this.e = new C1174840gZL(C0YNH.LIZ(getParentFragment()), this.c);
        }
        this.d = new C1174820gZJ(getChildFragmentManager(), this.e);
        ViewPager viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4t1_res_0x7f0ac7d0);
        this.g = viewPager;
        int measuredHeight4 = 0;
        viewPager.setOffscreenPageLimit(0);
        this.g.setAdapter(this.d);
        this.h = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zuy);
        ViewPager viewPager2 = this.g;
        if (viewPager2 != null) {
            viewPager2.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0gZY
                public int a = -1;
                public boolean b;

                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    if (i != 1) {
                        if (i == 2 && this.a != 1) {
                            this.b = false;
                        }
                    } else {
                        this.b = true;
                    }
                    this.a = i;
                }

                /* JADX WARN: Removed duplicated region for block: B:32:0x0072  */
                /* JADX WARN: Removed duplicated region for block: B:36:0x007e  */
                /* JADX WARN: Removed duplicated region for block: B:39:0x0096  */
                /* JADX WARN: Removed duplicated region for block: B:48:0x00c2  */
                /* JADX WARN: Removed duplicated region for block: B:49:0x00c4  */
                /* JADX WARN: Removed duplicated region for block: B:57:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onPageSelected(int r13) {
                    /*
                        r12 = this;
                        X.0gZc r0 = r12.c
                        androidx.fragment.app.Fragment r0 = r0.getParentFragment()
                        X.0gZE r4 = X.C1174180gYH.LIZ(r0)
                        r3 = 1
                        if (r4 == 0) goto Lca
                        boolean r2 = r4.LIZ
                    Lf:
                        int r1 = r12.a
                        r0 = -1
                        if (r1 == r0) goto Lc1
                        boolean r0 = r12.b
                        if (r0 == 0) goto Lc1
                        if (r2 == 0) goto Lc1
                        X.0gZc r1 = r12.c
                        com.ss.android.ugc.aweme.search.common.bean.ECSearchParam r0 = r1.c
                        boolean r0 = com.ss.android.ugc.aweme.settings.SearchTabIndexRollbackSwitchSettings.LIZIZ(r0)
                        if (r0 == 0) goto L2d
                        X.0gZe r1 = r1.f2977m
                        if (r1 == 0) goto L2d
                        java.lang.Boolean r0 = java.lang.Boolean.FALSE
                        r1.resetTabLayout(r0)
                    L2d:
                        boolean r0 = X.C1174280gYR.LIZ()
                        if (r0 == 0) goto L41
                        X.0gZc r0 = r12.c
                        r0.zV()
                        X.0gZc r0 = r12.c
                        X.0gYi r0 = r0.f
                        if (r0 == 0) goto L41
                        r0.LIZ()
                    L41:
                        r2 = 0
                        r12.b = r2
                        X.0glf r1 = X.C1182480glf.LIZ
                        r0 = 6
                        r7 = 0
                        X.C1182480glf.LJI(r1, r0, r7, r7, r0)
                        if (r4 == 0) goto L51
                        r4.LIZIZ = r3
                        int r2 = r4.LIZLLL
                    L51:
                        X.0gZc r0 = r12.c
                        androidx.fragment.app.FragmentActivity r3 = r0.getActivity()
                        if (r3 == 0) goto Lc7
                        X.0gZc r0 = r12.c
                        androidx.fragment.app.Fragment r0 = r0.getParentFragment()
                        com.ss.android.ugc.aweme.search.common.tab.ECTabFeedManager r1 = X.C0YNH.LIZ(r0)
                        if (r1 == 0) goto Lc8
                        com.ss.android.ugc.aweme.framework.tab.TabFeedModel r0 = r1.Zk1(r2)
                        if (r0 == 0) goto Lc8
                        java.lang.String r9 = r0.getTabType()
                    L6f:
                        r4 = r13
                        if (r1 == 0) goto Lc4
                        com.ss.android.ugc.aweme.framework.tab.TabFeedModel r2 = r1.Zk1(r4)
                        if (r2 == 0) goto Lc5
                        java.lang.String r10 = r2.getTabType()
                    L7c:
                        if (r3 == 0) goto Lc2
                        X.0gZc r0 = r12.c
                        androidx.fragment.app.Fragment r0 = r0.getParentFragment()
                        X.0gZl r0 = X.C1174990gZa.LIZ(r0)
                        com.bytedance.ies.sdk.widgets.NextLiveData<java.lang.String> r0 = r0.c
                        java.lang.Object r6 = r0.getValue()
                        java.lang.String r6 = (java.lang.String) r6
                    L90:
                        X.0gZc r1 = r12.c
                        com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout r0 = r1.j
                        if (r0 == 0) goto Lc1
                        X.0gZJ r1 = r1.d
                        if (r1 == 0) goto Lc1
                        java.lang.String r5 = r2.tabName
                        int r2 = r0.getSelectedTabPosition()
                        java.util.HashMap<java.lang.Integer, T extends androidx.fragment.app.Fragment> r0 = r1.e
                        if (r0 == 0) goto Lb6
                        int r0 = r0.size()
                        if (r0 == 0) goto Lb6
                        java.util.HashMap<java.lang.Integer, T extends androidx.fragment.app.Fragment> r1 = r1.e
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
                        java.lang.Object r7 = r1.get(r0)
                        androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
                    Lb6:
                        X.0gZp r7 = (X.InterfaceC1175140gZp) r7
                        java.lang.String r8 = "slide"
                        X.0gZc r0 = r12.c
                        com.ss.android.ugc.aweme.search.common.bean.ECSearchParam r11 = r0.c
                        com.ss.android.ugc.aweme.search.common.tab.ECSearchContext.LIZJ(r4, r5, r6, r7, r8, r9, r10, r11)
                    Lc1:
                        return
                    Lc2:
                        r6 = r7
                        goto L90
                    Lc4:
                        r2 = r7
                    Lc5:
                        r10 = r7
                        goto L7c
                    Lc7:
                        r1 = r7
                    Lc8:
                        r9 = r7
                        goto L6f
                    Lca:
                        r2 = 1
                        goto Lf
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1174970gZY.onPageSelected(int):void");
                }
            });
        }
        DmtTabLayout dmtTabLayout = (DmtTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wn6);
        this.j = dmtTabLayout;
        if (dmtTabLayout != null) {
            if (!CommodityHasMoreTabHelper.saasHasMoreTabs(this.c.getSearchEnterParam())) {
                CV(false);
            }
            this.j.setLayoutTransition(null);
            int iDp2px2 = UnitUtils.dp2px(12.0d);
            this.j.LJIJJ(iDp2px2, iDp2px2);
            this.j.setCustomTabViewResId(R.layout.__res_0x7f0d0e33);
            this.j.setSelectedTabIndicatorColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f0618a1));
            this.j.setSelectedTabIndicatorRadius(UnitUtils.dp2px(1.0d));
            this.j.setSelectedTabIndicatorWidth(UnitUtils.dp2px(18.0d));
            this.j.LJIIJ(15);
            this.j.f7588J = true;
            this.j.setupWithViewPager(this.g);
            if (this.k != null && getActivity() != null) {
                getActivity();
                ECTabFeedManager eCTabFeedManagerLIZ2 = C0YNH.LIZ(getParentFragment());
                if (eCTabFeedManagerLIZ2 != null && (tabFeedModelZk1 = eCTabFeedManagerLIZ2.Zk1(this.g.getCurrentItem())) != null) {
                    tabType = tabFeedModelZk1.getTabType();
                } else {
                    tabType = "";
                }
                this.k.b = tabType;
            }
            this.j.setOnTabClickListener(new InterfaceC1214170ham() { // from class: X.0gZZ
                /* JADX WARN: Removed duplicated region for block: B:23:0x005f  */
                /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
                /* JADX WARN: Removed duplicated region for block: B:30:0x0087  */
                /* JADX WARN: Removed duplicated region for block: B:40:0x00c9  */
                /* JADX WARN: Removed duplicated region for block: B:41:0x00cb  */
                @Override // X.InterfaceC1214170ham
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.Tab r12) {
                    /*
                        r11 = this;
                        X.0gZc r1 = r11.a
                        com.ss.android.ugc.aweme.search.common.bean.ECSearchParam r0 = r1.c
                        boolean r0 = com.ss.android.ugc.aweme.settings.SearchTabIndexRollbackSwitchSettings.LIZIZ(r0)
                        if (r0 == 0) goto L13
                        X.0gZe r1 = r1.f2977m
                        if (r1 == 0) goto L13
                        java.lang.Boolean r0 = java.lang.Boolean.FALSE
                        r1.resetTabLayout(r0)
                    L13:
                        boolean r0 = X.C1174280gYR.LIZ()
                        if (r0 == 0) goto L27
                        X.0gZc r0 = r11.a
                        r0.zV()
                        X.0gZc r0 = r11.a
                        X.0gYi r0 = r0.f
                        if (r0 == 0) goto L27
                        r0.LIZ()
                    L27:
                        X.0glf r1 = X.C1182480glf.LIZ
                        r0 = 6
                        r6 = 0
                        X.C1182480glf.LJI(r1, r0, r6, r6, r0)
                        X.0gZc r0 = r11.a
                        androidx.fragment.app.Fragment r0 = r0.getParentFragment()
                        X.0gZE r1 = X.C1174180gYH.LIZ(r0)
                        if (r1 == 0) goto Ld1
                        r0 = 1
                        r1.LIZIZ = r0
                        int r2 = r1.LIZLLL
                    L3f:
                        X.0gZc r0 = r11.a
                        androidx.fragment.app.FragmentActivity r3 = r0.getActivity()
                        if (r3 == 0) goto Lce
                        X.0gZc r0 = r11.a
                        androidx.fragment.app.Fragment r0 = r0.getParentFragment()
                        com.ss.android.ugc.aweme.search.common.tab.ECTabFeedManager r1 = X.C0YNH.LIZ(r0)
                        if (r1 == 0) goto Lcf
                        com.ss.android.ugc.aweme.framework.tab.TabFeedModel r0 = r1.Zk1(r2)
                        if (r0 == 0) goto Lcf
                        java.lang.String r8 = r0.getTabType()
                    L5d:
                        if (r1 == 0) goto Lcb
                        int r0 = r12.getPosition()
                        com.ss.android.ugc.aweme.framework.tab.TabFeedModel r2 = r1.Zk1(r0)
                        if (r2 == 0) goto Lcc
                        java.lang.String r9 = r2.getTabType()
                    L6d:
                        if (r3 == 0) goto Lc9
                        X.0gZc r0 = r11.a
                        androidx.fragment.app.Fragment r0 = r0.getParentFragment()
                        X.0gZl r0 = X.C1174990gZa.LIZ(r0)
                        com.bytedance.ies.sdk.widgets.NextLiveData<java.lang.String> r0 = r0.c
                        java.lang.Object r5 = r0.getValue()
                        java.lang.String r5 = (java.lang.String) r5
                    L81:
                        X.0gZc r1 = r11.a
                        com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout r0 = r1.j
                        if (r0 == 0) goto Lbc
                        X.0gZJ r0 = r1.d
                        if (r0 == 0) goto Lbc
                        int r3 = r12.getPosition()
                        java.lang.String r4 = r2.tabName
                        X.0gZc r0 = r11.a
                        X.0gZJ r1 = r0.d
                        com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout r0 = r0.j
                        int r2 = r0.getSelectedTabPosition()
                        java.util.HashMap<java.lang.Integer, T extends androidx.fragment.app.Fragment> r0 = r1.e
                        if (r0 == 0) goto Lb1
                        int r0 = r0.size()
                        if (r0 == 0) goto Lb1
                        java.util.HashMap<java.lang.Integer, T extends androidx.fragment.app.Fragment> r1 = r1.e
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
                        java.lang.Object r6 = r1.get(r0)
                        androidx.fragment.app.Fragment r6 = (androidx.fragment.app.Fragment) r6
                    Lb1:
                        X.0gZp r6 = (X.InterfaceC1175140gZp) r6
                        java.lang.String r7 = "click"
                        X.0gZc r0 = r11.a
                        com.ss.android.ugc.aweme.search.common.bean.ECSearchParam r10 = r0.c
                        com.ss.android.ugc.aweme.search.common.tab.ECSearchContext.LIZJ(r3, r4, r5, r6, r7, r8, r9, r10)
                    Lbc:
                        r12.LIZIZ()
                        X.0gZc r1 = r11.a
                        int r0 = r12.getPosition()
                        r1.BV(r0)
                        return
                    Lc9:
                        r5 = r6
                        goto L81
                    Lcb:
                        r2 = r6
                    Lcc:
                        r9 = r6
                        goto L6d
                    Lce:
                        r1 = r6
                    Lcf:
                        r8 = r6
                        goto L5d
                    Ld1:
                        r2 = 0
                        goto L3f
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1174980gZZ.LIZ(com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout$Tab):void");
                }
            });
            this.j.addOnTabSelectedListener(new DmtTabLayout.OnTabSelectedListener() { // from class: X.0gZb
                @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                public final void onTabUnselected(DmtTabLayout.Tab tab) {
                }

                @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                public final void onTabReselected(DmtTabLayout.Tab tab) {
                    ECSearchTabViewModel eCSearchTabViewModel = this.a.k;
                    if (eCSearchTabViewModel != null && eCSearchTabViewModel.Zk1() != null) {
                        this.a.k.Zk1().setValue(Boolean.TRUE);
                    }
                }

                @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                public final void onTabSelected(DmtTabLayout.Tab tab) {
                    String tabType2;
                    TabFeedModel tabFeedModelZk12;
                    int position = tab.getPosition();
                    ECSearchTabViewModel eCSearchTabViewModel = this.a.k;
                    if (eCSearchTabViewModel != null && eCSearchTabViewModel.Zk1() != null && (this.a.k.Zk1().getValue() == null || this.a.k.Zk1().getValue().booleanValue())) {
                        this.a.k.Zk1().setValue(Boolean.FALSE);
                    }
                    this.a.BV(position);
                    C1175010gZc c1175010gZc = this.a;
                    if (c1175010gZc.k != null && c1175010gZc.getActivity() != null) {
                        this.a.getActivity();
                        ECTabFeedManager eCTabFeedManagerLIZ3 = C0YNH.LIZ(this.a.getParentFragment());
                        if (eCTabFeedManagerLIZ3 != null && (tabFeedModelZk12 = eCTabFeedManagerLIZ3.Zk1(tab.getPosition())) != null) {
                            tabType2 = tabFeedModelZk12.getTabType();
                        } else {
                            tabType2 = "";
                        }
                        C1175010gZc c1175010gZc2 = this.a;
                        ECSearchTabViewModel eCSearchTabViewModel2 = c1175010gZc2.k;
                        eCSearchTabViewModel2.a = eCSearchTabViewModel2.b;
                        eCSearchTabViewModel2.b = tabType2;
                        Set<Integer> set = ECTabGuideHelper.LIZ;
                        C1180540giX c1180540giXLIZ = C1174960gZX.LIZ(c1175010gZc2.getActivity());
                        if (tabType2 != null && c1180540giXLIZ != null) {
                            String strLIZIZ = C1171180gTR.LIZIZ(0);
                            Intrinsics.checkNotNullExpressionValue(c1180540giXLIZ.g, "<get-currentShowGuide>(...)");
                            if ((!r1.isEmpty()) && ECTabGuideHelper.LIZJ(tabType2, c1180540giXLIZ) && ECTabGuideHelper.LIZJ(tabType2, c1180540giXLIZ)) {
                                List<InterfaceC1174880gZP> list = c1180540giXLIZ.g.get(tabType2);
                                if (list != null) {
                                    Iterator<T> it = list.iterator();
                                    while (it.hasNext()) {
                                        ((InterfaceC1174880gZP) it.next()).cf("click_result", strLIZIZ);
                                    }
                                }
                                c1180540giXLIZ.g.remove(tabType2);
                            }
                        }
                    }
                }
            });
            this.j.setTabMode(0);
            this.j.setTabMinWidth(DuxUnitExtensionKt.dp2px(60));
            this.j.setAutoFillWhenScrollable(true);
        }
        if (getActivity() != null) {
            Fragment parentFragment = getParentFragment();
            SearchHeaderBackgroundConfig searchHeaderBackgroundConfig = C1174530gYq.e;
            C1174530gYq c1174530gYqLIZ = C1174220gYL.LIZ(parentFragment);
            if (c1174530gYqLIZ != null && (eCBgScrollHelper = c1174530gYqLIZ.b) != null) {
                eCBgScrollHelper.cl1().LIZLLL = this.j;
                eCBgScrollHelper.cl1().LJ = this.h;
            }
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (this.h != null && CommodityHasMoreTabHelper.saasHasMoreTabs(this.c.getSearchEnterParam())) {
                this.h.setVisibility(4);
            }
            C1175100gZl c1175100gZlLIZ = C1174990gZa.LIZ(getParentFragment());
            if (c1175100gZlLIZ != null) {
                c1175100gZlLIZ.a.observe(activity, new AObserverS256S0100000_26(this, 66));
                c1175100gZlLIZ.b.observe(activity, new AObserverS256S0100000_26(this, 67));
                c1175100gZlLIZ.e.observe(activity, new AObserverS256S0100000_26(this, 68));
                c1175100gZlLIZ.f.observe(activity, new AObserverS256S0100000_26(this, 69));
            }
        }
        OnECTabFeedPageChangeListener onECTabFeedPageChangeListener = new OnECTabFeedPageChangeListener(getActivity(), getParentFragment());
        this.l = onECTabFeedPageChangeListener;
        this.g.addOnPageChangeListener(onECTabFeedPageChangeListener);
        ECSearchParam eCSearchParam2 = this.c;
        if (eCSearchParam2 != null && (searchEnterParam = eCSearchParam2.getSearchEnterParam()) != null) {
            if (getActivity() != null && (eCTabFeedManagerLIZ = C0YNH.LIZ(getParentFragment())) != null) {
                iZ80 = eCTabFeedManagerLIZ.z80(searchEnterParam.getTargetTabName());
            } else {
                iZ80 = -1;
            }
            AV(iZ80, false);
            this.l.onPageSelected(iZ80);
        }
        if (view.getParent() instanceof FrameLayout) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if ((viewGroup instanceof FrameLayout) && (eCSearchParam = this.c) != null && eCSearchParam.getSearchEnterParam() != null && "search_task_legou_task_page".equals(this.c.getSearchEnterParam().getEnterSearchFrom()) && !"related_search_keywords".equals(this.c.getSearchFrom()) && !"related_search_keyword".equals(this.c.getSearchFrom()) && ILegouGoldBoosterBizService.CC.get() != null) {
                ILegouGoldBoosterBizService.CC.get().initGoldCoinSearchPendant(getActivity(), viewGroup);
            }
        }
        if (SearchTabIndexRollbackSwitchSettings.LIZIZ(this.c)) {
            this.f2977m = new C1175030gZe((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zuy), view, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4t1_res_0x7f0ac7d0), this.c);
            if (C1174280gYR.LIZ() && wV() != null) {
                this.n = new C1175040gZf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id.gq5), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zuy), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id.gx7), (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id.kk9));
                this.f = new C1174450gYi(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id.alb), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id.bxs));
                this.f.LIZJ = StatusBarUtil.LIZJ(getActivity());
            }
            if (getActivity() != null && this.g != null) {
                getActivity();
                C1174780gZF c1174780gZFLIZ = C2038607rx.LIZ(getParentFragment());
                if (c1174780gZFLIZ != null) {
                    c1174780gZFLIZ.a = this.f2977m;
                    if (C1174280gYR.LIZ() && wV() != null) {
                        c1174780gZFLIZ.b = this.n;
                        c1174780gZFLIZ.c = this.f;
                    }
                }
                ViewPager viewPager3 = this.g;
                if (viewPager3 instanceof ECLazyRtlViewPager) {
                    ((ECLazyRtlViewPager) viewPager3).setScroll(Boolean.TRUE);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id.gq5);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        C1175030gZe c1175030gZe = this.f2977m;
                        c1175030gZe.getClass();
                        c1175030gZe.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    }
                    C1175030gZe c1175030gZe2 = this.f2977m;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id.kk9);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        c1175030gZe2.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    } else {
                        c1175030gZe2.getClass();
                    }
                    if (C1174280gYR.LIZ() && wV() != null) {
                        this.n.LJ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4t1_res_0x7f0ac7d0);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        ViewPager viewPager4 = this.g;
        if (!(viewPager4 instanceof ECLazyRtlViewPager) || viewPager4 == null || wV() == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id.gq5);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id.kk9);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id.y0c);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id._0u__res_0x7f0aaece);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            iDp2px = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getMeasuredHeight();
        } else {
            iDp2px = 0;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        ViewGroup viewGroup2 = this.h;
        if (viewGroup2 != null) {
            measuredHeight2 = viewGroup2.getMeasuredHeight();
        } else {
            measuredHeight2 = 0;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
            measuredHeight3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getMeasuredHeight();
        } else {
            measuredHeight3 = 0;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
            measuredHeight4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.getMeasuredHeight();
        }
        if (iDp2px == 0) {
            iDp2px = ((getResources().getDisplayMetrics().heightPixels - measuredHeight3) - measuredHeight4) - DuxUnitExtensionKt.dp2px(16);
        }
        this.g.getLayoutParams().height = (iDp2px - measuredHeight) - measuredHeight2;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2fb5, viewGroup, false);
    }
}
