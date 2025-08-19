package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hcT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1215220hcT {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(RecyclerView recyclerView, InterfaceC1094970eUW interfaceC1094970eUW) {
        int orientation;
        boolean z;
        boolean z2;
        if (recyclerView.getVisibility() == 0 && recyclerView.isShown() && recyclerView.getGlobalVisibleRect(new Rect())) {
            try {
                int[] iArr = new int[2];
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if (layoutManager instanceof LinearLayoutManager) {
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    iArr = new int[]{linearLayoutManager.findFirstVisibleItemPosition(), linearLayoutManager.findLastVisibleItemPosition()};
                    orientation = linearLayoutManager.getOrientation();
                } else if (layoutManager instanceof GridLayoutManager) {
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                    GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                    iArr = new int[]{gridLayoutManager.findFirstVisibleItemPosition(), gridLayoutManager.findLastVisibleItemPosition()};
                    orientation = gridLayoutManager.getOrientation();
                } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
                    StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                    int spanCount = staggeredGridLayoutManager.getSpanCount();
                    int[] iArr2 = new int[spanCount];
                    int spanCount2 = staggeredGridLayoutManager.getSpanCount();
                    int[] iArr3 = new int[spanCount2];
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
                    for (int i5 = 1; i5 < spanCount2; i5++) {
                        int i6 = iArr3[i5];
                        if (i2 < i6) {
                            i2 = i6;
                        }
                    }
                    iArr = new int[]{i, i2};
                    orientation = staggeredGridLayoutManager.getOrientation();
                } else {
                    orientation = -1;
                }
                if (iArr.length < 2) {
                    return;
                }
                interfaceC1094970eUW.LIZIZ(new Pair<>(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1])));
                int i7 = iArr[0];
                int i8 = iArr[1];
                if (i7 > i8) {
                    return;
                }
                while (true) {
                    if (layoutManager != null) {
                        View viewFindViewByPosition = layoutManager.findViewByPosition(i7);
                        if (viewFindViewByPosition != null && viewFindViewByPosition.getVisibility() == 0 && viewFindViewByPosition.isShown() && viewFindViewByPosition.getGlobalVisibleRect(new Rect())) {
                            Rect rect = new Rect();
                            boolean globalVisibleRect = viewFindViewByPosition.getGlobalVisibleRect(rect);
                            if (orientation == 1) {
                                if (rect.height() >= viewFindViewByPosition.getMeasuredHeight()) {
                                    z2 = true;
                                }
                                z2 = false;
                            } else {
                                if (orientation != 0 || rect.width() < viewFindViewByPosition.getMeasuredWidth()) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (0 != 0 || z) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                            if (globalVisibleRect && z2) {
                                interfaceC1094970eUW.LIZ(i7);
                            }
                        }
                    }
                    if (i7 != i8) {
                        i7++;
                    } else {
                        return;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.ut.rec103", "hcuvisite", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
