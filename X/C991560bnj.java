package X;

import android.graphics.Rect;
import android.util.Range;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.basic.data.NearbyC2CardState;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.LifemallStaggeredGridLayoutManager;
import com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bnj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C991560bnj {
    public final RecyclerView LIZ;
    public final LifecycleOwner LIZIZ;
    public final int LIZJ;
    public final List<AbstractC991550bni> LIZLLL;

    public final void LIZIZ() {
        Iterator it = ((ArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            LIZJ((AbstractC991550bni) it.next(), new Range(Float.valueOf(0.0f), Float.valueOf(0.0f)));
        }
    }

    public final void LIZ() {
        Range range;
        Iterator it = ((ArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            AbstractC991550bni viewholder = (AbstractC991550bni) it.next();
            Intrinsics.checkNotNullParameter(viewholder, "viewholder");
            if (this.LIZIZ.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                RecyclerView.LayoutManager layoutManager = this.LIZ.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type com.bytedance.locallife.aweme.groupon.guesslike.contain.LifemallStaggeredGridLayoutManager");
                int i = ((LifemallStaggeredGridLayoutManager) layoutManager).c;
                RecyclerView.LayoutManager layoutManager2 = this.LIZ.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type com.bytedance.locallife.aweme.groupon.guesslike.contain.LifemallStaggeredGridLayoutManager");
                int i2 = ((LifemallStaggeredGridLayoutManager) layoutManager2).b;
                RecyclerView.LayoutManager layoutManager3 = this.LIZ.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager3, "null cannot be cast to non-null type com.bytedance.locallife.aweme.groupon.guesslike.contain.LifemallStaggeredGridLayoutManager");
                Rect rect = ((LifemallStaggeredGridLayoutManager) layoutManager3).d;
                Rect rect2 = new Rect();
                Rect rect3 = new Rect();
                Rect rect4 = new Rect();
                View itemView = viewholder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                rect3.set(rect.left + itemView.getLeft(), rect.top + itemView.getTop(), rect.left + itemView.getLeft() + itemView.getMeasuredWidth(), rect.top + itemView.getTop() + itemView.getMeasuredHeight());
                rect2.set(Math.max(0, rect.left + itemView.getLeft()), Math.max(this.LIZJ, rect.top + itemView.getTop()), Math.min(rect.left + itemView.getLeft() + itemView.getMeasuredWidth(), i), Math.min(rect.top + itemView.getTop() + itemView.getMeasuredHeight(), i2));
                if (rect4.setIntersect(rect2, rect) && !rect4.isEmpty()) {
                    range = new Range(Float.valueOf((rect4.top - rect3.top) / itemView.getMeasuredHeight()), Float.valueOf(1.0f - ((rect3.bottom - rect4.bottom) / itemView.getMeasuredHeight())));
                } else {
                    range = new Range(Float.valueOf(0.0f), Float.valueOf(0.0f));
                }
                LIZJ(viewholder, range);
            }
        }
    }

    public static void LIZJ(AbstractC991550bni abstractC991550bni, Range range) {
        NearbyC2CardState contextState = NearbyC2CardState.SCROLL;
        abstractC991550bni.getClass();
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(range, "range");
        BaseComponentView<? extends C992170boi> baseComponentView = abstractC991550bni.d;
        if (baseComponentView != null) {
            baseComponentView.LJJI(contextState, range);
        }
    }

    public C991560bnj(LifecycleOwner lifecycleOwner, GuessLikeRecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = recyclerView;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = C840900Ws1.LIZLLL();
        this.LIZLLL = new ArrayList();
        lifecycleOwner.getLifecycle().addObserver(new C991580bnl(this));
    }
}
