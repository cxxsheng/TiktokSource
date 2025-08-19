package X;

import O.O;
import Y.ASListenerS26S0100000_38;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10CQ, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10CQ {
    public final RecyclerView LIZ;
    public final InterfaceC19248110Bw LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final void LIZIZ() {
        if (this.LIZLLL) {
            C1765910vwg c1765910vwgLIZ = C1765920vwh.LIZ(this.LIZJ);
            if (c1765910vwgLIZ != null) {
                Iterator<C10CQ> it = c1765910vwgLIZ.LIZ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    it.next().LIZ();
                }
                return;
            }
            return;
        }
        LIZ();
    }

    public final void LIZ() {
        RecyclerView.LayoutManager layoutManager;
        int i;
        int i2;
        View viewFindViewByPosition;
        try {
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
                    LIZJ(viewFindViewByPosition);
                    if (i != i2) {
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.mob.exp26.car32", "hcuvisite", "java/lang/Exception", ProfileManager.VERSION);
            C109X.LIZ("CardItemExposureListener", O.C("error : ", e.getMessage()));
        }
    }

    public final void LIZJ(View view) {
        AbstractC192398108r abstractC192398108r;
        T t2;
        boolean z;
        boolean z2;
        if (view == null) {
            return;
        }
        Rect rect = new Rect();
        boolean z3 = false;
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
            if (z && z2) {
                z3 = true;
            }
        }
        RecyclerView recyclerView = this.LIZ;
        RecyclerView.ViewHolder childViewHolder = null;
        if (recyclerView != null) {
            childViewHolder = recyclerView.getChildViewHolder(view);
        }
        if ((childViewHolder instanceof AbstractC192398108r) && (abstractC192398108r = (AbstractC192398108r) childViewHolder) != null && (t2 = abstractC192398108r.a) != 0) {
            if (t2 instanceof C10CR) {
                if (z3) {
                    C10CR c10cr = (C10CR) t2;
                    if (!c10cr.LIZIZ()) {
                        c10cr.LIZ();
                        InterfaceC19248110Bw interfaceC19248110Bw = this.LIZIZ;
                        if (interfaceC19248110Bw != null) {
                            interfaceC19248110Bw.LIZ(abstractC192398108r);
                            return;
                        }
                        return;
                    }
                    return;
                }
                InterfaceC19248110Bw interfaceC19248110Bw2 = this.LIZIZ;
                if (interfaceC19248110Bw2 == null) {
                    return;
                }
                interfaceC19248110Bw2.LIZIZ(abstractC192398108r);
                return;
            }
            if (z3) {
                if (abstractC192398108r.b) {
                    return;
                }
                abstractC192398108r.b = true;
                InterfaceC19248110Bw interfaceC19248110Bw3 = this.LIZIZ;
                if (interfaceC19248110Bw3 == null) {
                    return;
                }
                interfaceC19248110Bw3.LIZ(abstractC192398108r);
                return;
            }
            InterfaceC19248110Bw interfaceC19248110Bw4 = this.LIZIZ;
            if (interfaceC19248110Bw4 == null) {
                return;
            }
            interfaceC19248110Bw4.LIZIZ(abstractC192398108r);
        }
    }

    public C10CQ(RecyclerView recyclerView, InterfaceC19248110Bw interfaceC19248110Bw, String pageKey, boolean z) {
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        this.LIZ = recyclerView;
        this.LIZIZ = interfaceC19248110Bw;
        this.LIZJ = pageKey;
        this.LIZLLL = z;
        int i = C19245610Ax.LIZ;
        ASListenerS26S0100000_38 aSListenerS26S0100000_38 = new ASListenerS26S0100000_38(this, 16);
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(aSListenerS26S0100000_38);
        }
    }
}
