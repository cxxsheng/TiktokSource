package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.widget.NoneSymmetryDecoration;
import com.bytedance.android.ec.window.base.product.holder.WindowLayoutTypes;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.093c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23513093c {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final RecyclerView recyclerView, int i, WindowLayoutTypes windowLayoutTypes) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() > 0) {
            recyclerView.scrollToPosition(numValueOf.intValue());
            if (windowLayoutTypes == WindowLayoutTypes.RECYCLER_VIEW_ITEM_SINGLE) {
                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.093d
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        recyclerView.scrollBy(0, 0);
                    }
                });
            } else {
                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.093e
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        recyclerView.scrollBy(0, -1);
                    }
                });
            }
        }
        if (windowLayoutTypes == WindowLayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE) {
            if (recyclerView.getItemDecorationCount() > 0) {
                for (int itemDecorationCount = recyclerView.getItemDecorationCount() - 1; -1 < itemDecorationCount; itemDecorationCount--) {
                    recyclerView.removeItemDecorationAt(itemDecorationCount);
                }
            }
            recyclerView.addItemDecoration(new NoneSymmetryDecoration(recyclerView.getContext(), 4.5f, 4.5f, 0.0f, 9.0f, AFLambdaS356S0000000_4.get$arr$(39)));
            recyclerView.setPadding(C357840Dtj.LIZIZ(Double.valueOf(7.5d)), 0, C357840Dtj.LIZIZ(Double.valueOf(7.5d)), 0);
            return;
        }
        if (windowLayoutTypes == WindowLayoutTypes.RECYCLER_VIEW_ITEM_SINGLE) {
            if (recyclerView.getItemDecorationCount() > 0) {
                for (int itemDecorationCount2 = recyclerView.getItemDecorationCount() - 1; -1 < itemDecorationCount2; itemDecorationCount2--) {
                    recyclerView.removeItemDecorationAt(itemDecorationCount2);
                }
            }
            recyclerView.addItemDecoration(new NoneSymmetryDecoration(recyclerView.getContext(), 0.0f, 0.0f, 0.0f, 12.0f, AFLambdaS356S0000000_4.get$arr$(40)));
            recyclerView.setPadding(C357840Dtj.LIZIZ(12), 0, C357840Dtj.LIZIZ(12), 0);
        }
    }
}
