package com.bytedance.android.ec.window.base.product.presenter.element.extmodule;

import X.AbstractC609120No3;
import X.C0BJE;
import X.C0BJF;
import X.C0NU2;
import X.C0O6C;
import X.C279760Ar5;
import X.C337620D5h;
import X.C357840Dtj;
import X.C596250NKa;
import X.C605410Ni4;
import X.C606080Nj9;
import X.C606900NkT;
import X.C608240Nmd;
import X.C608410Nmu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.Fragment;
import androidx.transition.ChangeBounds;
import androidx.transition.Fade;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.ec.window.base.product.holder.WindowLayoutTypes;
import com.bytedance.android.ec.window.base.product.presenter.element.extmodule.ECWindowProductExtModuleElementPresenter;
import com.bytedance.android.ec.window.base.repository.vo.ClickAction;
import com.bytedance.android.ec.window.base.repository.vo.ECWindowTagContainerDTO;
import com.bytedance.android.ec.window.base.repository.vo.ECWindowTagListDTO;
import com.bytedance.android.ec.window.base.repository.vo.TagContainerUI;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.ec.window.base.view.ECWindowTagListView;
import com.bytedance.android.window.shop.home.BaseWindowTabViewModel;
import com.bytedance.android.window.shop.home.WindowTabExtViewModel;
import com.bytedance.android.window.shop.home.tab.BaseTabViewModel;
import com.bytedance.android.window.shop.home.tab.event.WindowLowPriceRecommendEvent;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECWindowProductExtModuleElementPresenter extends AbstractC609120No3<WindowV2ProductItemVO> implements C0BJE {
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5332m;
    public ConstraintSet n;

    @Override // X.C0BJE
    public final void LLJJ(ClickAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    public final ECWindowTagListView LLJZ() {
        return (ECWindowTagListView) this.g.getValue();
    }

    public final ViewGroup LLJZIJLIL() {
        return (ViewGroup) this.h.getValue();
    }

    public final boolean LLLI() {
        if (this.a.LJ() == WindowLayoutTypes.RECYCLER_VIEW_ITEM_SINGLE) {
            return true;
        }
        return false;
    }

    public final ECWindowTagListDTO LLL() {
        Map<String, ECWindowTagListDTO> map;
        String str;
        Map<String, ECWindowTagListDTO> mapLIZ;
        T t2 = this.e;
        if (t2 != 0) {
            map = t2.K;
        } else {
            map = null;
        }
        ECWindowTagListDTO eCWindowTagListDTOLLJLLL = LLJLLL(map);
        if (eCWindowTagListDTOLLJLLL != null) {
            return eCWindowTagListDTOLLJLLL;
        }
        WindowTabExtViewModel windowTabExtViewModel = (WindowTabExtViewModel) this.j.getValue();
        T t3 = this.e;
        if (t3 == 0 || (str = t3.b) == null) {
            str = "";
        }
        windowTabExtViewModel.getClass();
        C279760Ar5 c279760Ar5 = windowTabExtViewModel.b.get(str);
        if (c279760Ar5 == null || (mapLIZ = c279760Ar5.LIZ()) == null) {
            return null;
        }
        T t4 = this.e;
        if (t4 != 0) {
            Map<String, ECWindowTagListDTO> mapEmptyMap = t4.K;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            t4.K = MapsKt__MapsKt.plus(mapEmptyMap, mapLIZ);
        }
        return LLJLLL(mapLIZ);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        ConstraintLayout constraintLayout;
        ConstraintSet constraintSet;
        String str;
        super.onUnBind();
        ECWindowTagListView eCWindowTagListViewLLJZ = LLJZ();
        if (eCWindowTagListViewLLJZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(eCWindowTagListViewLLJZ);
        }
        T t2 = this.e;
        if (t2 != 0 && (str = t2.b) != null) {
            WindowTabExtViewModel windowTabExtViewModel = (WindowTabExtViewModel) this.j.getValue();
            windowTabExtViewModel.getClass();
            windowTabExtViewModel.a.remove(str);
        }
        if (LLLI()) {
            ViewGroup viewGroupLLJZIJLIL = LLJZIJLIL();
            ViewParent parent = null;
            if (viewGroupLLJZIJLIL != null) {
                parent = viewGroupLLJZIJLIL.getParent();
            }
            if ((parent instanceof ConstraintLayout) && (constraintLayout = (ConstraintLayout) parent) != null && (constraintSet = this.n) != null) {
                constraintSet.applyTo(constraintLayout);
            }
        }
    }

    public final void LLJLIL() {
        ECWindowTagListDTO eCWindowTagListDTOLLL;
        int i;
        int iIntValue;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        List<ECWindowTagContainerDTO> tagContainers;
        ViewGroup.LayoutParams layoutParams;
        C606080Nj9 c606080Nj9;
        T t2 = this.e;
        int iIntValue2 = 0;
        if ((t2 != 0 && (c606080Nj9 = t2.C) != null && Intrinsics.areEqual(c606080Nj9.LIZ(C608240Nmd.LJIIZILJ), Boolean.TRUE)) || ((eCWindowTagListDTOLLL = LLL()) != null && (tagContainers = eCWindowTagListDTOLLL.getTagContainers()) != null && (!tagContainers.isEmpty()))) {
            ViewGroup viewGroupLLJZIJLIL = LLJZIJLIL();
            if (viewGroupLLJZIJLIL != null && (layoutParams = viewGroupLLJZIJLIL.getLayoutParams()) != null) {
                if (!(layoutParams instanceof ConstraintLayout.LayoutParams)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("layoutParams type mismatch, ");
                    sb.append(ConstraintLayout.LayoutParams.class);
                    sb.append(" is expected, but ");
                    sb.append(layoutParams.getClass());
                    sb.append(" actually");
                    ECExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb));
                    return;
                }
                ((ConstraintLayout.LayoutParams) layoutParams).constrainedHeight = false;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroupLLJZIJLIL, viewGroupLLJZIJLIL.getLayoutParams());
                return;
            }
            return;
        }
        int iLIZ = C596250NKa.LIZ(32);
        ECWindowTagListView eCWindowTagListViewLLJZ = LLJZ();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (eCWindowTagListViewLLJZ != null) {
            layoutParams2 = eCWindowTagListViewLLJZ.getLayoutParams();
        }
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            i = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
        } else {
            i = 0;
        }
        int i2 = iLIZ + i;
        Integer numLLLFF = LLLFF(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.store_product_card_extra_info_area));
        if (numLLLFF != null) {
            iIntValue = numLLLFF.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numLLLFF2 = LLLFF(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.store_product_card_source_wrapper));
        if (numLLLFF2 != null) {
            iIntValue2 = numLLLFF2.intValue();
        }
        if (iIntValue + iIntValue2 >= i2) {
            return;
        }
        LLLIIIIL(i2);
    }

    @Override // X.C0BJE
    public final void LLIIIZ(ClickAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        LLLII("window_low_price_component_click");
    }

    public final int LLLFZ(boolean z) {
        C606080Nj9 c606080Nj9;
        T t2 = this.e;
        if (t2 != 0 && (c606080Nj9 = t2.C) != null) {
            C605410Ni4<String> c605410Ni4 = C608240Nmd.LIZ;
            c606080Nj9.LIZIZ(C608240Nmd.LJIILL, Boolean.TRUE);
        }
        return LLLFFI(R.id.store_product_card_extra_info_area, z);
    }

    public static Integer LLLFF(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Integer numValueOf;
        Integer numValueOf2 = null;
        if (view == null || view.getVisibility() == 8) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        int height = view.getHeight();
        if (marginLayoutParams != null) {
            numValueOf = Integer.valueOf(marginLayoutParams.topMargin);
        } else {
            numValueOf = null;
        }
        int iLJI = height + C337620D5h.LJI(numValueOf);
        if (marginLayoutParams != null) {
            numValueOf2 = Integer.valueOf(marginLayoutParams.bottomMargin);
        }
        return Integer.valueOf(iLJI + C337620D5h.LJI(numValueOf2));
    }

    public final String LLJLILLLLZIIL(WindowV2ProductItemVO windowV2ProductItemVO) {
        C606080Nj9 c606080Nj9;
        if (windowV2ProductItemVO != null && (c606080Nj9 = windowV2ProductItemVO.C) != null) {
            C605410Ni4<String> c605410Ni4 = C608240Nmd.LIZ;
            Integer num = (Integer) c606080Nj9.LIZ(C608240Nmd.LJJIII);
            if (num != null) {
                int iIntValue = num.intValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("a1.b7635.c68164.d02462_i");
                sb.append(iIntValue);
                return StringBuilderCache.release(sb);
            }
            return "";
        }
        return "";
    }

    public final ECWindowTagListDTO LLJLLL(Map<String, ECWindowTagListDTO> map) {
        ECWindowTagListDTO eCWindowTagListDTO;
        if (map == null) {
            return null;
        }
        if (LLLI()) {
            eCWindowTagListDTO = map.get("window_compare_price_tag_single");
        } else {
            eCWindowTagListDTO = map.get("window_compare_price_tag_double");
        }
        if (eCWindowTagListDTO != null) {
            return eCWindowTagListDTO;
        }
        return map.get("window_compare_price_tag");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowProductExtModuleElementPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 81));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 82));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 80));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(this, fragment, 18));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 83));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(this, fragment, 19));
        this.f5332m = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 85));
    }

    public final void LLLIIIIL(int i) {
        ViewGroup viewGroupLLJZIJLIL;
        ViewGroup.LayoutParams layoutParams;
        int i2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (!LLLI() && (viewGroupLLJZIJLIL = LLJZIJLIL()) != null && (layoutParams = viewGroupLLJZIJLIL.getLayoutParams()) != null) {
            if (!(layoutParams instanceof ConstraintLayout.LayoutParams)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("layoutParams type mismatch, ");
                sb.append(ConstraintLayout.LayoutParams.class);
                sb.append(" is expected, but ");
                sb.append(layoutParams.getClass());
                sb.append(" actually");
                ECExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb));
                return;
            }
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.constrainedHeight = true;
            int iLIZ = C596250NKa.LIZ(32);
            ECWindowTagListView eCWindowTagListViewLLJZ = LLJZ();
            ViewGroup.LayoutParams layoutParams3 = null;
            if (eCWindowTagListViewLLJZ != null) {
                layoutParams3 = eCWindowTagListViewLLJZ.getLayoutParams();
            }
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                i2 = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            } else {
                i2 = 0;
            }
            layoutParams2.matchConstraintMinHeight = RangesKt___RangesKt.coerceAtLeast(i, iLIZ + i2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroupLLJZIJLIL, viewGroupLLJZIJLIL.getLayoutParams());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLLII(String str) {
        WindowLayoutType windowLayoutType;
        String str2;
        T t2 = this.e;
        if (t2 == 0) {
            return;
        }
        WindowLowPriceRecommendEvent windowLowPriceRecommendEvent = new WindowLowPriceRecommendEvent(str);
        windowLowPriceRecommendEvent.with(((BaseWindowTabViewModel) this.l.getValue()).j.getValue());
        ECWindowViewModel eCWindowViewModel = (ECWindowViewModel) this.f5332m.getValue();
        BaseTabViewModel baseTabViewModel = (BaseTabViewModel) this.l.getValue();
        C606900NkT c606900NkT = WindowLayoutType.Companion;
        WindowLayoutTypes type = this.a.LJ();
        c606900NkT.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C0NU2.LIZ[type.ordinal()];
        if (i == 1 || i != 2) {
            windowLayoutType = WindowLayoutType.DOUBLECOLUMN;
        } else {
            windowLayoutType = WindowLayoutType.SINGLECOLUMN;
        }
        BaseWindowTabViewModel baseWindowTabViewModel = (BaseWindowTabViewModel) this.l.getValue();
        String strLIZ = null;
        if (!(baseWindowTabViewModel instanceof BaseWindowTabViewModel) || baseWindowTabViewModel == null || (str2 = baseWindowTabViewModel.f) == null) {
            str2 = "";
        }
        String str3 = ((ECWindowViewModel) this.f5332m.getValue()).K;
        if (str3 != null) {
            strLIZ = C337620D5h.LIZ(str3, new ALambdaS898S0100000_14(t2, 39));
        }
        windowLowPriceRecommendEvent.appendParam(C608410Nmu.LIZ(eCWindowViewModel, baseTabViewModel, t2, windowLayoutType, str2, strLIZ));
        windowLowPriceRecommendEvent.post(PageFinder.via(getView()), LLJLILLLLZIIL(this.e));
    }

    @Override // X.AbstractC609120No3
    public final void LLJJL(WindowV2ProductItemVO windowV2ProductItemVO) {
        String str;
        T t2;
        String str2;
        ViewGroup.LayoutParams layoutParams;
        ConstraintLayout constraintLayout;
        ViewGroup.LayoutParams layoutParams2;
        ViewParent parent = null;
        if (LLLI()) {
            ConstraintHelper constraintHelper = (ConstraintHelper) this.i.getValue();
            if (constraintHelper != null) {
                constraintHelper.setReferencedIds(new int[]{R.id.store_product_card_extra_info_area, R.id.ec_window_product_bottom_ext_area_wrapper, R.id.store_product_card_source_wrapper});
            }
            View view = (View) this.k.getValue();
            if (view != null && (layoutParams2 = view.getLayoutParams()) != null) {
                if (!(layoutParams2 instanceof ConstraintLayout.LayoutParams)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("layoutParams type mismatch, ");
                    sb.append(ConstraintLayout.LayoutParams.class);
                    sb.append(" is expected, but ");
                    sb.append(layoutParams2.getClass());
                    sb.append(" actually");
                    ECExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb));
                } else {
                    ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams2;
                    layoutParams3.topToTop = 0;
                    layoutParams3.verticalChainStyle = 2;
                    layoutParams3.bottomToTop = R.id.hcf;
                    layoutParams3.verticalBias = 1.0f;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, view.getLayoutParams());
                }
            }
            ViewGroup viewGroupLLJZIJLIL = LLJZIJLIL();
            if (viewGroupLLJZIJLIL != null) {
                parent = viewGroupLLJZIJLIL.getParent();
            }
            if ((parent instanceof ConstraintLayout) && (constraintLayout = (ConstraintLayout) parent) != null && this.n == null) {
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayout);
                this.n = constraintSet;
            }
        }
        ECWindowTagListView eCWindowTagListViewLLJZ = LLJZ();
        if (eCWindowTagListViewLLJZ != null && (layoutParams = eCWindowTagListViewLLJZ.getLayoutParams()) != null) {
            layoutParams.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCWindowTagListViewLLJZ, eCWindowTagListViewLLJZ.getLayoutParams());
        }
        if (windowV2ProductItemVO != null && (str = windowV2ProductItemVO.H) != null && !StringsKt__StringsKt.isBlank(str)) {
            LLJLIL();
            ViewGroup viewGroupLLJZIJLIL2 = LLJZIJLIL();
            if (viewGroupLLJZIJLIL2 != null) {
                int[] iArr = {R.id.store_product_card_extra_info_area, R.id.store_product_card_source_wrapper};
                int i = 0;
                while (true) {
                    Integer numLLLFF = LLLFF(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), iArr[i]));
                    if (numLLLFF != null && numLLLFF.intValue() <= 0) {
                        TimonTransmit.android_view_View_post(viewGroupLLJZIJLIL2, new Runnable() { // from class: X.0Npi
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.LLJLIL();
                            }
                        });
                        break;
                    }
                    i++;
                    if (i >= 2) {
                        LLJLIL();
                        break;
                    }
                }
            }
            if (!LLLIIII(false) && (t2 = this.e) != 0 && (str2 = t2.b) != null) {
                WindowTabExtViewModel windowTabExtViewModel = (WindowTabExtViewModel) this.j.getValue();
                ECWindowProductExtModuleElementPresenter$subscribeExtModule$1 eCWindowProductExtModuleElementPresenter$subscribeExtModule$1 = new ECWindowProductExtModuleElementPresenter$subscribeExtModule$1(this);
                windowTabExtViewModel.getClass();
                windowTabExtViewModel.a.put(str2, new WeakReference<>(eCWindowProductExtModuleElementPresenter$subscribeExtModule$1));
            }
        }
    }

    public final boolean LLLIIII(boolean z) {
        int dp;
        int dp2;
        String str;
        Integer numValueOf;
        ViewGroup.LayoutParams layoutParams;
        TagContainerUI tagContainerUI;
        C606080Nj9 c606080Nj9;
        C606080Nj9 c606080Nj92;
        ViewParent parent;
        ConstraintLayout constraintLayout;
        ViewGroup viewGroupLLJZIJLIL;
        ECWindowTagListView eCWindowTagListViewLLJZ;
        View view;
        ViewGroup.LayoutParams layoutParams2;
        ECWindowTagListDTO eCWindowTagListDTOLLL = LLL();
        if (eCWindowTagListDTOLLL == null) {
            ECWindowTagListView eCWindowTagListViewLLJZ2 = LLJZ();
            if (eCWindowTagListViewLLJZ2 != null) {
                eCWindowTagListViewLLJZ2.setVisibility(8);
            }
            return false;
        }
        String str2 = eCWindowTagListDTOLLL.getExtraInfo().get("margin_left");
        if (str2 != null) {
            dp = ECDensityUtil.INSTANCE.getDp(Integer.valueOf(Integer.parseInt(str2)));
        } else {
            dp = 0;
        }
        String str3 = eCWindowTagListDTOLLL.getExtraInfo().get("margin_right");
        if (str3 != null) {
            dp2 = ECDensityUtil.INSTANCE.getDp(Integer.valueOf(Integer.parseInt(str3)));
        } else {
            dp2 = 0;
        }
        ECWindowTagListView eCWindowTagListViewLLJZ3 = LLJZ();
        if (eCWindowTagListViewLLJZ3 != null && (layoutParams2 = eCWindowTagListViewLLJZ3.getLayoutParams()) != null) {
            if (!(layoutParams2 instanceof ViewGroup.MarginLayoutParams)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("layoutParams type mismatch, ");
                sb.append(ViewGroup.MarginLayoutParams.class);
                sb.append(" is expected, but ");
                sb.append(layoutParams2.getClass());
                sb.append(" actually");
                ECExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb));
            } else {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams.leftMargin = dp;
                marginLayoutParams.rightMargin = dp2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCWindowTagListViewLLJZ3, eCWindowTagListViewLLJZ3.getLayoutParams());
            }
        }
        int i = -1;
        if (z) {
            if (LLLI()) {
                ViewGroup viewGroupLLJZIJLIL2 = LLJZIJLIL();
                if (viewGroupLLJZIJLIL2 != null) {
                    parent = viewGroupLLJZIJLIL2.getParent();
                } else {
                    parent = null;
                }
                if ((parent instanceof ConstraintLayout) && (constraintLayout = (ConstraintLayout) parent) != null && (viewGroupLLJZIJLIL = LLJZIJLIL()) != null && (eCWindowTagListViewLLJZ = LLJZ()) != null && (view = (View) this.k.getValue()) != null) {
                    eCWindowTagListViewLLJZ.setVisibility(0);
                    viewGroupLLJZIJLIL.setVisibility(4);
                    ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                    if (layoutParams3 != null) {
                        if (!(layoutParams3 instanceof ConstraintLayout.LayoutParams)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("layoutParams type mismatch, ");
                            sb2.append(ConstraintLayout.LayoutParams.class);
                            sb2.append(" is expected, but ");
                            sb2.append(layoutParams3.getClass());
                            sb2.append(" actually");
                            ECExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb2));
                        } else {
                            ((ConstraintLayout.LayoutParams) layoutParams3).bottomToTop = -1;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, view.getLayoutParams());
                        }
                    }
                    ConstraintSet constraintSet = new ConstraintSet();
                    constraintSet.clone(constraintLayout);
                    constraintSet.LJIIZILJ(viewGroupLLJZIJLIL.getId(), 0);
                    constraintSet.connect(R.id.y7q, 4, R.id.ec_window_product_bottom_ext_area_wrapper, 3);
                    constraintSet.LJIIZILJ(R.id.store_product_card_source_wrapper, 8);
                    constraintSet.LJIIZILJ(R.id.store_product_card_extra_info_area, 8);
                    TransitionSet transitionSet = new TransitionSet();
                    transitionSet.setDuration(600L);
                    transitionSet.setOrdering(0);
                    ChangeBounds changeBounds = new ChangeBounds();
                    changeBounds.addTarget(R.id.y7q);
                    transitionSet.addTransition(changeBounds);
                    Fade fade = new Fade(1);
                    fade.addTarget(R.id.ec_window_product_bottom_ext_area_wrapper);
                    transitionSet.addTransition(fade);
                    TransitionManager.beginDelayedTransition(constraintLayout, transitionSet);
                    constraintSet.applyTo(constraintLayout);
                }
            } else {
                ECWindowTagListView eCWindowTagListViewLLJZ4 = LLJZ();
                if (eCWindowTagListViewLLJZ4 != null) {
                    C0O6C.LIZ(1, 600L, eCWindowTagListViewLLJZ4, true);
                }
            }
        } else {
            ECWindowTagListView eCWindowTagListViewLLJZ5 = LLJZ();
            if (eCWindowTagListViewLLJZ5 != null) {
                eCWindowTagListViewLLJZ5.setVisibility(0);
            }
        }
        T t2 = this.e;
        if (t2 != 0 && (c606080Nj92 = t2.C) != null) {
            c606080Nj92.LIZIZ(C608240Nmd.LJIILLIIL, Boolean.TRUE);
        }
        T t3 = this.e;
        if (t3 != 0 && (c606080Nj9 = t3.C) != null) {
            c606080Nj9.LIZIZ(C608240Nmd.LJIILL, Boolean.TRUE);
        }
        if (!z || !LLLI()) {
            LLLFFI(R.id.store_product_card_source_wrapper, z);
            LLLFZ(z);
        }
        List<ECWindowTagContainerDTO> tagContainers = eCWindowTagListDTOLLL.getTagContainers();
        if (tagContainers == null || ((tagContainers instanceof Collection) && tagContainers.isEmpty())) {
            i = -2;
        } else {
            for (ECWindowTagContainerDTO eCWindowTagContainerDTO : tagContainers) {
                if (eCWindowTagContainerDTO != null && (tagContainerUI = eCWindowTagContainerDTO.getTagContainerUI()) != null && tagContainerUI.getRightAlignment()) {
                    break;
                }
            }
            i = -2;
        }
        ECWindowTagListView eCWindowTagListViewLLJZ6 = LLJZ();
        if (eCWindowTagListViewLLJZ6 != null && (layoutParams = eCWindowTagListViewLLJZ6.getLayoutParams()) != null) {
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("layoutParams type mismatch, ");
                sb3.append(ViewGroup.MarginLayoutParams.class);
                sb3.append(" is expected, but ");
                sb3.append(layoutParams.getClass());
                sb3.append(" actually");
                ECExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb3));
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParams).width = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCWindowTagListViewLLJZ6, eCWindowTagListViewLLJZ6.getLayoutParams());
            }
        }
        ECWindowTagListView eCWindowTagListViewLLJZ7 = LLJZ();
        if (eCWindowTagListViewLLJZ7 != null) {
            if (LLLI() && eCWindowTagListDTOLLL.singleFormWidth() != null) {
                Integer numSingleFormWidth = eCWindowTagListDTOLLL.singleFormWidth();
                if (numSingleFormWidth != null) {
                    numValueOf = Integer.valueOf(C357840Dtj.LIZ(numSingleFormWidth));
                } else {
                    numValueOf = null;
                }
            } else {
                numValueOf = 0;
            }
            ECWindowTagListView.LIZ(eCWindowTagListViewLLJZ7, eCWindowTagListDTOLLL, numValueOf, 60);
        }
        ECWindowTagListView eCWindowTagListViewLLJZ8 = LLJZ();
        if (eCWindowTagListViewLLJZ8 != null) {
            eCWindowTagListViewLLJZ8.d.add(this);
        }
        ECWindowTagListView eCWindowTagListViewLLJZ9 = LLJZ();
        if (eCWindowTagListViewLLJZ9 != null) {
            eCWindowTagListViewLLJZ9.setSchemaProcessor(new C0BJF() { // from class: X.0NpQ
                @Override // X.C0BJF
                public final String LIZ(String str4) {
                    if (str4 == null) {
                        return null;
                    }
                    ECWindowProductExtModuleElementPresenter eCWindowProductExtModuleElementPresenter = this.LIZ;
                    WindowV2ProductItemVO windowV2ProductItemVO = eCWindowProductExtModuleElementPresenter.e;
                    if (windowV2ProductItemVO == null) {
                        return str4;
                    }
                    String strLLJLILLLLZIIL = eCWindowProductExtModuleElementPresenter.LLJLILLLLZIIL(windowV2ProductItemVO);
                    PageFinder pageFinderVia = PageFinder.via(this.LIZ.getFragment());
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    return C606020Nj3.LIZJ(C606020Nj3.LIZ(windowV2ProductItemVO, ((ECWindowViewModel) this.LIZ.f5332m.getValue()).i.getAuthorId()), pageFinderVia, str4, strLLJLILLLLZIIL);
                }
            });
        }
        BaseTabViewModel baseTabViewModel = (BaseTabViewModel) this.l.getValue();
        C605410Ni4<Set<String>> c605410Ni4 = C608240Nmd.LJIILIIL;
        T t4 = this.e;
        if (t4 == 0 || (str = t4.b) == null) {
            str = "";
        }
        if (baseTabViewModel.cl1(c605410Ni4, str)) {
            ((BaseTabViewModel) this.l.getValue()).bl1(new ALambdaS845S0100000_14(this, 84));
            return true;
        }
        return true;
    }

    public final int LLLFFI(int i, boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), i);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 8) {
            return 0;
        }
        Integer numLLLFF = LLLFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        if (z) {
            C0O6C.LIZ(1, 600L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, false);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        if (numLLLFF == null) {
            return 0;
        }
        return RangesKt___RangesKt.coerceAtLeast(numLLLFF.intValue(), 0);
    }
}
