package X;

import Y.AObjectS152S0100000_14;
import Y.AObjectS71S0200000_14;
import Y.ASListenerS7S0100000_14;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.RecyclerViewPerformanceMonitor;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.window.base.product.holder.WindowLayoutTypes;
import com.bytedance.android.ec.window.base.search.recyclerview.WindowWrapContentStaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NTq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598750NTq extends QFragmentPresenter {
    public C0NT8 a;
    public C0NUV b;
    public boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a2 A[PHI: r0
      0x00a2: PHI (r0v17 java.lang.Integer) = (r0v16 java.lang.Integer), (r0v55 java.lang.Integer) binds: [B:31:0x007c, B:37:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0111 A[PHI: r0
      0x0111: PHI (r0v27 java.lang.Integer) = (r0v26 java.lang.Integer), (r0v46 java.lang.Integer) binds: [B:57:0x00eb, B:63:0x010f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJL() {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C598750NTq.LLJJL():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C598750NTq(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        this.a = (C0NT8) getQContext().vmOfFragment(C0NT8.class);
        LLJL(0);
        C0NT8 c0nt8 = this.a;
        if (c0nt8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0nt8 = null;
        }
        c0nt8.s.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 358), false);
    }

    public final void LLJL(int i) {
        SimpleItemAnimator simpleItemAnimator;
        Fragment fragment = getQContext().getFragment();
        if (fragment != null) {
            final RecyclerView recyclerView = (RecyclerView) getQuery().find(R.id.wpb).view();
            recyclerView.setLayoutManager(new WindowWrapContentStaggeredGridLayoutManager());
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator != null) {
                itemAnimator.setAddDuration(0L);
            }
            RecyclerView.ItemAnimator itemAnimator2 = recyclerView.getItemAnimator();
            if (itemAnimator2 != null) {
                itemAnimator2.setChangeDuration(0L);
            }
            RecyclerView.ItemAnimator itemAnimator3 = recyclerView.getItemAnimator();
            if (itemAnimator3 != null) {
                itemAnimator3.setMoveDuration(0L);
            }
            RecyclerView.ItemAnimator itemAnimator4 = recyclerView.getItemAnimator();
            if (itemAnimator4 != null) {
                itemAnimator4.setRemoveDuration(0L);
            }
            RecyclerView.ItemAnimator itemAnimator5 = recyclerView.getItemAnimator();
            C0NT8 c0nt8 = null;
            if (itemAnimator5 instanceof SimpleItemAnimator) {
                simpleItemAnimator = (SimpleItemAnimator) itemAnimator5;
            } else {
                simpleItemAnimator = null;
            }
            if (simpleItemAnimator != null) {
                simpleItemAnimator.setSupportsChangeAnimations(false);
            }
            C0NT8 c0nt82 = this.a;
            if (c0nt82 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c0nt82 = null;
            }
            WindowLayoutTypes value = c0nt82.s.getValue();
            if (value == null) {
                value = WindowLayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE;
            }
            C0NUV c0nuv = new C0NUV(fragment, value);
            if (true != c0nuv.b) {
                c0nuv.b = true;
            }
            c0nuv.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0NTn
                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeInserted(int i2, int i3) {
                    C0NT8 c0nt83 = null;
                    if (i2 == 0) {
                        C0NT8 c0nt84 = this.a;
                        if (c0nt84 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            c0nt84 = null;
                        }
                        if (!c0nt84.u) {
                            recyclerView.scrollToPosition(0);
                        }
                    }
                    C0NT8 c0nt85 = this.a;
                    if (c0nt85 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        c0nt83 = c0nt85;
                    }
                    c0nt83.u = false;
                }
            });
            this.b = c0nuv;
            recyclerView.setAdapter(c0nuv);
            C0NT8 c0nt83 = this.a;
            if (c0nt83 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c0nt83 = null;
            }
            C23513093c.LIZ(recyclerView, i, c0nt83.s.getValue());
            recyclerView.addOnScrollListener(new RecyclerViewPerformanceMonitor(MonitorScenes.EC_SHOP_PRODUCTS));
            recyclerView.addOnScrollListener(new ASListenerS7S0100000_14(this, 23));
            C0NT8 c0nt84 = this.a;
            if (c0nt84 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c0nt84 = null;
            }
            c0nt84.r.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 354), false);
            C0NT8 c0nt85 = this.a;
            if (c0nt85 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c0nt85 = null;
            }
            LiveData<PagedList<C04FM>> liveData = c0nt85.q;
            if (liveData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("products");
                liveData = null;
            }
            liveData.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 355));
            C0NT8 c0nt86 = this.a;
            if (c0nt86 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c0nt86 = null;
            }
            c0nt86.c.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS71S0200000_14(recyclerView, this, 28));
            C0NT8 c0nt87 = this.a;
            if (c0nt87 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c0nt87 = null;
            }
            c0nt87.f.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 356), false);
            C0NT8 c0nt88 = this.a;
            if (c0nt88 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                c0nt8 = c0nt88;
            }
            c0nt8.g.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 357), false);
        }
    }
}
