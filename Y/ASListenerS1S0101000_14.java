package Y;

import X.C0NLT;
import X.C0NMQ;
import X.C0NS5;
import X.C0NVU;
import X.C599500NWn;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.hybrid.ECStoreHybridTabPresenter;
import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class ASListenerS1S0101000_14 extends RecyclerView.OnScrollListener {
    public final int $t;
    public int i1;
    public Object l0;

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
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS1S0101000_14(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrolled$0(ASListenerS1S0101000_14 aSListenerS1S0101000_14, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        aSListenerS1S0101000_14.i1 += i2;
        C0NS5 c0ns5 = ((ECStoreHybridTabPresenter) aSListenerS1S0101000_14.l0).c;
        if (c0ns5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0ns5 = null;
        }
        C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(c0ns5.Zk1().getLifecycleMonitorId()));
        if (c599500NWnLIZ != null) {
            c599500NWnLIZ.LIZIZ(((ECStoreHybridTabPresenter) aSListenerS1S0101000_14.l0).a.getTabType(), aSListenerS1S0101000_14.i1);
        }
    }

    public static final void onScrolled$1(ASListenerS1S0101000_14 aSListenerS1S0101000_14, RecyclerView recyclerView, int i, int i2) {
        C599500NWn c599500NWnLIZ;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        aSListenerS1S0101000_14.i1 += i2;
        StoreTabConfig storeTabConfig = ((C0NMQ) aSListenerS1S0101000_14.l0).LLJL().H;
        if (storeTabConfig != null && (c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(((C0NMQ) aSListenerS1S0101000_14.l0).LLJL().f.getLifecycleMonitorId()))) != null) {
            c599500NWnLIZ.LIZIZ(storeTabConfig.getTabType(), aSListenerS1S0101000_14.i1);
        }
    }

    public static final void onScrolled$2(ASListenerS1S0101000_14 aSListenerS1S0101000_14, RecyclerView recyclerView, int i, int i2) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        aSListenerS1S0101000_14.i1 += i2;
        C0NLT c0nlt = (C0NLT) aSListenerS1S0101000_14.l0;
        StoreTabConfig storeTabConfig = c0nlt.b;
        if (storeTabConfig != null) {
            ECStoreParam eCStoreParam = c0nlt.LLJJL().a;
            if (eCStoreParam != null) {
                lValueOf = Long.valueOf(eCStoreParam.getLifecycleMonitorId());
            } else {
                lValueOf = null;
            }
            C599500NWn c599500NWnLIZ = C0NVU.LIZ(lValueOf);
            if (c599500NWnLIZ != null) {
                c599500NWnLIZ.LIZIZ(storeTabConfig.getTabType(), aSListenerS1S0101000_14.i1);
            }
        }
    }
}
