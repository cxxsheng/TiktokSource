package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.shopping.orderlist.list.slice.elements.oftenbuy.OrderListOftenBuyRecyclerView;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D6i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337890D6i extends RecyclerView.OnScrollListener {
    public final RecyclerView a;
    public final float b;
    public Function1<? super Integer, Unit> c;

    public final void LLJJIJIL() {
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        double d;
        Function1<? super Integer, Unit> function1;
        RecyclerView.LayoutManager layoutManager = this.a.getLayoutManager();
        if (layoutManager == null) {
            return;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        } else if (layoutManager instanceof GridLayoutManager) {
            LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) layoutManager;
            iFindFirstVisibleItemPosition = linearLayoutManager2.findFirstVisibleItemPosition();
            iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int spanCount = staggeredGridLayoutManager.getSpanCount();
            int[] iArr = new int[spanCount];
            int spanCount2 = staggeredGridLayoutManager.getSpanCount();
            int[] iArr2 = new int[spanCount2];
            staggeredGridLayoutManager.findFirstVisibleItemPositions(iArr);
            staggeredGridLayoutManager.findLastVisibleItemPositions(iArr2);
            iFindFirstVisibleItemPosition = iArr[0];
            iFindLastVisibleItemPosition = iArr2[0];
            for (int i = 1; i < spanCount; i++) {
                int i2 = iArr[i];
                if (iFindFirstVisibleItemPosition > i2) {
                    iFindFirstVisibleItemPosition = i2;
                }
            }
            for (int i3 = 1; i3 < spanCount2; i3++) {
                int i4 = iArr2[i3];
                if (iFindLastVisibleItemPosition < i4) {
                    iFindLastVisibleItemPosition = i4;
                }
            }
        } else {
            iFindFirstVisibleItemPosition = -1;
            iFindLastVisibleItemPosition = -1;
        }
        Pair pair = TuplesKt.to(Integer.valueOf(iFindFirstVisibleItemPosition), Integer.valueOf(iFindLastVisibleItemPosition));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        if (iIntValue > iIntValue2) {
            return;
        }
        while (true) {
            View viewFindViewByPosition = layoutManager.findViewByPosition(iIntValue);
            if (viewFindViewByPosition != null) {
                Rect rect = new Rect();
                if (viewFindViewByPosition.getLocalVisibleRect(rect)) {
                    double height = viewFindViewByPosition.getHeight();
                    double width = viewFindViewByPosition.getWidth();
                    if (height != 0.0d && width != 0.0d) {
                        double d2 = rect.left;
                        double d3 = rect.top;
                        double d4 = rect.right;
                        double d5 = rect.bottom;
                        if (d2 != 0.0d && width != 0.0d) {
                            d4 = width - d2;
                        } else {
                            if (d4 == width || width == 0.0d) {
                                if (d3 != 0.0d && height != 0.0d) {
                                    d = (height - d3) / height;
                                } else if (d5 != height && height != 0.0d) {
                                    d = d5 / height;
                                } else {
                                    d = 1.0d;
                                }
                            }
                            if (d * 100 >= this.b * 100 && (function1 = this.c) != null) {
                                function1.invoke(Integer.valueOf(iIntValue));
                            }
                        }
                        d = d4 / width;
                        if (d * 100 >= this.b * 100) {
                            function1.invoke(Integer.valueOf(iIntValue));
                        }
                    }
                }
            }
            if (iIntValue != iIntValue2) {
                iIntValue++;
            } else {
                return;
            }
        }
    }

    public C337890D6i(OrderListOftenBuyRecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.a = recyclerView;
        this.b = 0.8f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        LLJJIJIL();
    }
}
