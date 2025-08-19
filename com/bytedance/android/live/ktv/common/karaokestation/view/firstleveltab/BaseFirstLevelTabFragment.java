package com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab;

import X.C04DF;
import X.C2059707vM;
import X.C269880Ab9;
import X.C270860Acj;
import X.C655160Pg7;
import X.C655180Pg9;
import X.C655890PhI;
import X.C668970Q5s;
import X.InterfaceC271390Ada;
import X.InterfaceC654820PfZ;
import X.InterfaceC655140Pg5;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.karaokestation.model.SecondLevelTabViewSelectedType;
import com.bytedance.android.live.ktv.common.karaokestation.model.UpdateTabType;
import com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment;
import com.bytedance.android.live.ktv.common.karaokestation.view.ScrollControlViewPager;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CommonDefaultSecondLevelTabFragment;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.SecondLevelTabView;
import com.bytedance.android.live.ktv.common.model.KtvMode;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public abstract class BaseFirstLevelTabFragment extends BaseTabFragment implements InterfaceC654820PfZ {
    public View cartAnimView;
    public View cartAnimViewContainer;
    public View cartFavoriteAnimView;
    public final InterfaceC271390Ada commonOrderSongViewModel;
    public FrameLayout contentContainer;
    public final String defaultSelectedSecondLevelTabName;
    public final long delayTime = ((Number) C668970Q5s.LLILZ.getValue(null, C668970Q5s.LIZ[126])).longValue();
    public final boolean ktvOrderSongDialogLoadOpt;
    public final Lazy secondLevelTabFragmentList$delegate;
    public final Lazy secondLevelTabPagerAdapter$delegate;
    public SecondLevelTabView secondLevelTabView;
    public ScrollControlViewPager secondLevelTabViewPager;
    public final Lazy tabPageChangeListener$delegate;

    public boolean enableScrollHorizontally() {
        return true;
    }

    public void fillCustomFirstLevelTabData() {
    }

    @Override // X.InterfaceC654820PfZ
    public abstract /* synthetic */ FirstLevelTab getFirstLevelTab();

    @Override // X.InterfaceC654820PfZ
    public abstract /* synthetic */ String getFirstLevelTabFragmentName();

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3d67;
    }

    public int getOffScreenPageLimit() {
        return 3;
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/ktv/common/karaokestation/view/firstleveltab/BaseFirstLevelTabFragment";
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseFirstLevelTabFragment";
    }

    public boolean isNeedSecondLevelTab() {
        return true;
    }

    @Override // X.InterfaceC654820PfZ
    public void onFirstLevelTabSelectStateChange(boolean z) {
    }

    public void onSecondLevelTabSelected(C270860Acj c270860Acj) {
    }

    public void postUpdateSecondLevelTabSongList(C270860Acj secondLevelTabData) {
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
    }

    public View getCartAnimView() {
        return this.cartAnimView;
    }

    public View getCartAnimViewContainer() {
        return this.cartAnimViewContainer;
    }

    public View getCartFavoriteAnimView() {
        return this.cartFavoriteAnimView;
    }

    public final InterfaceC271390Ada getCommonOrderSongViewModel() {
        return this.commonOrderSongViewModel;
    }

    public final FrameLayout getContentContainer() {
        return this.contentContainer;
    }

    public final String getDefaultSelectedSecondLevelTabName() {
        return this.defaultSelectedSecondLevelTabName;
    }

    public final long getDelayTime() {
        return this.delayTime;
    }

    public final boolean getKtvOrderSongDialogLoadOpt() {
        return this.ktvOrderSongDialogLoadOpt;
    }

    public final SecondLevelTabView getSecondLevelTabView() {
        return this.secondLevelTabView;
    }

    public final ScrollControlViewPager getSecondLevelTabViewPager() {
        return this.secondLevelTabViewPager;
    }

    private final C655890PhI getSecondLevelTabPagerAdapter() {
        return (C655890PhI) this.secondLevelTabPagerAdapter$delegate.getValue();
    }

    public Function1<Context, C04DF> getCreateCustomViewTabAction() {
        return AFLambdaS369S0000000_15.get$arr$(37);
    }

    public final CopyOnWriteArrayList<InterfaceC655140Pg5> getSecondLevelTabFragmentList() {
        return (CopyOnWriteArrayList) this.secondLevelTabFragmentList$delegate.getValue();
    }

    public final C655160Pg7 getTabPageChangeListener() {
        return (C655160Pg7) this.tabPageChangeListener$delegate.getValue();
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        setCartAnimViewContainer(null);
        setCartAnimView(null);
        setCartFavoriteAnimView(null);
        super.onDestroy();
    }

    @Override // X.InterfaceC654820PfZ
    public void resetData() {
        Iterator<InterfaceC655140Pg5> it = getSecondLevelTabFragmentList().iterator();
        while (it.hasNext()) {
            it.next().resetData();
        }
    }

    private final void fillSecondLevelTabFragmentList() {
        List<C270860Acj> listZi1;
        getSecondLevelTabFragmentList().clear();
        InterfaceC271390Ada interfaceC271390Ada = this.commonOrderSongViewModel;
        if (interfaceC271390Ada != null && (listZi1 = interfaceC271390Ada.Zi1(getFirstLevelTab().getValue())) != null) {
            Iterator<T> it = listZi1.iterator();
            while (it.hasNext()) {
                getSecondLevelTabFragmentList().add(createSecondLevelTabFragment((C270860Acj) it.next()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onInnerSecondLevelTabViewSelected() {
        List<C270860Acj> listZi1;
        InterfaceC271390Ada interfaceC271390Ada = this.commonOrderSongViewModel;
        C270860Acj c270860Acj = null;
        if (interfaceC271390Ada != null && (listZi1 = interfaceC271390Ada.Zi1(getFirstLevelTab().getValue())) != null) {
            Iterator<T> it = listZi1.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                C270860Acj c270860Acj2 = (C270860Acj) next;
                ScrollControlViewPager scrollControlViewPager = this.secondLevelTabViewPager;
                if (scrollControlViewPager != null && c270860Acj2.LJIIJJI == scrollControlViewPager.getCurrentItem()) {
                    c270860Acj = next;
                    break;
                }
            }
            c270860Acj = c270860Acj;
        }
        onSecondLevelTabViewSelected(c270860Acj, SecondLevelTabViewSelectedType.SLIDE);
    }

    public final void initSongListChangeObserver() {
        List<C270860Acj> listZi1;
        InterfaceC271390Ada interfaceC271390Ada = this.commonOrderSongViewModel;
        if (interfaceC271390Ada != null && (listZi1 = interfaceC271390Ada.Zi1(getFirstLevelTab().getValue())) != null) {
            for (C270860Acj c270860Acj : listZi1) {
                int size = getSecondLevelTabFragmentList().size();
                int i = c270860Acj.LJIIJJI;
                if (i >= 0 && i < size) {
                    InterfaceC655140Pg5 interfaceC655140Pg5 = getSecondLevelTabFragmentList().get(c270860Acj.LJIIJJI);
                    Intrinsics.checkNotNullExpressionValue(interfaceC655140Pg5, "get(...)");
                    updateSecondLevelTabSongList(interfaceC655140Pg5, c270860Acj);
                }
            }
        }
        InterfaceC271390Ada interfaceC271390Ada2 = this.commonOrderSongViewModel;
        if (interfaceC271390Ada2 != null) {
            interfaceC271390Ada2.sj0(this, new AObjectS153S0100000_15(this, 15));
        }
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public void initData() throws Resources.NotFoundException {
        List<C270860Acj> listZi1;
        if (isNeedSecondLevelTab()) {
            InterfaceC271390Ada interfaceC271390Ada = this.commonOrderSongViewModel;
            if (interfaceC271390Ada != null) {
                interfaceC271390Ada.gv(this, new AObjectS153S0100000_15(this, 12));
            }
            fillCustomFirstLevelTabData();
            SecondLevelTabView secondLevelTabView = this.secondLevelTabView;
            if (secondLevelTabView != null) {
                secondLevelTabView.setTabSelectedAction(new ALambdaS899S0100000_15(this, 84));
                secondLevelTabView.setCreateCustomViewTabAction(getCreateCustomViewTabAction());
                secondLevelTabView.LJIJJLI();
            }
            ScrollControlViewPager scrollControlViewPager = this.secondLevelTabViewPager;
            if (scrollControlViewPager != null) {
                scrollControlViewPager.a = enableScrollHorizontally();
                scrollControlViewPager.addOnPageChangeListener(getTabPageChangeListener());
                scrollControlViewPager.setOffscreenPageLimit(getOffScreenPageLimit());
                scrollControlViewPager.setAdapter(getSecondLevelTabPagerAdapter());
            }
            InterfaceC271390Ada interfaceC271390Ada2 = this.commonOrderSongViewModel;
            if (interfaceC271390Ada2 != null && (listZi1 = interfaceC271390Ada2.Zi1(getFirstLevelTab().getValue())) != null) {
                updateSecondLevelTabList(listZi1);
            }
            InterfaceC271390Ada interfaceC271390Ada3 = this.commonOrderSongViewModel;
            if (interfaceC271390Ada3 != null) {
                interfaceC271390Ada3.Br(this, new AObjectS153S0100000_15(this, 13));
            }
            if (this.ktvOrderSongDialogLoadOpt) {
                GlobalHandler.LIZIZ().postDelayed(new Runnable() { // from class: X.0Pg6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.initSongListChangeObserver();
                    }
                }, this.delayTime);
            } else {
                initSongListChangeObserver();
            }
            InterfaceC271390Ada interfaceC271390Ada4 = this.commonOrderSongViewModel;
            if (interfaceC271390Ada4 != null) {
                interfaceC271390Ada4.hp(this, new AObjectS153S0100000_15(this, 14));
            }
        }
    }

    public void setCartAnimView(View view) {
        this.cartAnimView = view;
    }

    public void setCartAnimViewContainer(View view) {
        this.cartAnimViewContainer = view;
    }

    public void setCartFavoriteAnimView(View view) {
        this.cartFavoriteAnimView = view;
    }

    public final void setContentContainer(FrameLayout frameLayout) {
        this.contentContainer = frameLayout;
    }

    public final void setSecondLevelTabView(SecondLevelTabView secondLevelTabView) {
        this.secondLevelTabView = secondLevelTabView;
    }

    public final void setSecondLevelTabViewPager(ScrollControlViewPager scrollControlViewPager) {
        this.secondLevelTabViewPager = scrollControlViewPager;
    }

    public final void checkDefaultSelectedSecondLevelTab(String str) {
        onSecondLevelTabViewSelected(getDefaultSecondLevelTabData(str), SecondLevelTabViewSelectedType.Default);
    }

    public static final C270860Acj getDefaultSecondLevelTabData$findSelectedTab(List<C270860Acj> list) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C270860Acj) next).LJII) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (C270860Acj) next;
    }

    public InterfaceC655140Pg5 createSecondLevelTabFragment(C270860Acj secondLevelTabData) {
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        C655180Pg9 c655180Pg9 = CommonDefaultSecondLevelTabFragment.Companion;
        InterfaceC271390Ada interfaceC271390Ada = this.commonOrderSongViewModel;
        c655180Pg9.getClass();
        return new CommonDefaultSecondLevelTabFragment(secondLevelTabData, interfaceC271390Ada);
    }

    public C270860Acj getDefaultSecondLevelTabData(String str) {
        List<C270860Acj> listZi1;
        InterfaceC271390Ada interfaceC271390Ada = this.commonOrderSongViewModel;
        if (interfaceC271390Ada == null || (listZi1 = interfaceC271390Ada.Zi1(getFirstLevelTab().getValue())) == null || listZi1.isEmpty()) {
            return null;
        }
        C270860Acj defaultSecondLevelTabData$findTabByName = getDefaultSecondLevelTabData$findTabByName(listZi1, this.defaultSelectedSecondLevelTabName);
        if (defaultSecondLevelTabData$findTabByName == null) {
            C270860Acj defaultSecondLevelTabData$findTabByName2 = getDefaultSecondLevelTabData$findTabByName(listZi1, str);
            if (defaultSecondLevelTabData$findTabByName2 == null) {
                return getDefaultSecondLevelTabData$findSelectedTab(listZi1);
            }
            return defaultSecondLevelTabData$findTabByName2;
        }
        return defaultSecondLevelTabData$findTabByName;
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public void initView(View view) {
        SecondLevelTabView secondLevelTabView;
        FrameLayout frameLayout;
        ScrollControlViewPager scrollControlViewPager = null;
        if (view != null) {
            secondLevelTabView = (SecondLevelTabView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xke);
        } else {
            secondLevelTabView = null;
        }
        this.secondLevelTabView = secondLevelTabView;
        if (view != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content_container);
        } else {
            frameLayout = null;
        }
        this.contentContainer = frameLayout;
        if (view != null) {
            scrollControlViewPager = (ScrollControlViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xkd);
        }
        this.secondLevelTabViewPager = scrollControlViewPager;
    }

    public final boolean shouldInterceptTabSelected(C270860Acj c270860Acj) {
        boolean z;
        Pair<Integer, UpdateTabType> pairGX;
        InterfaceC271390Ada interfaceC271390Ada = this.commonOrderSongViewModel;
        if (interfaceC271390Ada != null && (pairGX = interfaceC271390Ada.GX()) != null && pairGX.getFirst().intValue() == getFirstLevelTab().getValue()) {
            z = true;
        } else {
            z = false;
        }
        if (c270860Acj == null || c270860Acj.LJIIIIZZ != getFirstLevelTab().getValue() || !z) {
            return true;
        }
        return false;
    }

    public final void updateSecondLevelTabList(List<C270860Acj> list) {
        if (!getSecondLevelTabFragmentList().isEmpty()) {
            return;
        }
        fillSecondLevelTabFragmentList();
        C655890PhI secondLevelTabPagerAdapter = getSecondLevelTabPagerAdapter();
        if (secondLevelTabPagerAdapter != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(getSecondLevelTabFragmentList());
            secondLevelTabPagerAdapter.LJJ(arrayList);
        }
        checkDefaultSelectedSecondLevelTab$default(this, null, 1, null);
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C2059707vM.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS889S0100000_5(this, 25), 52));
        if (disposableSubscribe != null) {
            bind(disposableSubscribe);
        }
        SecondLevelTabView secondLevelTabView = this.secondLevelTabView;
        if (secondLevelTabView != null) {
            secondLevelTabView.setDataAndNotify(list);
        }
    }

    public static final C270860Acj getDefaultSecondLevelTabData$findTabByName(List<C270860Acj> list, String str) {
        Object obj = null;
        if (str == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((C270860Acj) next).LIZ, str)) {
                obj = next;
                break;
            }
        }
        return (C270860Acj) obj;
    }

    public final void updateSecondLevelTabSongList(InterfaceC655140Pg5 interfaceC655140Pg5, C270860Acj c270860Acj) {
        if (interfaceC655140Pg5.isFragmentReady()) {
            interfaceC655140Pg5.setDataAndNotify(c270860Acj, interfaceC655140Pg5.getFillAdapterDataAction(null));
        } else {
            interfaceC655140Pg5.setFragmentReadyAction(new ALambdaS540S0200000_15(interfaceC655140Pg5, c270860Acj, 3));
        }
        postUpdateSecondLevelTabSongList(c270860Acj);
    }

    public BaseFirstLevelTabFragment(String str, InterfaceC271390Ada interfaceC271390Ada) {
        boolean z;
        this.defaultSelectedSecondLevelTabName = str;
        this.commonOrderSongViewModel = interfaceC271390Ada;
        if (C269880Ab9.LIZ() == KtvMode.SOLO_KTV) {
            z = true;
        } else {
            z = false;
        }
        this.ktvOrderSongDialogLoadOpt = !z;
        this.secondLevelTabFragmentList$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(54));
        this.secondLevelTabPagerAdapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 63));
        this.tabPageChangeListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 64));
    }

    public final void onSecondLevelTabPageSelected(int i, Function1<? super Boolean, Unit> function1) {
        C270860Acj c270860AcjTj;
        ScrollControlViewPager scrollControlViewPager = this.secondLevelTabViewPager;
        if (scrollControlViewPager != null && i == scrollControlViewPager.getCurrentItem()) {
            InterfaceC271390Ada interfaceC271390Ada = this.commonOrderSongViewModel;
            if (interfaceC271390Ada != null && (c270860AcjTj = interfaceC271390Ada.Tj(getFirstLevelTab().getValue())) != null && c270860AcjTj.LJIIJJI == i) {
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                    return;
                }
                return;
            } else {
                onInnerSecondLevelTabViewSelected();
                if (function1 == null) {
                    return;
                }
                function1.invoke(Boolean.TRUE);
                return;
            }
        }
        ScrollControlViewPager scrollControlViewPager2 = this.secondLevelTabViewPager;
        if (scrollControlViewPager2 != null) {
            scrollControlViewPager2.LJII(i, new ALambdaS846S0100000_15(this, 61));
        }
        SecondLevelTabView secondLevelTabView = this.secondLevelTabView;
        if (secondLevelTabView != null) {
            secondLevelTabView.scrollToPosition(i);
        }
        onInnerSecondLevelTabViewSelected();
        if (function1 == null) {
            return;
        }
        function1.invoke(Boolean.TRUE);
    }

    @Override // X.InterfaceC654820PfZ
    public void onSecondLevelTabViewSelected(C270860Acj c270860Acj, SecondLevelTabViewSelectedType secondLevelTabViewSelectedType) {
        boolean z;
        ScrollControlViewPager scrollControlViewPager;
        Intrinsics.checkNotNullParameter(secondLevelTabViewSelectedType, "secondLevelTabViewSelectedType");
        if (c270860Acj == null) {
            return;
        }
        if ((secondLevelTabViewSelectedType != SecondLevelTabViewSelectedType.CLICK || ((scrollControlViewPager = this.secondLevelTabViewPager) != null && c270860Acj.LJIIJJI == scrollControlViewPager.getCurrentItem())) && secondLevelTabViewSelectedType != SecondLevelTabViewSelectedType.Default && secondLevelTabViewSelectedType != SecondLevelTabViewSelectedType.SLIDE) {
            z = false;
        } else {
            z = true;
        }
        if (getFirstLevelTab().getValue() == c270860Acj.LJIIIIZZ && z) {
            InterfaceC271390Ada interfaceC271390Ada = this.commonOrderSongViewModel;
            if (interfaceC271390Ada != null) {
                interfaceC271390Ada.jt0(c270860Acj);
            }
            ScrollControlViewPager scrollControlViewPager2 = this.secondLevelTabViewPager;
            if (scrollControlViewPager2 != null) {
                scrollControlViewPager2.LJII(c270860Acj.LJIIJJI, new ALambdaS846S0100000_15(this, 62));
            }
            onSecondLevelTabSelected(c270860Acj);
            int size = getSecondLevelTabFragmentList().size();
            int i = c270860Acj.LJIIJJI;
            if (i >= 0 && i < size) {
                SecondLevelTabView secondLevelTabView = this.secondLevelTabView;
                if (secondLevelTabView != null) {
                    secondLevelTabView.scrollToPosition(i);
                }
                getSecondLevelTabFragmentList().get(c270860Acj.LJIIJJI).onSecondLevelTabSelectStateChange(true, secondLevelTabViewSelectedType, c270860Acj);
            }
        }
    }

    @Override // X.InterfaceC654820PfZ
    public void setCartAnimView(View view, View view2, View view3) {
        if (!(view instanceof ViewGroup)) {
            view = null;
        }
        setCartAnimViewContainer(view);
        setCartAnimView(view2);
        setCartFavoriteAnimView(view3);
    }

    public static /* synthetic */ void checkDefaultSelectedSecondLevelTab$default(BaseFirstLevelTabFragment baseFirstLevelTabFragment, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = null;
            }
            baseFirstLevelTabFragment.checkDefaultSelectedSecondLevelTab(str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkDefaultSelectedSecondLevelTab");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onSecondLevelTabPageSelected$default(BaseFirstLevelTabFragment baseFirstLevelTabFragment, int i, Function1 function1, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                function1 = null;
            }
            baseFirstLevelTabFragment.onSecondLevelTabPageSelected(i, function1);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSecondLevelTabPageSelected");
    }
}
