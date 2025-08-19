package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0hcX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class RunnableC1215260hcX implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1215270hcY a;

    public RunnableC1215260hcX(C1215270hcY c1215270hcY) {
        this.a = c1215270hcY;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int orientation;
        int i;
        int i2;
        View viewFindViewByPosition;
        boolean z;
        Function1<? super Integer, Unit> function1;
        C1215270hcY c1215270hcY = this.a;
        RecyclerView recyclerView = c1215270hcY.LIZ;
        if (recyclerView != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            int[] iArr = new int[2];
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                c1215270hcY.getClass();
                iArr = new int[]{linearLayoutManager.findFirstVisibleItemPosition(), linearLayoutManager.findLastVisibleItemPosition()};
                orientation = linearLayoutManager.getOrientation();
            } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                c1215270hcY.getClass();
                int spanCount = staggeredGridLayoutManager.getSpanCount();
                if (spanCount <= 0) {
                    iArr = new int[0];
                } else {
                    int[] iArr2 = new int[spanCount];
                    int[] iArr3 = new int[spanCount];
                    staggeredGridLayoutManager.findFirstVisibleItemPositions(iArr2);
                    staggeredGridLayoutManager.findLastVisibleItemPositions(iArr3);
                    int i3 = iArr2[0];
                    int i4 = iArr3[0];
                    for (int i5 = 1; i5 < spanCount; i5++) {
                        int i6 = iArr2[i5];
                        if (i3 > i6) {
                            i3 = i6;
                        }
                    }
                    for (int i7 = 1; i7 < spanCount; i7++) {
                        int i8 = iArr3[i7];
                        if (i4 < i8) {
                            i4 = i8;
                        }
                    }
                    iArr = new int[]{i3, i4};
                }
                orientation = staggeredGridLayoutManager.getOrientation();
            } else {
                orientation = -1;
            }
            if (iArr.length < 2 || (i2 = iArr[1]) < (i = iArr[0]) || i > i2) {
                return;
            }
            while (true) {
                if (layoutManager != null) {
                    viewFindViewByPosition = layoutManager.findViewByPosition(i);
                } else {
                    viewFindViewByPosition = null;
                }
                c1215270hcY.getClass();
                if (viewFindViewByPosition != null) {
                    boolean globalVisibleRect = viewFindViewByPosition.getGlobalVisibleRect(new Rect());
                    if (orientation != 0 ? r0.height() >= viewFindViewByPosition.getMeasuredHeight() * 0.5f : r0.width() >= viewFindViewByPosition.getMeasuredWidth() * 0.5f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (globalVisibleRect && z && (function1 = c1215270hcY.LIZIZ) != null) {
                        function1.invoke(Integer.valueOf(i));
                    }
                }
                if (i != i2) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }
}
