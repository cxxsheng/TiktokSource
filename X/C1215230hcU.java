package X;

import O.O;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.0hcU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1215230hcU {
    public final RecyclerView LIZ;
    public final InterfaceC1215250hcW LIZIZ;
    public final Set<Integer> LIZJ = new LinkedHashSet();

    public final void LIZ() {
        RecyclerView.LayoutManager layoutManager;
        int i;
        int i2;
        View viewFindViewByPosition;
        RecyclerView recyclerView = this.LIZ;
        if (recyclerView != null && recyclerView.getVisibility() == 0) {
            RecyclerView recyclerView2 = this.LIZ;
            if (recyclerView2 != null && !recyclerView2.isShown()) {
                return;
            }
            RecyclerView recyclerView3 = this.LIZ;
            if (recyclerView3 != null && !recyclerView3.getGlobalVisibleRect(new Rect())) {
                return;
            }
            try {
                int[] iArr = new int[2];
                RecyclerView recyclerView4 = this.LIZ;
                if (recyclerView4 != null) {
                    layoutManager = recyclerView4.getLayoutManager();
                } else {
                    layoutManager = null;
                }
                if (layoutManager instanceof LinearLayoutManager) {
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    iArr = new int[]{linearLayoutManager.findFirstVisibleItemPosition(), linearLayoutManager.findLastVisibleItemPosition()};
                    ((LinearLayoutManager) layoutManager).getOrientation();
                } else if (layoutManager instanceof GridLayoutManager) {
                    GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                    iArr = new int[]{gridLayoutManager.findFirstVisibleItemPosition(), gridLayoutManager.findLastVisibleItemPosition()};
                    ((GridLayoutManager) layoutManager).getOrientation();
                } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                    StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                    int spanCount = staggeredGridLayoutManager.getSpanCount();
                    int[] iArr2 = new int[spanCount];
                    int spanCount2 = staggeredGridLayoutManager.getSpanCount();
                    int[] iArr3 = new int[spanCount2];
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
                    for (int i7 = 1; i7 < spanCount2; i7++) {
                        int i8 = iArr3[i7];
                        if (i4 < i8) {
                            i4 = i8;
                        }
                    }
                    iArr = new int[]{i3, i4};
                    ((StaggeredGridLayoutManager) layoutManager).getOrientation();
                }
                if (iArr.length < 2 || (i = iArr[0]) > (i2 = iArr[1])) {
                    return;
                }
                while (true) {
                    if (layoutManager == null) {
                        viewFindViewByPosition = null;
                    } else {
                        viewFindViewByPosition = layoutManager.findViewByPosition(i);
                    }
                    LIZIZ(i, viewFindViewByPosition);
                    if (i == i2) {
                        return;
                    } else {
                        i++;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.emojihorizontal.gif61.RVItemExposureListener", "hcuvisite", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.LIZIZ("RVItemExposureListener", O.C("error : ", e.getMessage()));
            }
        }
    }

    public C1215230hcU(RecyclerView recyclerView, C1734360v7n c1734360v7n) {
        this.LIZ = recyclerView;
        this.LIZIZ = c1734360v7n;
    }

    public final void LIZIZ(int i, View view) {
        boolean z;
        boolean z2;
        if (view == null) {
            return;
        }
        Rect rect = new Rect();
        if (view.getVisibility() == 0 && view.isShown() && view.getGlobalVisibleRect(rect)) {
            if (rect.height() > view.getMeasuredHeight() / 2) {
                z = true;
            } else {
                z = false;
            }
            if (rect.width() > view.getMeasuredWidth() / 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z && z2 && !this.LIZJ.contains(Integer.valueOf(i))) {
                InterfaceC1215250hcW interfaceC1215250hcW = this.LIZIZ;
                if (interfaceC1215250hcW != null) {
                    interfaceC1215250hcW.LIZ(i);
                }
                this.LIZJ.add(Integer.valueOf(i));
            }
        }
    }
}
