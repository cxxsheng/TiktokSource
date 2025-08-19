package X;

import android.content.Context;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.FirstScreenPoint;
import com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.OrderCommonFirstScreenMonitor;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.android.shopping.orderlist.list.container.OrderListRefreshHelper;
import com.bytedance.android.shopping.orderlist.list.viewmodel.OrderListViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E0E, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E0E implements C0E1V {
    public final OrderListViewModel LIZ;
    public final WeakReference<OrderListFragment> LIZIZ;
    public final AtomicBoolean LIZJ;

    @Override // X.C0E1V
    public final void LIZ() {
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor;
        if (this.LIZJ.compareAndSet(false, true)) {
            C0E05 c0e05LIZ = C361690Dzw.LIZ(this.LIZ.b.LIZIZ);
            if (c0e05LIZ != null && (orderCommonFirstScreenMonitor = c0e05LIZ.LIZ) != null) {
                orderCommonFirstScreenMonitor.LIZ(FirstScreenPoint.RENDER_END);
            }
            C0E1W.LIZ(new C0E1Y(3, new Runnable() { // from class: X.0E0D
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    OrderListFragment orderListFragment;
                    Context context;
                    if (C0E0V.LIZ.length() > 0 && (orderListFragment = this.a.LIZIZ.get()) != null && (context = orderListFragment.getContext()) != null) {
                        try {
                            IExternalHybridServiceAdapter iExternaHybridService = ((IAdapterService) ECServiceManager.INSTANCE.getService(IAdapterService.class)).getIExternaHybridService();
                            if (iExternaHybridService != null) {
                                String strReplaceOrAppend = ECUrlUtil.INSTANCE.replaceOrAppend(C0E0V.LIZ, "prerender_cache_key", "order_detail_prerender_key_order_list");
                                C0E0V.LIZ = strReplaceOrAppend;
                                iExternaHybridService.prerenderAnnieWithSchema(context, strReplaceOrAppend, "webcast", 120, "onidle", null);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sh.ord1.lis.ut.ord21", "dopre1ren", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th);
                        }
                    }
                }
            }), this.LIZIZ);
        }
        if (C02Y8.LIZ()) {
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("shouldDelayGul", AFLambdaS303S0000000_7.get$arr$(600));
            C0E1W.LIZ(new C0E1Y(3, new Runnable() { // from class: X.0E0L
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    OrderListRefreshHelper orderListRefreshHelper;
                    OrderListFragment orderListFragment = this.a.LIZIZ.get();
                    if (orderListFragment != null && (orderListRefreshHelper = orderListFragment.G) != null) {
                        orderListRefreshHelper.LJI();
                    }
                }
            }), this.LIZIZ);
        }
    }

    public C0E0E(OrderListViewModel viewModel, WeakReference<OrderListFragment> fragment) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = viewModel;
        this.LIZIZ = fragment;
        this.LIZJ = new AtomicBoolean(false);
    }
}
