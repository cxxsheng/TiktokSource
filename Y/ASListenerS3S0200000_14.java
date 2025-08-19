package Y;

import X.C0NJ7;
import X.C0NMQ;
import X.C0NVU;
import X.C599500NWn;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.view.ECHybridListContainer;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.ec.vlayout.LayoutHelper;
import com.bytedance.android.ec.vlayout.VirtualLayoutManager;
import com.bytedance.android.ec.vlayout.layout.StickyLayoutHelper;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStoreViewModel;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class ASListenerS3S0200000_14 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;
    public Object l1;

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

    /* JADX WARN: Multi-variable type inference failed */
    public ASListenerS3S0200000_14(Object obj, ECHybridListContainer eCHybridListContainer, C0NJ7<BaseFollowStoreViewModel> c0nj7) {
        this.$t = c0nj7;
        this.l0 = obj;
        this.l1 = eCHybridListContainer;
    }

    public static final void onScrolled$2(ASListenerS3S0200000_14 aSListenerS3S0200000_14, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ECHybridListEngine engine = ((ECHybridListContainer) aSListenerS3S0200000_14.l0).getEngine();
        if (engine != null) {
            ((C0NJ7) aSListenerS3S0200000_14.l1).LLJLIL(engine);
        }
    }

    public static final void onScrolled$1(ASListenerS3S0200000_14 aSListenerS3S0200000_14, RecyclerView recyclerView, int i, int i2) {
        C599500NWn c599500NWnLIZ;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (!((ECHybridRecyclerView) aSListenerS3S0200000_14.l0).canScrollVertically(1)) {
            ECShopHybridProductViewModel eCShopHybridProductViewModelLLJL = ((C0NMQ) aSListenerS3S0200000_14.l1).LLJL();
            if (eCShopHybridProductViewModelLLJL.i.getValue() == LoadStatus.LoadMoreIn && eCShopHybridProductViewModelLLJL.f7256O && (c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(eCShopHybridProductViewModelLLJL.f.getLifecycleMonitorId()))) != null) {
                c599500NWnLIZ.LJIILLIIL(eCShopHybridProductViewModelLLJL.H);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onScrolled$0(ASListenerS3S0200000_14 aSListenerS3S0200000_14, RecyclerView recyclerView, int i, int i2) {
        StickyLayoutHelper stickyLayoutHelper;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        VirtualLayoutManager layoutManager = ((ECHybridRecyclerView) aSListenerS3S0200000_14.l0).getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type com.bytedance.android.ec.vlayout.VirtualLayoutManager");
        int iFindFirstVisibleItemPosition = layoutManager.findFirstVisibleItemPosition();
        int itemCount = layoutManager.getItemCount();
        LayoutHelper layoutHelperFindLayoutHelperByPosition = layoutManager.findLayoutHelperByPosition(0);
        if (layoutHelperFindLayoutHelperByPosition instanceof StickyLayoutHelper) {
            ((C0NMQ) aSListenerS3S0200000_14.l1).r.put(0, layoutHelperFindLayoutHelperByPosition);
        }
        int i3 = 1;
        do {
            int i4 = iFindFirstVisibleItemPosition + i3;
            if (i4 < itemCount && !((C0NMQ) aSListenerS3S0200000_14.l1).r.containsKey(Integer.valueOf(i4))) {
                LayoutHelper layoutHelperFindLayoutHelperByPosition2 = layoutManager.findLayoutHelperByPosition(i4);
                if (layoutHelperFindLayoutHelperByPosition2 instanceof StickyLayoutHelper) {
                    ((C0NMQ) aSListenerS3S0200000_14.l1).r.put(Integer.valueOf(i4), layoutHelperFindLayoutHelperByPosition2);
                }
            }
            i3++;
        } while (i3 < 3);
        if (!((C0NMQ) aSListenerS3S0200000_14.l1).r.isEmpty()) {
            Set<Integer> setKeySet = ((C0NMQ) aSListenerS3S0200000_14.l1).r.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            int[] intArray = CollectionsKt___CollectionsKt.toIntArray(setKeySet);
            int length = intArray.length;
            for (int i5 = 0; i5 < length; i5++) {
                if (i5 < intArray.length - 1 && (stickyLayoutHelper = ((C0NMQ) aSListenerS3S0200000_14.l1).r.get(Integer.valueOf(intArray[i5]))) != null) {
                    int i6 = intArray[i5 + 1];
                    View fixedView = stickyLayoutHelper.getFixedView();
                    if (fixedView != null) {
                        View viewFindViewByPosition = layoutManager.findViewByPosition(i6);
                        float f = 0.0f;
                        if (viewFindViewByPosition == null) {
                            if (iFindFirstVisibleItemPosition > i6) {
                                f = -fixedView.getHeight();
                            }
                            fixedView.setY(f);
                        } else if (viewFindViewByPosition.getTop() <= fixedView.getBottom()) {
                            fixedView.setY(viewFindViewByPosition.getTop() - fixedView.getHeight());
                        } else {
                            fixedView.setY(0.0f);
                        }
                    }
                }
            }
        }
    }
}
