package com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab;

import X.C270860Acj;
import X.C655520Pgh;
import X.C655540Pgj;
import X.InterfaceC271390Ada;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.commonui.KtvCommonEmptyView;
import com.bytedance.android.live.ktv.common.karaokestation.model.SecondLevelTabViewSelectedType;
import com.bytedance.android.live.ktv.common.karaokestation.view.ScrollControlViewPager;
import com.bytedance.android.live.ktv.common.ordersong.view.SongTextSwitcher;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS470S0000000_5;
import kotlin.jvm.internal.ALambdaS289S0300000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public abstract class BaseSecondTabSubListFragment extends BaseSecondLevelTabFragment {
    public ViewPager mViewPager;
    public C655540Pgj mViewPagerAdapter;
    public SongTextSwitcher sortSwitcher;
    public final ArrayList<String> sortType;
    public TabLayout tabLayout;

    public abstract BaseSecondLevelTabFragment createSubTabFragment(C270860Acj c270860Acj, InterfaceC271390Ada interfaceC271390Ada);

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3d6c;
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/ktv/common/karaokestation/view/secondleveltab/BaseSecondTabSubListFragment";
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseSecondTabSubListFragment";
    }

    public void onSortTypeSelected(String sortType) {
        Intrinsics.checkNotNullParameter(sortType, "sortType");
    }

    public final SongTextSwitcher getSortSwitcher() {
        return this.sortSwitcher;
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, X.InterfaceC655140Pg5
    public String getSecondLevelTabName() {
        return getSecondLevelTabData().LIZ;
    }

    public BaseSecondTabSubListFragment() {
        this(new C270860Acj(0, 0, 65535), null);
    }

    public final ViewPager getMViewPager() {
        ViewPager viewPager = this.mViewPager;
        if (viewPager != null) {
            return viewPager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
        return null;
    }

    public final ArrayList<BaseSecondLevelTabFragment> getSubTabs() {
        C655540Pgj c655540Pgj = this.mViewPagerAdapter;
        if (c655540Pgj != null) {
            return c655540Pgj.d;
        }
        return null;
    }

    public final void setSortSwitcher(SongTextSwitcher songTextSwitcher) {
        this.sortSwitcher = songTextSwitcher;
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, X.InterfaceC655140Pg5
    public Function3<List<MusicPanel>, List<Object>, C270860Acj, Unit> getFillAdapterDataAction(List<? extends Object> list) {
        return AFLambdaS470S0000000_5.get$arr$(0);
    }

    public final void setMViewPager(ViewPager viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "<set-?>");
        this.mViewPager = viewPager;
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public void initView(View view) throws Resources.NotFoundException {
        ScrollControlViewPager scrollControlViewPager;
        C270860Acj c270860Acj;
        BaseSecondLevelTabFragment baseSecondLevelTabFragment;
        ArrayList<BaseSecondLevelTabFragment> subTabs;
        C655540Pgj c655540Pgj;
        ArrayList<C270860Acj> arrayList;
        C270860Acj c270860Acj2;
        if (view == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0g0_res_0x7f0aac80);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setMViewPager((ViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        ViewPager mViewPager = getMViewPager();
        if (mViewPager instanceof ScrollControlViewPager) {
            scrollControlViewPager = (ScrollControlViewPager) mViewPager;
        } else {
            scrollControlViewPager = null;
        }
        if (scrollControlViewPager != null) {
            scrollControlViewPager.a = false;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zv8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.tabLayout = (TabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        SongTextSwitcher songTextSwitcher = (SongTextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ype);
        songTextSwitcher.setSwitcherTextList(this.sortType);
        String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) this.sortType);
        if (str == null) {
            str = "";
        }
        songTextSwitcher.LJIJJ(str);
        songTextSwitcher.setOnTextSelectedListener(new ALambdaS899S0100000_15(this, 85));
        this.sortSwitcher = songTextSwitcher;
        if (getHost() != null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNull(childFragmentManager);
            this.mViewPagerAdapter = new C655540Pgj(childFragmentManager);
            List<Fragment> fragments = childFragmentManager.getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            int i = 0;
            for (Object obj : fragments) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Fragment fragment = (Fragment) obj;
                if ((fragment instanceof BaseSecondLevelTabFragment) && (baseSecondLevelTabFragment = (BaseSecondLevelTabFragment) fragment) != null) {
                    if (!baseSecondLevelTabFragment.isDataPrepare() && (arrayList = getSecondLevelTabData().LJIILIIL) != null && (c270860Acj2 = (C270860Acj) KtvUtilsKt.LJJIJLIJ(i, arrayList)) != null) {
                        baseSecondLevelTabFragment.prepareData(c270860Acj2, getCommonOrderSongViewModel());
                    }
                    C270860Acj c270860Acj3 = baseSecondLevelTabFragment.getSecondTabData().LJIILJJIL;
                    if (c270860Acj3 != null) {
                        C270860Acj compareData = getSecondLevelTabData();
                        Intrinsics.checkNotNullParameter(compareData, "compareData");
                        if (Intrinsics.areEqual(c270860Acj3.LIZ, compareData.LIZ) && (((subTabs = getSubTabs()) == null || !subTabs.contains(baseSecondLevelTabFragment)) && (c655540Pgj = this.mViewPagerAdapter) != null)) {
                            c655540Pgj.LJJ(baseSecondLevelTabFragment);
                        }
                    }
                }
                i = i2;
            }
        }
        getMViewPager().setAdapter(this.mViewPagerAdapter);
        getMViewPager().addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0Pgk
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i3) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i3, float f, int i4) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i3) {
                boolean z;
                ArrayList<C270860Acj> arrayList2 = this.a.getSecondLevelTabData().LJIILIIL;
                if (arrayList2 != null) {
                    Iterator<C270860Acj> it = arrayList2.iterator();
                    int i4 = 0;
                    while (it.hasNext()) {
                        C270860Acj next = it.next();
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C270860Acj c270860Acj4 = next;
                        if (i4 == i3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c270860Acj4.LJII = z;
                        i4 = i5;
                    }
                }
            }
        });
        ArrayList<C270860Acj> arrayList2 = getSecondLevelTabData().LJIILIIL;
        if (arrayList2 != null) {
            Iterator<C270860Acj> it = arrayList2.iterator();
            while (it.hasNext()) {
                C270860Acj next = it.next();
                ArrayList<BaseSecondLevelTabFragment> subTabs2 = getSubTabs();
                if (subTabs2 != null) {
                    Iterator<BaseSecondLevelTabFragment> it2 = subTabs2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        BaseSecondLevelTabFragment next2 = it2.next();
                        if (Intrinsics.areEqual(next2.getSecondTabData().LIZ, next.LIZ)) {
                            if (next2 == null) {
                            }
                        }
                    }
                }
                BaseSecondLevelTabFragment baseSecondLevelTabFragmentCreateSubTabFragment = createSubTabFragment(next, getCommonOrderSongViewModel());
                C655540Pgj c655540Pgj2 = this.mViewPagerAdapter;
                if (c655540Pgj2 != null) {
                    c655540Pgj2.LJJ(baseSecondLevelTabFragmentCreateSubTabFragment);
                }
            }
        }
        TabLayout tabLayout = this.tabLayout;
        if (tabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout = null;
        }
        tabLayout.setupWithViewPager(getMViewPager(), true);
        if (Build.VERSION.SDK_INT >= 29) {
            TabLayout tabLayout2 = this.tabLayout;
            if (tabLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout2 = null;
            }
            tabLayout2.setEdgeEffectColor(0);
        }
        TabLayout tabLayout3 = this.tabLayout;
        if (tabLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout3 = null;
        }
        tabLayout3.setTabRippleColor(null);
        C655540Pgj c655540Pgj3 = this.mViewPagerAdapter;
        if (c655540Pgj3 != null) {
            c655540Pgj3.notifyDataSetChanged();
        }
        setEmptyView((KtvCommonEmptyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f83));
        KtvCommonEmptyView emptyView = getEmptyView();
        if (emptyView != null) {
            emptyView.LIZIZ(getSecondLevelTabData().LIZ, false);
        }
        ArrayList<C270860Acj> arrayList3 = getSecondLevelTabData().LJIILIIL;
        if (arrayList3 != null && (c270860Acj = (C270860Acj) KtvUtilsKt.LJJIJLIJ(getMViewPager().getCurrentItem(), arrayList3)) != null) {
            c270860Acj.LJII = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSecondTabSubListFragment(C270860Acj secondLevelTabData, InterfaceC271390Ada interfaceC271390Ada) {
        super(secondLevelTabData, interfaceC271390Ada);
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(C655520Pgh.LIZIZ);
        arrayList.add(C655520Pgh.LIZ);
        this.sortType = arrayList;
    }

    private final void updateSubTab(C270860Acj c270860Acj, Function3<? super List<MusicPanel>, ? super List<Object>, ? super C270860Acj, Unit> function3) {
        ArrayList<BaseSecondLevelTabFragment> subTabs = getSubTabs();
        BaseSecondLevelTabFragment baseSecondLevelTabFragment = null;
        if (subTabs != null) {
            Iterator<BaseSecondLevelTabFragment> it = subTabs.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                BaseSecondLevelTabFragment next = it.next();
                if (Intrinsics.areEqual(next.getSecondTabData().LIZ, c270860Acj.LIZ)) {
                    baseSecondLevelTabFragment = next;
                    break;
                }
            }
            BaseSecondLevelTabFragment baseSecondLevelTabFragment2 = baseSecondLevelTabFragment;
            if (baseSecondLevelTabFragment2 != null) {
                baseSecondLevelTabFragment2.setDataAndNotify(c270860Acj, function3);
                return;
            }
        }
        BaseSecondLevelTabFragment baseSecondLevelTabFragmentCreateSubTabFragment = createSubTabFragment(c270860Acj, getCommonOrderSongViewModel());
        C655540Pgj c655540Pgj = this.mViewPagerAdapter;
        if (c655540Pgj != null) {
            c655540Pgj.LJJ(baseSecondLevelTabFragmentCreateSubTabFragment);
        }
        C655540Pgj c655540Pgj2 = this.mViewPagerAdapter;
        if (c655540Pgj2 != null) {
            c655540Pgj2.notifyDataSetChanged();
        }
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, true, new ALambdaS289S0300000_15(baseSecondLevelTabFragmentCreateSubTabFragment, (BaseSecondLevelTabFragment) c270860Acj, (C270860Acj) function3, (Function3<? super List<MusicPanel>, ? super List<Object>, ? super C270860Acj, Unit>) 6));
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, X.InterfaceC655140Pg5
    public void setDataAndNotify(C270860Acj subTabData, Function3<? super List<MusicPanel>, ? super List<Object>, ? super C270860Acj, Unit> fillAdapterDataAction) {
        Intrinsics.checkNotNullParameter(subTabData, "subTabData");
        Intrinsics.checkNotNullParameter(fillAdapterDataAction, "fillAdapterDataAction");
        if (subTabData.LJIILJJIL != null) {
            updateSubTab(subTabData, fillAdapterDataAction);
            return;
        }
        if (!subTabData.LIZ()) {
            return;
        }
        if (TextUtils.isEmpty(getSecondLevelTabData().LIZ)) {
            setSecondLevelTabData(subTabData);
        }
        if (!Intrinsics.areEqual(subTabData.LIZ, getSecondLevelTabData().LIZ)) {
            return;
        }
        ArrayList<C270860Acj> arrayList = subTabData.LJIILIIL;
        if (arrayList != null) {
            Iterator<C270860Acj> it = arrayList.iterator();
            while (it.hasNext()) {
                updateSubTab(it.next(), fillAdapterDataAction);
            }
        }
        C655540Pgj c655540Pgj = this.mViewPagerAdapter;
        if (c655540Pgj == null) {
            return;
        }
        c655540Pgj.notifyDataSetChanged();
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, X.InterfaceC655140Pg5
    public void onSecondLevelTabSelectStateChange(boolean z, SecondLevelTabViewSelectedType secondLevelTabViewSelectedType, C270860Acj c270860Acj) {
        BaseSecondLevelTabFragment baseSecondLevelTabFragment;
        Intrinsics.checkNotNullParameter(secondLevelTabViewSelectedType, "secondLevelTabViewSelectedType");
        int currentItem = getMViewPager().getCurrentItem();
        ArrayList<BaseSecondLevelTabFragment> subTabs = getSubTabs();
        if (subTabs != null && (baseSecondLevelTabFragment = (BaseSecondLevelTabFragment) KtvUtilsKt.LJJIJLIJ(currentItem, subTabs)) != null) {
            baseSecondLevelTabFragment.onSecondLevelTabSelectStateChange(z, secondLevelTabViewSelectedType, baseSecondLevelTabFragment.getSecondTabData());
        }
    }
}
