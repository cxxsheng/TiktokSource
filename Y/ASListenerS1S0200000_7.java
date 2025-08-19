package Y;

import X.C0DE8;
import X.C0DIV;
import X.C0E6Y;
import X.C337620D5h;
import X.C339980DEj;
import X.C352470Dl4;
import X.C352530DlA;
import X.C352810Dlc;
import X.C352880Dlj;
import X.InterfaceC340430DGc;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.shopping.buynow.controller.BuyNowElevatorGuideController;
import com.bytedance.android.shopping.feed.utils.RecyclerViewExtensionKt;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.product.flow.banner.BannerView;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes53.dex */
public class ASListenerS1S0200000_7 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        if (this.$t != 0) {
            super.onScrollStateChanged(recyclerView, i);
        } else {
            onScrollStateChanged$0(this, recyclerView, i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 2:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 3:
                onScrolled$3(this, recyclerView, i, i2);
                break;
            case 4:
                onScrolled$4(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS1S0200000_7(Object obj, int i) {
        this.$t = i;
        this.l1 = obj;
    }

    public ASListenerS1S0200000_7(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final void onScrollStateChanged$0(ASListenerS1S0200000_7 aSListenerS1S0200000_7, RecyclerView recyclerView, int i) {
        ProductFeedViewModel productFeedViewModel;
        C0DE8 c0de8;
        ProductFeedViewModel productFeedViewModel2;
        ProductFeedViewModel productFeedViewModel3;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C0DE8 c0de82 = ((C339980DEj) aSListenerS1S0200000_7.l1).q;
        if (c0de82 != null && (productFeedViewModel3 = c0de82.LJIJ) != null && (mutableLiveData = productFeedViewModel3.r) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        if (i != 0) {
            if ((i != 1 && i != 2) || (c0de8 = ((C339980DEj) aSListenerS1S0200000_7.l1).q) == null || (productFeedViewModel2 = c0de8.LJIJ) == null) {
                return;
            }
            productFeedViewModel2.x = true;
            return;
        }
        C0DE8 c0de83 = ((C339980DEj) aSListenerS1S0200000_7.l1).q;
        if (c0de83 == null || (productFeedViewModel = c0de83.LJIJ) == null) {
            return;
        }
        productFeedViewModel.x = false;
    }

    public static final void onScrolled$0(ASListenerS1S0200000_7 aSListenerS1S0200000_7, RecyclerView recyclerView, int i, int i2) {
        int position;
        C0DIV c0div;
        ECDraweeView eCDraweeView;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        View viewFindCenterView = RecyclerViewExtensionKt.findCenterView(((C339980DEj) aSListenerS1S0200000_7.l1).getViewPager(), ((C339980DEj) aSListenerS1S0200000_7.l1).getOrientationHelper(), null);
        if (viewFindCenterView != null && !Intrinsics.areEqual((View) aSListenerS1S0200000_7.l0, viewFindCenterView)) {
            aSListenerS1S0200000_7.l0 = viewFindCenterView;
            RecyclerView.LayoutManager layoutManager = ((C339980DEj) aSListenerS1S0200000_7.l1).getViewPager().getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && layoutManager != null) {
                position = layoutManager.getPosition(viewFindCenterView);
            } else {
                position = 0;
            }
            RecyclerView.ViewHolder childViewHolder = ((C339980DEj) aSListenerS1S0200000_7.l1).getViewPager().getChildViewHolder(viewFindCenterView);
            if (childViewHolder instanceof C0DIV) {
                c0div = (C0DIV) childViewHolder;
            } else {
                c0div = null;
            }
            C339980DEj c339980DEj = (C339980DEj) aSListenerS1S0200000_7.l1;
            Iterator<InterfaceC340430DGc> it = c339980DEj.p.iterator();
            while (it.hasNext()) {
                InterfaceC340430DGc next = it.next();
                next.onPageSelected(position, c339980DEj.o);
                if (c0div != null) {
                    eCDraweeView = c0div.a;
                } else {
                    eCDraweeView = null;
                }
                next.LIZ(eCDraweeView);
            }
        }
    }

    public static final void onScrolled$1(ASListenerS1S0200000_7 aSListenerS1S0200000_7, RecyclerView recyclerView, int i, int i2) {
        List<C0E6Y> listLJIILLIIL;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C352530DlA c352530DlA = (C352530DlA) aSListenerS1S0200000_7.l0;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) aSListenerS1S0200000_7.l1;
        String str = c352530DlA.LJFF;
        if (c352530DlA.LJ && str != null && str.length() != 0) {
            YaTaInstance yaTaInstance = c352530DlA.LIZLLL.e;
            if (yaTaInstance != null && (listLJIILLIIL = yaTaInstance.LJIILLIIL("body")) != null) {
                Iterator<C0E6Y> it = listLJIILLIIL.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().LJIJJ(), str)) {
                        if (i3 >= 0) {
                            if (linearLayoutManager.findFirstVisibleItemPosition() > i3) {
                                c352530DlA.LIZ.setVisibility(4);
                                c352530DlA.LIZIZ.setVisibility(0);
                                return;
                            } else {
                                c352530DlA.LIZ.setVisibility(0);
                                ExtensionsKt.gone(c352530DlA.LIZIZ);
                                return;
                            }
                        }
                        return;
                    }
                    i3++;
                }
                return;
            }
            return;
        }
        C352810Dlc.LIZ(c352530DlA.LIZLLL.c, "yata_error", "address component is not registered or render_object_key is null");
    }

    public static final void onScrolled$4(ASListenerS1S0200000_7 aSListenerS1S0200000_7, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        View viewFindCenterView = RecyclerViewExtensionKt.findCenterView(((BannerView) aSListenerS1S0200000_7.l1).getViewPager(), ((BannerView) aSListenerS1S0200000_7.l1).getOrientationHelper(), null);
        if (viewFindCenterView != null && !Intrinsics.areEqual((View) aSListenerS1S0200000_7.l0, viewFindCenterView)) {
            aSListenerS1S0200000_7.l0 = viewFindCenterView;
            BannerView bannerView = (BannerView) aSListenerS1S0200000_7.l1;
            RecyclerView.LayoutManager layoutManager = bannerView.getViewPager().getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            bannerView.setCurPagePos(layoutManager.getPosition(viewFindCenterView));
            BannerView bannerView2 = (BannerView) aSListenerS1S0200000_7.l1;
            Iterator<InterfaceC340430DGc> it = bannerView2.f.iterator();
            while (it.hasNext()) {
                it.next().onPageSelected(bannerView2.getCurPagePos(), false);
            }
        }
    }

    public static final void onScrolled$2(ASListenerS1S0200000_7 aSListenerS1S0200000_7, RecyclerView recyclerView, int i, int i2) {
        SlcDisplayMetrics displayMetrics;
        Float fLIZ;
        Map<String, Object> mapLJIIIZ;
        Object obj;
        boolean z;
        int top;
        Float fLIZ2;
        Map<String, Object> mapLJIIIZ2;
        Object obj2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C352470Dl4 c352470Dl4 = (C352470Dl4) aSListenerS1S0200000_7.l0;
        c352470Dl4.LJ += i2;
        SlcRenderContext slcRenderContext = (SlcRenderContext) aSListenerS1S0200000_7.l1;
        Float fLIZ3 = null;
        if (slcRenderContext != null) {
            displayMetrics = slcRenderContext.getDisplayMetrics();
        } else {
            displayMetrics = null;
        }
        if (c352470Dl4.LJFF) {
            YaTaInstance yaTaInstance = c352470Dl4.LIZ;
            if (yaTaInstance != null && (mapLJIIIZ2 = yaTaInstance.LJIIIZ()) != null && (obj2 = mapLJIIIZ2.get("header_ceiling_position")) != null) {
                fLIZ3 = C352470Dl4.LIZ(obj2);
            }
            float fLJ = C337620D5h.LJ(fLIZ3);
            if (displayMetrics != null && (fLIZ2 = C352470Dl4.LIZ(Integer.valueOf(SlcDimensExtensionsKt.slcDp(Float.valueOf(fLJ), displayMetrics)))) != null) {
                fLJ = fLIZ2.floatValue();
            }
            if (fLJ > 0.0f) {
                RecyclerView.LayoutManager layoutManager = c352470Dl4.LIZJ.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                if (linearLayoutManager.findFirstVisibleItemPosition() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                View viewFindViewByPosition = linearLayoutManager.findViewByPosition(0);
                if (viewFindViewByPosition != null) {
                    top = viewFindViewByPosition.getTop();
                } else {
                    top = 0;
                }
                if (c352470Dl4.LIZLLL) {
                    if (z && (-top) < fLJ) {
                        c352470Dl4.LIZIZ.setVisibility(8);
                        c352470Dl4.LIZLLL = false;
                        return;
                    }
                    return;
                }
                if (!z || (-top) <= fLJ) {
                    return;
                }
                c352470Dl4.LIZIZ.setVisibility(0);
                c352470Dl4.LIZLLL = true;
                return;
            }
            return;
        }
        YaTaInstance yaTaInstance2 = c352470Dl4.LIZ;
        if (yaTaInstance2 != null && (mapLJIIIZ = yaTaInstance2.LJIIIZ()) != null && (obj = mapLJIIIZ.get("header_ceiling_position")) != null) {
            fLIZ3 = C352470Dl4.LIZ(obj);
        }
        float fLJ2 = C337620D5h.LJ(fLIZ3);
        if (displayMetrics != null && (fLIZ = C352470Dl4.LIZ(Integer.valueOf(SlcDimensExtensionsKt.slcDp(Float.valueOf(fLJ2), displayMetrics)))) != null) {
            fLJ2 = fLIZ.floatValue();
        }
        if (fLJ2 <= 0.0f) {
            return;
        }
        if (c352470Dl4.LIZLLL) {
            if (c352470Dl4.LJ >= fLJ2) {
                return;
            }
            c352470Dl4.LIZIZ.setVisibility(8);
            c352470Dl4.LIZLLL = false;
            return;
        }
        if (c352470Dl4.LJ <= fLJ2) {
            return;
        }
        c352470Dl4.LIZIZ.setVisibility(0);
        c352470Dl4.LIZLLL = true;
    }

    public static final void onScrolled$3(ASListenerS1S0200000_7 aSListenerS1S0200000_7, RecyclerView recyclerView, int i, int i2) {
        C0E6Y c0e6yLIZIZ;
        String str;
        String str2;
        Map map;
        Object obj;
        Object obj2;
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 != 0) {
            BuyNowElevatorGuideController buyNowElevatorGuideController = (BuyNowElevatorGuideController) aSListenerS1S0200000_7.l0;
            LinearLayoutManager layoutManager = (LinearLayoutManager) aSListenerS1S0200000_7.l1;
            buyNowElevatorGuideController.getClass();
            Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
            if (buyNowElevatorGuideController.LIZLLL && (c0e6yLIZIZ = buyNowElevatorGuideController.LIZIZ()) != null) {
                NodeData nodeData = c0e6yLIZIZ.getNodeInfo().getNodeData();
                Object obj3 = null;
                if (nodeData != null) {
                    Object objLJIIIZ = nodeData.LJIIIZ("target_yata_key", Reflection.getOrCreateKotlinClass(String.class));
                    if (!(objLJIIIZ instanceof String)) {
                        objLJIIIZ = null;
                    }
                    str = (String) objLJIIIZ;
                } else {
                    str = null;
                }
                NodeData nodeData2 = c0e6yLIZIZ.getNodeInfo().getNodeData();
                if (nodeData2 != null) {
                    Object objLJIIIZ2 = nodeData2.LJIIIZ("target_component_name", Reflection.getOrCreateKotlinClass(String.class));
                    if (!(objLJIIIZ2 instanceof String)) {
                        objLJIIIZ2 = null;
                    }
                    str2 = (String) objLJIIIZ2;
                } else {
                    str2 = null;
                }
                if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
                    NodeData nodeData3 = c0e6yLIZIZ.getNodeInfo().getNodeData();
                    if (nodeData3 != null) {
                        Object objLJIIIZ3 = nodeData3.LJIIIZ("strategy", Reflection.getOrCreateKotlinClass(Map.class));
                        if (!(objLJIIIZ3 instanceof Map)) {
                            objLJIIIZ3 = null;
                        }
                        map = (Map) objLJIIIZ3;
                    } else {
                        map = null;
                    }
                    if (map != null) {
                        obj = map.get("disappear");
                    } else {
                        obj = null;
                    }
                    if (!(obj instanceof String)) {
                        obj = null;
                    }
                    if (Intrinsics.areEqual(obj, BuyNowElevatorGuideController.StrategyDisappear.SCROLL.getStrategy())) {
                        if (buyNowElevatorGuideController.LIZLLL) {
                            buyNowElevatorGuideController.LIZ.setVisibility(8);
                            buyNowElevatorGuideController.LIZLLL = false;
                            return;
                        }
                        return;
                    }
                    if (map != null) {
                        obj2 = map.get("disappear");
                    } else {
                        obj2 = null;
                    }
                    if (!(obj2 instanceof String)) {
                        obj2 = null;
                    }
                    if (!Intrinsics.areEqual(obj2, BuyNowElevatorGuideController.StrategyDisappear.TARGET_SHOW.getStrategy())) {
                        return;
                    }
                    int iLIZIZ = C352880Dlj.LIZIZ(buyNowElevatorGuideController.LIZIZ.e, str2, str);
                    View viewFindViewByPosition = layoutManager.findViewByPosition(iLIZIZ);
                    int iFindLastVisibleItemPosition = layoutManager.findLastVisibleItemPosition();
                    if (map != null) {
                        obj3 = map.get("target_expose_ratio");
                    }
                    if ((obj3 instanceof Integer) && (num = (Integer) obj3) != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    float f = iIntValue / 100.0f;
                    double dLIZ = BuyNowElevatorGuideController.LIZ(viewFindViewByPosition);
                    if (iLIZIZ > iFindLastVisibleItemPosition) {
                        return;
                    }
                    double d = f;
                    if (d > 0.0d && dLIZ < d) {
                        return;
                    }
                    buyNowElevatorGuideController.LIZ.setVisibility(8);
                    buyNowElevatorGuideController.LIZLLL = false;
                }
            }
        }
    }
}
