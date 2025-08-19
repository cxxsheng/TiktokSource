package X;

import Y.AObjectS159S0100000_21;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.absettings.SearchHotSpotThreeTabUGCFixAB;
import com.ss.android.ugc.aweme.discover.ui.CanSetDragLazyRtlViewPager;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.w;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.vm.SearchUpdateDynamicTabViewModel;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZCN, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZCN extends BaseModule {
    public ViewPager d;
    public View e;
    public AbstractC1217050hfQ f;
    public C0ZCR g;
    public InterfaceC891850Ys0<?> h;
    public C0ZCK i;
    public Integer j;
    public Integer k;
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    public C887320Ykh f2653m;
    public int n;
    public boolean o;
    public boolean p;
    public final C0ZCJ q = new w() { // from class: X.0ZCJ
        @Override // com.ss.android.ugc.aweme.flowfeed.utils.w
        public final void LIZ(int i) {
            C0ZCK c0zck;
            C0Z91 c0z91O;
            C0ZHL c0zhlB0;
            C874120YAt c874120YAt;
            Object obj;
            Object next;
            if (i == 1) {
                C0ZCN c0zcn = this.LIZ;
                if (c0zcn.n == 1) {
                    C0ZCK c0zck2 = c0zcn.i;
                    if (c0zck2 != null && (c0z91O = c0zck2.O()) != null && c0z91O.isRefreshing() && (c0zhlB0 = this.LIZ.B0()) != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
                        Iterator<T> it = c874120YAt.LIZIZ().iterator();
                        while (true) {
                            obj = null;
                            if (it.hasNext()) {
                                next = it.next();
                                if (next instanceof C0Z4H) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        if (next instanceof C0Z4H) {
                            obj = next;
                        }
                        C0Z4H c0z4h = (C0Z4H) obj;
                        if (c0z4h != null) {
                            c0z4h.cancelAll();
                        }
                    }
                    C0ZCK c0zck3 = this.LIZ.i;
                    if (c0zck3 != null && Intrinsics.areEqual(c0zck3.X(), Boolean.TRUE) && (c0zck = this.LIZ.i) != null) {
                        c0zck.A0();
                    }
                }
            }
        }
    };

    public final void J0() {
        InterfaceC896970Z0q interfaceC896970Z0qA0;
        RecyclerViewAbstract recyclerViewAbstractE;
        C0Z91 c0z91O;
        InterfaceC898280Z5r interfaceC898280Z5r;
        int iIntValue;
        if (!this.o) {
            return;
        }
        int iIntValue2 = 0;
        this.o = false;
        View view = this.e;
        if (view != null) {
            view.setTranslationY(0.0f);
        }
        ViewPager viewPager = this.d;
        if (viewPager != null) {
            viewPager.setTranslationY(0.0f);
        }
        ViewPager viewPager2 = this.d;
        if (viewPager2 != null) {
            Integer num = this.j;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            IMExtKt.setHeight(viewPager2, iIntValue);
            int paddingLeft = viewPager2.getPaddingLeft();
            int paddingTop = viewPager2.getPaddingTop();
            int paddingRight = viewPager2.getPaddingRight();
            Integer num2 = this.k;
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            }
            viewPager2.setPadding(paddingLeft, paddingTop, paddingRight, iIntValue2);
        }
        InterfaceC891850Ys0<?> interfaceC891850Ys0 = this.h;
        if (interfaceC891850Ys0 != null) {
            interfaceC896970Z0qA0 = interfaceC891850Ys0.a0();
        } else {
            interfaceC896970Z0qA0 = null;
        }
        if ((interfaceC896970Z0qA0 instanceof InterfaceC898280Z5r) && (interfaceC898280Z5r = (InterfaceC898280Z5r) interfaceC896970Z0qA0) != null) {
            interfaceC898280Z5r.r(this.f);
        }
        C0ZCK c0zck = this.i;
        if (c0zck != null && (c0z91O = c0zck.O()) != null) {
            c0z91O.setOnChildScrollUpCallback(null);
        }
        InterfaceC891850Ys0<?> interfaceC891850Ys02 = this.h;
        if (interfaceC891850Ys02 != null && (recyclerViewAbstractE = interfaceC891850Ys02.e()) != null) {
            recyclerViewAbstractE.LJIIL(this.q);
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0ZCO] */
    public final void I0() {
        InterfaceC896970Z0q interfaceC896970Z0qA0;
        AbstractC1217050hfQ abstractC1217050hfQF;
        View viewLJJIJL;
        RecyclerView recyclerView;
        RecyclerViewAbstract recyclerViewAbstractE;
        C0Z91 c0z91O;
        InterfaceC898280Z5r interfaceC898280Z5r;
        InterfaceC898280Z5r interfaceC898280Z5r2;
        int height;
        if (this.o) {
            return;
        }
        this.o = true;
        ViewPager viewPager = this.d;
        if (viewPager != null) {
            this.j = Integer.valueOf(viewPager.getLayoutParams().height);
            this.k = Integer.valueOf(viewPager.getPaddingBottom());
            int height2 = viewPager.getHeight();
            View view = this.e;
            int height3 = 0;
            if (view != null) {
                height = view.getHeight();
            } else {
                height = 0;
            }
            IMExtKt.setHeight(viewPager, height2 + height);
            int paddingLeft = viewPager.getPaddingLeft();
            int paddingTop = viewPager.getPaddingTop();
            int paddingRight = viewPager.getPaddingRight();
            int paddingBottom = viewPager.getPaddingBottom();
            View view2 = this.e;
            if (view2 != null) {
                height3 = view2.getHeight();
            }
            viewPager.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom + height3);
            this.l = Integer.valueOf(viewPager.getPaddingBottom());
        }
        InterfaceC891850Ys0<?> interfaceC891850Ys0 = this.h;
        InterfaceC896970Z0q interfaceC896970Z0qA02 = null;
        if (interfaceC891850Ys0 != null) {
            interfaceC896970Z0qA0 = interfaceC891850Ys0.a0();
        } else {
            interfaceC896970Z0qA0 = null;
        }
        if ((interfaceC896970Z0qA0 instanceof InterfaceC898280Z5r) && (interfaceC898280Z5r2 = (InterfaceC898280Z5r) interfaceC896970Z0qA0) != null) {
            abstractC1217050hfQF = interfaceC898280Z5r2.f();
        } else {
            abstractC1217050hfQF = null;
        }
        this.f = abstractC1217050hfQF;
        View view3 = this.e;
        InterfaceC891850Ys0<?> interfaceC891850Ys02 = this.h;
        if (interfaceC891850Ys02 != null) {
            viewLJJIJL = interfaceC891850Ys02.LJJIJL();
        } else {
            viewLJJIJL = null;
        }
        if (viewLJJIJL instanceof RecyclerView) {
            recyclerView = (RecyclerView) viewLJJIJL;
        } else {
            recyclerView = null;
        }
        this.g = new C0ZCR(view3, recyclerView, new C0ZCS() { // from class: X.0ZCO
            @Override // X.C0ZCS
            public final void LIZIZ() {
                CanSetDragLazyRtlViewPager canSetDragLazyRtlViewPager;
                C0ZCN c0zcn = this.LIZ;
                if (!c0zcn.o) {
                    return;
                }
                ViewPager viewPager2 = c0zcn.d;
                if ((viewPager2 instanceof CanSetDragLazyRtlViewPager) && (canSetDragLazyRtlViewPager = (CanSetDragLazyRtlViewPager) viewPager2) != null) {
                    canSetDragLazyRtlViewPager.setCanDrag(false);
                }
            }

            @Override // X.C0ZCS
            public final void LIZJ() {
                CanSetDragLazyRtlViewPager canSetDragLazyRtlViewPager;
                C0ZCN c0zcn = this.LIZ;
                if (!c0zcn.o) {
                    return;
                }
                ViewPager viewPager2 = c0zcn.d;
                if ((viewPager2 instanceof CanSetDragLazyRtlViewPager) && (canSetDragLazyRtlViewPager = (CanSetDragLazyRtlViewPager) viewPager2) != null) {
                    canSetDragLazyRtlViewPager.setCanDrag(true);
                }
            }

            @Override // X.C0ZCS
            public final void LIZ(float f) {
                int paddingBottom2;
                int iIntValue;
                CanSetDragLazyRtlViewPager canSetDragLazyRtlViewPager;
                if (!this.LIZ.o) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onTabTranslationYChanged: translationY：");
                sb.append(f);
                sb.append("   newPadding: ");
                ViewPager viewPager2 = this.LIZ.d;
                if (viewPager2 != null) {
                    paddingBottom2 = viewPager2.getPaddingBottom();
                } else {
                    paddingBottom2 = -1;
                }
                sb.append(paddingBottom2);
                StringBuilderCache.release(sb);
                ViewPager viewPager3 = this.LIZ.d;
                if ((viewPager3 instanceof CanSetDragLazyRtlViewPager) && (canSetDragLazyRtlViewPager = (CanSetDragLazyRtlViewPager) viewPager3) != null) {
                    canSetDragLazyRtlViewPager.setCanDrag(true);
                }
                C0ZCN c0zcn = this.LIZ;
                ViewPager viewPager4 = c0zcn.d;
                if (viewPager4 != null) {
                    viewPager4.setTranslationY(f);
                    int paddingLeft2 = viewPager4.getPaddingLeft();
                    int paddingTop2 = viewPager4.getPaddingTop();
                    int paddingRight2 = viewPager4.getPaddingRight();
                    Integer num = c0zcn.l;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    viewPager4.setPadding(paddingLeft2, paddingTop2, paddingRight2, iIntValue - Math.abs((int) f));
                }
            }
        });
        InterfaceC891850Ys0<?> interfaceC891850Ys03 = this.h;
        if (interfaceC891850Ys03 != null) {
            interfaceC896970Z0qA02 = interfaceC891850Ys03.a0();
        }
        if ((interfaceC896970Z0qA02 instanceof InterfaceC898280Z5r) && (interfaceC898280Z5r = (InterfaceC898280Z5r) interfaceC896970Z0qA02) != null) {
            interfaceC898280Z5r.r(this.g);
        }
        C0ZCK c0zck = this.i;
        if (c0zck != null && (c0z91O = c0zck.O()) != null) {
            c0z91O.setOnChildScrollUpCallback(new InterfaceC2187461AcX() { // from class: X.0ZCP
                @Override // X.InterfaceC2187461AcX
                public final boolean LIZ(View view4) {
                    View viewLJJIJL2;
                    Boolean boolValueOf;
                    Float fValueOf;
                    Float fValueOf2;
                    InterfaceC891850Ys0<?> interfaceC891850Ys04;
                    RecyclerViewAbstract recyclerViewAbstractE2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setOnChildScrollUpCallback: canScrollVertically：");
                    InterfaceC891850Ys0<?> interfaceC891850Ys05 = this.LIZ.h;
                    View viewLJJIJL3 = null;
                    if (interfaceC891850Ys05 != null) {
                        viewLJJIJL2 = interfaceC891850Ys05.LJJIJL();
                    } else {
                        viewLJJIJL2 = null;
                    }
                    if (!(viewLJJIJL2 instanceof RecyclerView)) {
                        viewLJJIJL2 = null;
                    }
                    if (viewLJJIJL2 != null) {
                        boolValueOf = Boolean.valueOf(viewLJJIJL2.canScrollVertically(-1));
                    } else {
                        boolValueOf = null;
                    }
                    sb.append(boolValueOf);
                    StringBuilderCache.release(sb);
                    ViewPager viewPager2 = this.LIZ.d;
                    if (viewPager2 != null) {
                        fValueOf = Float.valueOf(viewPager2.getTranslationY());
                    } else {
                        fValueOf = null;
                    }
                    if (!Intrinsics.areEqual(fValueOf, 0.0f)) {
                        return true;
                    }
                    ViewPager viewPager3 = this.LIZ.d;
                    if (viewPager3 != null) {
                        fValueOf2 = Float.valueOf(viewPager3.getTranslationY());
                    } else {
                        fValueOf2 = null;
                    }
                    if (Intrinsics.areEqual(fValueOf2, 0.0f) && (interfaceC891850Ys04 = this.LIZ.h) != null && (recyclerViewAbstractE2 = interfaceC891850Ys04.e()) != null && recyclerViewAbstractE2.computeVerticalScrollOffset() == 0) {
                        return false;
                    }
                    InterfaceC891850Ys0<?> interfaceC891850Ys06 = this.LIZ.h;
                    if (interfaceC891850Ys06 != null) {
                        viewLJJIJL3 = interfaceC891850Ys06.LJJIJL();
                    }
                    if ((viewLJJIJL3 instanceof RecyclerView) && viewLJJIJL3 != null) {
                        return viewLJJIJL3.canScrollVertically(-1);
                    }
                    return ViewCompat.canScrollVertically(view4, -1);
                }
            });
        }
        InterfaceC891850Ys0<?> interfaceC891850Ys04 = this.h;
        if (interfaceC891850Ys04 != null && (recyclerViewAbstractE = interfaceC891850Ys04.e()) != null) {
            recyclerViewAbstractE.LJIILLIIL(this.q);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        View view;
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        C0ZCR c0zcr = this.g;
        if (c0zcr != null && (view = c0zcr.LIZIZ) != null) {
            if (Math.abs(view.getTranslationY()) > 0.0f && Math.abs(c0zcr.LIZIZ.getTranslationY()) < c0zcr.LIZIZ.getHeight() / 2) {
                c0zcr.LIZIZ.setTranslationY(0.0f);
                C0ZCS c0zcs = c0zcr.LIZLLL;
                if (c0zcs != null) {
                    c0zcs.LIZ(c0zcr.LIZIZ.getTranslationY());
                }
                C0ZCS c0zcs2 = c0zcr.LIZLLL;
                if (c0zcs2 != null) {
                    c0zcs2.LIZJ();
                    return;
                }
                return;
            }
            if (Math.abs(c0zcr.LIZIZ.getTranslationY()) >= c0zcr.LIZIZ.getHeight() || Math.abs(c0zcr.LIZIZ.getTranslationY()) < c0zcr.LIZIZ.getHeight() / 2) {
                return;
            }
            c0zcr.LIZIZ.setTranslationY(-r1.getHeight());
            C0ZCS c0zcs3 = c0zcr.LIZLLL;
            if (c0zcs3 != null) {
                c0zcs3.LIZ(c0zcr.LIZIZ.getTranslationY());
            }
            C0ZCS c0zcs4 = c0zcr.LIZLLL;
            if (c0zcs4 == null) {
                return;
            }
            c0zcs4.LIZIZ();
        }
    }

    public final void reset() {
        CanSetDragLazyRtlViewPager canSetDragLazyRtlViewPager;
        CanSetDragLazyRtlViewPager canSetDragLazyRtlViewPager2;
        C0ZHL c0zhlB0;
        FragmentActivity fragmentActivity;
        NextLiveData<Integer> nextLiveData;
        this.n = 0;
        C887320Ykh c887320Ykh = this.f2653m;
        if (c887320Ykh != null && (nextLiveData = c887320Ykh.a) != null) {
            nextLiveData.setValue(0);
        }
        if (((Boolean) SearchHotSpotThreeTabUGCFixAB.LIZ.getValue()).booleanValue()) {
            if (!this.p || (c0zhlB0 = B0()) == null || (fragmentActivity = c0zhlB0.LIZJ) == null || !Intrinsics.areEqual(((SearchUpdateDynamicTabViewModel) ViewModelProviders.of(fragmentActivity).get(SearchUpdateDynamicTabViewModel.class)).e.getValue(), Boolean.TRUE)) {
                ViewPager viewPager = this.d;
                if ((viewPager instanceof CanSetDragLazyRtlViewPager) && (canSetDragLazyRtlViewPager2 = (CanSetDragLazyRtlViewPager) viewPager) != null) {
                    canSetDragLazyRtlViewPager2.setCanDrag(true);
                }
            }
        } else {
            ViewPager viewPager2 = this.d;
            if ((viewPager2 instanceof CanSetDragLazyRtlViewPager) && (canSetDragLazyRtlViewPager = (CanSetDragLazyRtlViewPager) viewPager2) != null) {
                canSetDragLazyRtlViewPager.setCanDrag(true);
            }
        }
        C0ZCR c0zcr = this.g;
        if (c0zcr != null) {
            ViewPropertyAnimator viewPropertyAnimator = c0zcr.LJ;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            c0zcr.LJ = null;
            RecyclerView recyclerView = c0zcr.LIZJ;
            if (recyclerView != null) {
                recyclerView.removeOnScrollListener(c0zcr.LJFF);
            }
        }
        this.g = null;
        J0();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        Fragment fragment;
        CanSetDragLazyRtlViewPager canSetDragLazyRtlViewPager;
        boolean zPush = SceneContextTracker.push(this, "setUserVisibleHint", "business");
        super.setUserVisibleHint(z);
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null && fragment.isAdded() && this.n == 1) {
            if (z) {
                I0();
                return;
            }
            ViewPager viewPager = this.d;
            if ((viewPager instanceof CanSetDragLazyRtlViewPager) && (canSetDragLazyRtlViewPager = (CanSetDragLazyRtlViewPager) viewPager) != null) {
                canSetDragLazyRtlViewPager.setCanDrag(true);
            }
            J0();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        NextLiveData<Integer> nextLiveData;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC891850Ys0)) {
            next = null;
        }
        this.h = (InterfaceC891850Ys0) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C0ZCK) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C0ZCK)) {
            next2 = null;
        }
        this.i = (C0ZCK) next2;
        C887320Ykh c887320Ykh = (C887320Ykh) new ViewModelProvider(moduleContext.LIZJ).get(C887320Ykh.class);
        this.f2653m = c887320Ykh;
        if (c887320Ykh != null && (nextLiveData = c887320Ykh.a) != null) {
            nextLiveData.setValue(0);
        }
        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 instanceof C0Z4H) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (next3 instanceof C0Z4H) {
            obj = next3;
        }
        C0Z4H c0z4h = (C0Z4H) obj;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 300));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        FragmentActivity fragmentActivity;
        ViewPager viewPager;
        FragmentActivity fragmentActivity2;
        SearchResultActivity searchResultActivity;
        SearchResultFragment searchResultFragmentO4;
        C1175810gau c1175810gauVW;
        SearchResultActivity searchResultActivity2;
        SearchResultFragment searchResultFragmentO42;
        C1175810gau c1175810gauVW2;
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        ViewGroup viewGroup = null;
        if (c0zhlB0 != null) {
            fragmentActivity = c0zhlB0.LIZJ;
        } else {
            fragmentActivity = null;
        }
        if ((fragmentActivity instanceof SearchResultActivity) && (searchResultActivity2 = (SearchResultActivity) fragmentActivity) != null && (searchResultFragmentO42 = searchResultActivity2.o4()) != null && (c1175810gauVW2 = searchResultFragmentO42.VW()) != null && (view2 = c1175810gauVW2.getView()) != null) {
            viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._4t1_res_0x7f0ac7d0);
        } else {
            viewPager = null;
        }
        this.d = viewPager;
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null) {
            fragmentActivity2 = c0zhlB02.LIZJ;
        } else {
            fragmentActivity2 = null;
        }
        if ((fragmentActivity2 instanceof SearchResultActivity) && (searchResultActivity = (SearchResultActivity) fragmentActivity2) != null && (searchResultFragmentO4 = searchResultActivity.o4()) != null && (c1175810gauVW = searchResultFragmentO4.VW()) != null) {
            viewGroup = c1175810gauVW.B;
        }
        this.e = viewGroup;
    }
}
