package X;

import Y.ASListenerS16S0100000_26;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hiB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1218760hiB {
    public RecyclerView LIZ;
    public Function1<? super Integer, Unit> LIZIZ;

    public final void LIZ() {
        int orientation;
        boolean z;
        Function1<? super Integer, Unit> function1;
        RecyclerView recyclerView = this.LIZ;
        if (recyclerView != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            int[] iArr = new int[2];
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                iArr = new int[]{linearLayoutManager.findFirstVisibleItemPosition(), linearLayoutManager.findLastVisibleItemPosition()};
                orientation = linearLayoutManager.getOrientation();
            } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                int spanCount = staggeredGridLayoutManager.getSpanCount();
                if (spanCount <= 0) {
                    iArr = new int[0];
                } else {
                    int[] iArr2 = new int[spanCount];
                    int[] iArr3 = new int[spanCount];
                    staggeredGridLayoutManager.findFirstVisibleItemPositions(iArr2);
                    staggeredGridLayoutManager.findLastVisibleItemPositions(iArr3);
                    int i = iArr2[0];
                    int i2 = iArr3[0];
                    for (int i3 = 1; i3 < spanCount; i3++) {
                        int i4 = iArr2[i3];
                        if (i > i4) {
                            i = i4;
                        }
                    }
                    for (int i5 = 1; i5 < spanCount; i5++) {
                        int i6 = iArr3[i5];
                        if (i2 < i6) {
                            i2 = i6;
                        }
                    }
                    iArr = new int[]{i, i2};
                }
                orientation = staggeredGridLayoutManager.getOrientation();
            } else {
                orientation = -1;
            }
            if (iArr.length < 2) {
                PandaLog.LIZIZ("PostTabRecyclerViewItemExposeUtil", "have not visible item");
                return;
            }
            int i7 = iArr[0];
            int i8 = iArr[1];
            if (i7 > i8) {
                return;
            }
            while (true) {
                if (layoutManager != null) {
                    View viewFindViewByPosition = layoutManager.findViewByPosition(i7);
                    if (viewFindViewByPosition != null) {
                        boolean globalVisibleRect = viewFindViewByPosition.getGlobalVisibleRect(new Rect());
                        if (orientation != 0 ? r0.height() >= viewFindViewByPosition.getMeasuredHeight() * 0.5f : r0.width() >= viewFindViewByPosition.getMeasuredWidth() * 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (globalVisibleRect && z && (function1 = this.LIZIZ) != null) {
                            function1.invoke(Integer.valueOf(i7));
                        }
                    }
                }
                if (i7 != i8) {
                    i7++;
                } else {
                    return;
                }
            }
        }
    }

    public final void LIZIZ(RecyclerView rv, Function1<? super Integer, Unit> onItemExposeListener) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(onItemExposeListener, "onItemExposeListener");
        this.LIZIZ = onItemExposeListener;
        this.LIZ = rv;
        rv.addOnScrollListener(new ASListenerS16S0100000_26(this, 6));
    }
}
