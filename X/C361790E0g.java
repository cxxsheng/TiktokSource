package X;

import X.C0D6O;
import X.C0E00;
import X.C0E0F;
import X.C0E0G;
import X.C0E1R;
import X.C0E62;
import X.C0E6Y;
import X.C359700Dwj;
import X.C361790E0g;
import X.C361830E0k;
import X.C361890E0q;
import X.C361900E0r;
import X.InterfaceC359500DwP;
import X.InterfaceC362410E2q;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.event.common.AbsYataEventCenter;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.shopping.orderlist.common.controller.OrderCommonPageConfig;
import com.bytedance.android.shopping.orderlist.common.controller.OrderCommonScrollStrategyController;
import com.bytedance.android.shopping.orderlist.common.eventcenter.core.OrderCommonEventCenter;
import com.bytedance.android.shopping.orderlist.common.freq.OrderFreqControlManager;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.android.shopping.orderlist.list.starter.OrderListParams;
import com.bytedance.android.shopping.orderlist.list.viewmodel.OrderListViewModel;
import com.bytedance.android.shopping.orderlist.list.widget.linkedlist.OrderListLinkedScrollView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0E0g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C361790E0g {
    public final OrderListFragment LIZ;
    public final OrderListViewModel LIZIZ;
    public final YaTaInstance LIZJ;
    public final OrderListLinkedScrollView LIZLLL;
    public final Lazy LJ;
    public final OrderCommonEventCenter LJFF;

    public C361790E0g(FragmentActivity activity, OrderListFragment fragment, OrderListViewModel viewModel, YaTaInstance yaTaInstance, OrderListLinkedScrollView linkedScrollView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(linkedScrollView, "linkedScrollView");
        this.LIZ = fragment;
        this.LIZIZ = viewModel;
        this.LIZJ = yaTaInstance;
        this.LIZLLL = linkedScrollView;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 821));
        this.LJFF = new OrderCommonEventCenter(activity, fragment, yaTaInstance, new C0E16() { // from class: com.bytedance.android.shopping.orderlist.list.container.OrderListEventCenter$baseEventCenter$1
            @Override // X.C0E16
            public final void LJIILJJIL() {
            }

            @Override // X.C0E16
            public final SlcRenderContext LIZ() {
                return this.LIZ.LIZ.f7204m;
            }

            @Override // X.C0E16
            public final InterfaceC362410E2q LJFF() {
                return this.LIZ.LIZ;
            }

            @Override // X.C0E16
            public final InterfaceC359500DwP LJI() {
                return this.LIZ.LIZIZ.c;
            }

            @Override // X.C0E16
            public final C0E1R LJII() {
                return this.LIZ.LIZ.C;
            }

            @Override // X.C0E16
            public final void quitPage() {
                C359700Dwj.LIZ(this.LIZ.LIZ);
            }

            @Override // X.C0E16
            public final void scrollToTop() {
                this.LIZ.LIZLLL.LJIILIIL();
            }

            @Override // X.C0E16
            public final void LJIIJJI() {
                OrderListRefreshHelper orderListRefreshHelper = this.LIZ.LIZ.G;
                if (orderListRefreshHelper != null) {
                    orderListRefreshHelper.LJ = true;
                    orderListRefreshHelper.LJI();
                }
            }

            @Override // X.C0E16
            public final OrderFreqControlManager LJIILIIL() {
                return (OrderFreqControlManager) this.LIZ.LIZ.B.getValue();
            }

            @Override // X.C0E16
            public final View LJIJI() {
                return this.LIZ.LIZ.getView();
            }

            @Override // X.C0E16
            public final String getCurrentSessionId() {
                return this.LIZ.LIZIZ.b.LIZIZ;
            }

            @Override // X.C0E16
            public final void LIZJ() {
                OrderListRequestType orderListRequestType = OrderListRequestType.NORMAL;
                C361790E0g c361790E0g = this.LIZ;
                OrderListRefreshHelper orderListRefreshHelper = c361790E0g.LIZ.G;
                if (orderListRefreshHelper != null) {
                    new ALambdaS480S0200000_7(c361790E0g, orderListRequestType, 140);
                    AFLambdaS303S0000000_7.get$arr$(517);
                    orderListRefreshHelper.LIZJ(orderListRequestType);
                }
            }

            @Override // X.C0E16
            public final void LJIIZILJ(float f) {
                this.LIZ.LIZLLL.LJIIL(f);
            }

            @Override // X.C0E16
            public final void LJIIIIZZ(C0E00 info) {
                Intrinsics.checkNotNullParameter(info, "info");
                this.LIZ.LIZIZ.b.LJI = info;
            }

            @Override // X.C0E16
            public final void LJIILL(int i) {
                OrderListRefreshHelper orderListRefreshHelper = this.LIZ.LIZ.G;
                if (orderListRefreshHelper != null) {
                    orderListRefreshHelper.LJFF(i);
                }
            }

            @Override // X.C0E16
            public final void LJIIL(String bridgeName) {
                Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
                IECJsEventSubscriber iECJsEventSubscriberRemove = this.LIZ.LIZIZ.b.LJIILJJIL.remove(bridgeName);
                if (iECJsEventSubscriberRemove != null) {
                    ECLiveHybridUtil.unregisterJsEventSubscriber(bridgeName, iECJsEventSubscriberRemove);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0E16
            public final void LJ(Map<String, String> newData) {
                Map<String, String> schemaParamsMap;
                Intrinsics.checkNotNullParameter(newData, "newData");
                OrderListViewModel orderListViewModel = this.LIZ.LIZIZ;
                orderListViewModel.getClass();
                for (Map.Entry entry : ((LinkedHashMap) newData).entrySet()) {
                    OrderListParams orderListParams = orderListViewModel.b.LJ;
                    if (orderListParams != null && (schemaParamsMap = orderListParams.getSchemaParamsMap()) != 0) {
                        schemaParamsMap.put(entry.getKey(), entry.getValue());
                    }
                }
            }

            @Override // X.C0E16
            public final void LJIIJ(JSONObject param) throws JSONException {
                Object obj;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                AbsYataEventCenter absYataEventCenterLJIIJJI;
                Intrinsics.checkNotNullParameter(param, "param");
                if (!Intrinsics.areEqual(param.optString("sku_session_id"), this.LIZ.LIZIZ.b.LIZIZ)) {
                    return;
                }
                Map<String, Object> map = C361900E0r.LIZIZ;
                if (map != null) {
                    obj = map.get("event_name");
                } else {
                    obj = null;
                }
                String strValueOf = String.valueOf(obj);
                JSONObject jSONObjectOptJSONObject = param.optJSONObject("response");
                if (jSONObjectOptJSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                param.put("response", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                YaTaInstance yaTaInstance2 = this.LIZ.LIZJ;
                if (yaTaInstance2 != null && (absYataEventCenterLJIIJJI = yaTaInstance2.LJIIJJI()) != null) {
                    absYataEventCenterLJIIJJI.LJII(C0E62.LIZIZ.LIZ(this.LIZ.LIZJ, null, C361900E0r.LIZ, strValueOf, C0D6O.LIZ(param), "operateCartAdd"));
                }
            }

            @Override // X.C0E16
            public final void LJIILLIIL(C0E6Y c0e6y) {
                List<C0E6Y> listLJIILLIIL;
                String strLJIJJ;
                OrderListFragment orderListFragment = this.LIZ.LIZ;
                OrderListLinkedScrollView orderListLinkedScrollView = orderListFragment.v;
                RecyclerView.LayoutManager layoutManager = null;
                if (orderListLinkedScrollView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("linkedScrollView");
                    orderListLinkedScrollView = null;
                }
                RecyclerView yataRecyclerView = orderListLinkedScrollView.getYataRecyclerView();
                YaTaInstance yaTaInstance2 = orderListFragment.l;
                if (yaTaInstance2 != null && (listLJIILLIIL = yaTaInstance2.LJIILLIIL("body")) != null) {
                    Iterator<C0E6Y> it = listLJIILLIIL.iterator();
                    int i = 0;
                    while (true) {
                        if (it.hasNext()) {
                            String strLJIJJ2 = it.next().LJIJJ();
                            if (c0e6y != null) {
                                strLJIJJ = c0e6y.LJIJJ();
                            } else {
                                strLJIJJ = null;
                            }
                            if (Intrinsics.areEqual(strLJIJJ2, strLJIJJ)) {
                                break;
                            } else {
                                i++;
                            }
                        } else {
                            i = -1;
                            break;
                        }
                    }
                    Integer numValueOf = Integer.valueOf(i);
                    if (numValueOf != null && numValueOf.intValue() >= 0) {
                        int iIntValue = numValueOf.intValue();
                        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(orderListFragment.getContext()) { // from class: X.0E14
                            @Override // androidx.recyclerview.widget.LinearSmoothScroller
                            public final int getVerticalSnapPreference() {
                                return -1;
                            }
                        };
                        linearSmoothScroller.setTargetPosition(iIntValue);
                        if (yataRecyclerView != null) {
                            layoutManager = yataRecyclerView.getLayoutManager();
                        }
                        if ((layoutManager instanceof LinearLayoutManager) && layoutManager != null) {
                            layoutManager.startSmoothScroll(linearSmoothScroller);
                        }
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0E16
            public final void LJIIIZ(JSONObject param) throws JSONException {
                boolean z;
                Intrinsics.checkNotNullParameter(param, "param");
                String str = "";
                String strOptString = param.optString("yata_session_id", "");
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    OrderCommonErrorMonitorKt.LIZ(this.LIZ.LIZIZ.c, "TRIGGER_SAVE_NODE_EVENT_ERROR", "OrderListEventCenter yata_session_id is empty", C0D6O.LIZ(param));
                    return;
                }
                if (!Intrinsics.areEqual(strOptString, this.LIZ.LIZIZ.b.LIZIZ)) {
                    return;
                }
                String strOptString2 = param.optString("event_name");
                if (strOptString2 != null) {
                    str = strOptString2;
                }
                if (str.length() == 0) {
                    OrderCommonErrorMonitorKt.LIZ(this.LIZ.LIZIZ.c, "TRIGGER_SAVE_NODE_EVENT_ERROR", "OrderListEventCenter event_name is empty", C0D6O.LIZ(param));
                    return;
                }
                String str2 = C361900E0r.LIZ;
                if (str2 != null && str2.length() != 0) {
                    JSONObject jSONObjectOptJSONObject = param.optJSONObject("event_params");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    Map<String, Object> mapLIZ = C0D6O.LIZ(jSONObjectOptJSONObject);
                    Map<String, Object> map = C361900E0r.LIZIZ;
                    for (Map.Entry entry : ((HashMap) mapLIZ).entrySet()) {
                        if (map != 0) {
                            map.put(entry.getKey(), entry.getValue());
                        }
                    }
                    C0E0F.LIZIZ(this.LIZ.LIZJ, new C0E0G(str, C361900E0r.LIZ, map), null, "operateSuccessToYataEvent");
                    return;
                }
                OrderCommonErrorMonitorKt.LIZ(this.LIZ.LIZIZ.c, "TRIGGER_SAVE_NODE_EVENT_ERROR", "TAG node saved is empty", C0D6O.LIZ(param));
            }

            @Override // X.C0E16
            public final void LIZLLL(String bridgeName, C361830E0k subscriber) {
                Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
                Intrinsics.checkNotNullParameter(subscriber, "subscriber");
                this.LIZ.LIZIZ.b.LJIILJJIL.put(bridgeName, subscriber);
            }

            @Override // X.C0E16
            public final void LJIJ(String key, C361890E0q scrollStrategy) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(scrollStrategy, "scrollStrategy");
                ((OrderCommonScrollStrategyController) this.LIZ.LJ.getValue()).LIZ(key, scrollStrategy);
            }

            @Override // X.C0E16
            public final void LIZIZ(int i, boolean z) {
                OrderListFragment orderListFragment = this.LIZ.LIZ;
                orderListFragment.getClass();
                int iSlcDp = SlcDimensExtensionsKt.slcDp(Integer.valueOf(i), OrderCommonPageConfig.LIZ());
                OrderListLinkedScrollView orderListLinkedScrollView = null;
                if (z) {
                    OrderListLinkedScrollView orderListLinkedScrollView2 = orderListFragment.v;
                    if (orderListLinkedScrollView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("linkedScrollView");
                    } else {
                        orderListLinkedScrollView = orderListLinkedScrollView2;
                    }
                    orderListLinkedScrollView.getYataRecyclerView().smoothScrollBy(0, iSlcDp);
                    return;
                }
                OrderListLinkedScrollView orderListLinkedScrollView3 = orderListFragment.v;
                if (orderListLinkedScrollView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("linkedScrollView");
                } else {
                    orderListLinkedScrollView = orderListLinkedScrollView3;
                }
                orderListLinkedScrollView.getYataRecyclerView().scrollBy(0, iSlcDp);
            }
        });
    }
}
