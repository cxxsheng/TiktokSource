package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.uikit.viewpager.FragmentPagerAdapter;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.teen.fallback.feed.ui.FallbackFakeLoadingDialog;
import com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment;
import com.ss.android.ugc.aweme.teen.fallback.fragments.TeenRecommendFallbackFragment;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.widget.flowlayout.TagFlowLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0jyT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1305740jyT extends TeenBaseFallbackFragment implements InterfaceC21315518Na {
    public Map<Integer, View> j = new LinkedHashMap();
    public DuxPopover k;
    public FallbackFakeLoadingDialog l;

    /* renamed from: m, reason: collision with root package name */
    public final String f3142m;
    public final String n;

    @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/fallback/fragments/TeenHomePageFallbackFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenHomePageFallbackFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment
    public final void _$_clearFindViewByIdCache() {
        this.j.clear();
    }

    @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ComplianceServiceProvider.businessService().removeTeenPersonalRecommendStatusListener(this);
        _$_clearFindViewByIdCache();
    }

    public C1305740jyT() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        String string = appContextManager.getApplicationContext().getString(R.string.__res_0x7f118907);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.f3142m = string;
        String string2 = appContextManager.getApplicationContext().getString(R.string.__res_0x7f118902);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.n = string2;
    }

    @Override // X.InterfaceC21315518Na
    public final void LJJLL(final boolean z) {
        View view_$_findCachedViewById;
        if (isViewValid() && (view_$_findCachedViewById = _$_findCachedViewById(R.id.z3r)) != null) {
            TimonTransmit.android_view_View_post(view_$_findCachedViewById, new Runnable() { // from class: X.0jyU
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
                /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r7 = this;
                        X.0jyT r0 = r7.a
                        r4 = 2131405253(0x7f0aa9c5, float:1.8431496E38)
                        android.view.View r0 = r0._$_findCachedViewById(r4)
                        com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout r0 = (com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout) r0
                        r3 = 0
                        if (r0 == 0) goto L5c
                        int r2 = r0.getTabCount()
                    L12:
                        if (r3 >= r2) goto L5c
                        X.0jyT r0 = r7.a
                        android.view.View r0 = r0._$_findCachedViewById(r4)
                        com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout r0 = (com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout) r0
                        r6 = 0
                        if (r0 == 0) goto L59
                        com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout$Tab r1 = r0.getTabAt(r3)
                        if (r1 == 0) goto L5a
                        java.lang.CharSequence r5 = r1.LIZJ
                    L27:
                        X.0jyT r0 = r7.a
                        java.lang.String r0 = r0.f3142m
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                        if (r0 == 0) goto L3f
                        boolean r0 = r2
                        if (r0 != 0) goto L3f
                        X.0jyT r0 = r7.a
                        java.lang.String r0 = r0.n
                        r1.LIZJ(r0)
                    L3c:
                        int r3 = r3 + 1
                        goto L12
                    L3f:
                        if (r1 == 0) goto L43
                        java.lang.CharSequence r6 = r1.LIZJ
                    L43:
                        X.0jyT r0 = r7.a
                        java.lang.String r0 = r0.n
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
                        if (r0 == 0) goto L3c
                        boolean r0 = r2
                        if (r0 == 0) goto L3c
                        X.0jyT r0 = r7.a
                        java.lang.String r0 = r0.f3142m
                        r1.LIZJ(r0)
                        goto L3c
                    L59:
                        r1 = r6
                    L5a:
                        r5 = r6
                        goto L27
                    L5c:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1305750jyU.run():void");
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment
    public final void vV(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_p_res_0x7f0aaade) != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            immersionBarWith.statusBarDarkFont(false);
            immersionBarWith.init();
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment
    public final View _$_findCachedViewById(int i) {
        if (this.j == null) {
            this.j = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.j.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.j.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ComplianceServiceProvider.businessService().addTeenPersonalRecommendStatusListener(this);
    }

    @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment
    public final void wV(View view, Bundle bundle) throws Resources.NotFoundException {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.z3r).getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        int statusBarHeight = StatusBarUtil.getStatusBarHeight();
        if (statusBarHeight == 0) {
            statusBarHeight = TagFlowLayout.LIZIZ(view.getContext(), 25.0f);
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = statusBarHeight + TagFlowLayout.LIZIZ(view.getContext(), 4.0f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(_$_findCachedViewById(R.id.z3r), marginLayoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.z3o), new ACListenerS42S0100000_4(this, 551));
        ((DmtTabLayout) _$_findCachedViewById(R.id.z3r)).setCustomTabViewResId(R.layout.__res_0x7f0d368d);
        ((DmtTabLayout) _$_findCachedViewById(R.id.z3r)).setupWithViewPager((ViewPager) _$_findCachedViewById(R.id.z3t));
        ((DmtTabLayout) _$_findCachedViewById(R.id.z3r)).setSelectedTabHorizontalPadding(TagFlowLayout.LIZIZ(getContext(), 19.0f));
        ((DmtTabLayout) _$_findCachedViewById(R.id.z3r)).setOnTabClickListener(new InterfaceC1214170ham() { // from class: X.0jyV
            @Override // X.InterfaceC1214170ham
            public final void LIZ(DmtTabLayout.Tab tab) {
                if (((DmtTabLayout) this.a._$_findCachedViewById(R.id.z3r)).getSelectedTabPosition() != tab.getPosition()) {
                    tab.LIZIZ();
                }
            }
        });
        TeenBaseFallbackFragment teenBaseFallbackFragment = new TeenBaseFallbackFragment() { // from class: X.08mE
            public Map<Integer, View> j = new LinkedHashMap();

            @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneFullName() {
                return "com/ss/android/ugc/aweme/teen/fallback/fragments/TeenSubscribeFallbackFragment";
            }

            @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneSimpleName() {
                return "TeenSubscribeFallbackFragment";
            }

            @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment
            public final void _$_clearFindViewByIdCache() {
                this.j.clear();
            }

            @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
            public final void onDestroyView() {
                super.onDestroyView();
                _$_clearFindViewByIdCache();
            }

            @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment
            public final View _$_findCachedViewById(int i) {
                if (this.j == null) {
                    this.j = new LinkedHashMap();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.j.get(Integer.valueOf(i));
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    View view2 = getView();
                    if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, i)) != null) {
                        this.j.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    } else {
                        return null;
                    }
                }
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }

            @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment
            public final void wV(View view2, Bundle bundle2) {
                Intrinsics.checkNotNullParameter(view2, "view");
                _$_findCachedViewById(R.id.bp2).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.v6v);
                if (dmtStatusView != null) {
                    DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
                    Context context = dmtStatusView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    builder.placeHolderDrawable(C12ZW.LIZLLL(context, R.drawable.__res_0x7f0840bf));
                    builder.title(R.string.__res_0x7f11890b);
                    builder.desc(R.string.__res_0x7f11890a);
                    builder.button(ButtonStyle.BORDER, R.string.__res_0x7f118909, new ACListenerS40S0100000_2(this, 4154));
                    DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
                    Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
                    DmtDefaultView dmtDefaultView = new DmtDefaultView(dmtStatusView.getContext(), null);
                    dmtDefaultView.setBackground(ContextCompat.getDrawable(dmtStatusView.getContext(), R.color.__res_0x7f061b30));
                    dmtDefaultView.setStatus(dmtDefaultStatusBuild);
                    DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
                    builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
                    dmtStatusView.setBuilder(builderCreateDefaultBuilder);
                    dmtStatusView.onColorModeChange(1);
                    dmtStatusView.setForceDarkTheme(Boolean.TRUE);
                }
                ((DmtStatusView) _$_findCachedViewById(R.id.v6v)).showError();
            }
        };
        TeenRecommendFallbackFragment teenRecommendFallbackFragment = new TeenRecommendFallbackFragment();
        String string = getString(R.string.__res_0x7f11890e);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            str = this.f3142m;
        } else {
            str = this.n;
        }
        final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{string, str});
        final List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(teenBaseFallbackFragment, teenRecommendFallbackFragment);
        ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.z3t);
        final FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        viewPager.setAdapter(new FragmentPagerAdapter(childFragmentManager, listListOf, listMutableListOf) { // from class: X.0hmF
            public final List<String> a;
            public final List<TeenBaseFallbackFragment> b;
            public final SparseIntArray c;
            public final SparseIntArray d;

            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return this.b.size();
            }

            @Override // com.bytedance.ies.uikit.viewpager.FragmentPagerAdapter
            public final Fragment getItem(int i) {
                return this.b.get(i);
            }

            @Override // com.bytedance.ies.uikit.viewpager.FragmentPagerAdapter
            public final long getItemId(int i) {
                return this.b.get(i).hashCode();
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getItemPosition(Object object) {
                Intrinsics.checkNotNullParameter(object, "object");
                int iHashCode = object.hashCode();
                int i = this.d.get(iHashCode, -1);
                if (i != -1 && this.c.get(iHashCode, -1) == i) {
                    return -1;
                }
                return -2;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final CharSequence getPageTitle(int i) {
                if (this.a.size() > i) {
                    return this.a.get(i);
                }
                return null;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(childFragmentManager);
                Intrinsics.checkNotNullParameter(listListOf, "titles");
                Intrinsics.checkNotNullParameter(childFragmentManager, "fm");
                Intrinsics.checkNotNullParameter(listMutableListOf, "fragments");
                this.a = listListOf;
                this.b = listMutableListOf;
                SparseIntArray sparseIntArray = new SparseIntArray();
                this.c = sparseIntArray;
                SparseIntArray sparseIntArray2 = new SparseIntArray();
                this.d = sparseIntArray2;
                sparseIntArray.clear();
                int size = listMutableListOf.size();
                for (int i = 0; i < size; i++) {
                    sparseIntArray.put((int) getItemId(i), i);
                }
                sparseIntArray2.clear();
                int size2 = this.b.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    sparseIntArray2.put((int) getItemId(i2), i2);
                }
            }
        });
        ((ViewPager) _$_findCachedViewById(R.id.z3t)).setCurrentItem(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.z3p), new ACListenerS40S0100000_2(this, 4150));
    }

    @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3686, viewGroup, false);
    }
}
