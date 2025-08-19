package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.widget.NoneSymmetryDecoration;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.093f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23516093f {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        if (recyclerView.getItemDecorationCount() > 0) {
            for (int itemDecorationCount = recyclerView.getItemDecorationCount() - 1; -1 < itemDecorationCount; itemDecorationCount--) {
                recyclerView.removeItemDecorationAt(itemDecorationCount);
            }
        }
    }

    public static void LIZIZ(final RecyclerView recyclerView, int i, LayoutTypes layoutTypes) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() > 0) {
            recyclerView.scrollToPosition(numValueOf.intValue());
            if (layoutTypes == LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE) {
                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.093g
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        recyclerView.scrollBy(0, 0);
                    }
                });
            } else {
                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.093h
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        recyclerView.scrollBy(0, -1);
                    }
                });
            }
        }
        if (layoutTypes == LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE) {
            LIZ(recyclerView);
            recyclerView.addItemDecoration(new NoneSymmetryDecoration(recyclerView.getContext(), 4.5f, 4.5f, 0.0f, 9.0f, AFLambdaS356S0000000_4.get$arr$(37)));
            recyclerView.setPadding(C357840Dtj.LIZIZ(Double.valueOf(7.5d)), 0, C357840Dtj.LIZIZ(Double.valueOf(7.5d)), 0);
        } else {
            if (layoutTypes != LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE) {
                return;
            }
            LIZ(recyclerView);
            recyclerView.addItemDecoration(new NoneSymmetryDecoration(recyclerView.getContext(), 0.0f, 0.0f, 0.0f, 12.0f, AFLambdaS356S0000000_4.get$arr$(38)));
            recyclerView.setPadding(C357840Dtj.LIZIZ(12), 0, C357840Dtj.LIZIZ(12), 0);
        }
    }
}
