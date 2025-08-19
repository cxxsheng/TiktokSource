package X;

import Y.ASListenerS4S0100000_9;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hqH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1223780hqH {
    public InterfaceC1223800hqJ LIZ;
    public final boolean LIZIZ;
    public RecyclerView LIZJ;

    public C1223780hqH() {
        this.LIZIZ = true;
        this.LIZIZ = true;
    }

    public final void LIZ() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView.LayoutManager layoutManager;
        int orientation;
        int i;
        int i2;
        View viewFindViewByPosition;
        RecyclerView recyclerView3 = this.LIZJ;
        if (recyclerView3 != null && recyclerView3.getVisibility() == 0 && (recyclerView = this.LIZJ) != null && recyclerView.isShown() && (recyclerView2 = this.LIZJ) != null && recyclerView2.getGlobalVisibleRect(new Rect())) {
            try {
                int[] iArr = new int[2];
                RecyclerView recyclerView4 = this.LIZJ;
                if (recyclerView4 != null) {
                    layoutManager = recyclerView4.getLayoutManager();
                } else {
                    layoutManager = null;
                }
                if (layoutManager instanceof StaggeredGridLayoutManager) {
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
                    orientation = ((StaggeredGridLayoutManager) layoutManager).getOrientation();
                } else if (layoutManager instanceof GridLayoutManager) {
                    GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                    iArr = new int[]{gridLayoutManager.findFirstVisibleItemPosition(), gridLayoutManager.findLastVisibleItemPosition()};
                    orientation = ((GridLayoutManager) layoutManager).getOrientation();
                } else if (layoutManager instanceof LinearLayoutManager) {
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    iArr = new int[]{linearLayoutManager.findFirstVisibleItemPosition(), linearLayoutManager.findLastVisibleItemPosition()};
                    orientation = ((LinearLayoutManager) layoutManager).getOrientation();
                } else {
                    orientation = -1;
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
                    LIZIZ(i, orientation, viewFindViewByPosition);
                    if (i != i2) {
                        i++;
                    } else {
                        return;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.aig13", "hcuvisite", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LIZJ(RecyclerView recyclerView, InterfaceC1223800hqJ interfaceC1223800hqJ) {
        this.LIZ = interfaceC1223800hqJ;
        this.LIZJ = recyclerView;
        if (recyclerView != null && recyclerView.getVisibility() == 0) {
            RecyclerView recyclerView2 = this.LIZJ;
            if (recyclerView2 != null) {
                recyclerView2.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: X.0hqI
                    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
                    public final void onChildViewAttachedToWindow(View view) {
                        Intrinsics.checkNotNullParameter(view, "view");
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
                    public final void onChildViewDetachedFromWindow(View view) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        RecyclerView recyclerView3 = this.a.LIZJ;
                        if (recyclerView3 == null) {
                            return;
                        }
                        int childAdapterPosition = recyclerView3.getChildAdapterPosition(view);
                        InterfaceC1223800hqJ interfaceC1223800hqJ2 = this.a.LIZ;
                        if (interfaceC1223800hqJ2 != null) {
                            interfaceC1223800hqJ2.LIZIZ(childAdapterPosition);
                        }
                    }
                });
            }
            RecyclerView recyclerView3 = this.LIZJ;
            if (recyclerView3 != null) {
                recyclerView3.addOnScrollListener(new ASListenerS4S0100000_9(this, 3));
            }
        }
    }

    public final void LIZIZ(int i, int i2, View view) {
        boolean z;
        boolean z2;
        if (view != null && view.getVisibility() == 0 && view.isShown() && view.getGlobalVisibleRect(new Rect())) {
            Rect rect = new Rect();
            boolean globalVisibleRect = view.getGlobalVisibleRect(rect);
            if (i2 != 1 ? i2 != 0 || rect.width() <= view.getMeasuredWidth() / 2 : rect.height() <= view.getMeasuredHeight() / 2) {
                z = false;
            } else {
                z = true;
            }
            if (globalVisibleRect && this.LIZIZ && z) {
                InterfaceC1223800hqJ interfaceC1223800hqJ = this.LIZ;
                if (interfaceC1223800hqJ != null) {
                    interfaceC1223800hqJ.LIZ(i, true);
                }
            } else {
                InterfaceC1223800hqJ interfaceC1223800hqJ2 = this.LIZ;
                if (interfaceC1223800hqJ2 != null) {
                    interfaceC1223800hqJ2.LIZ(i, false);
                }
            }
            if (i2 != 1 ? i2 != 0 || rect.width() < view.getMeasuredWidth() : rect.height() < view.getMeasuredHeight()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (globalVisibleRect && this.LIZIZ && z2) {
                InterfaceC1223800hqJ interfaceC1223800hqJ3 = this.LIZ;
                if (interfaceC1223800hqJ3 != null) {
                    interfaceC1223800hqJ3.LIZJ(i, true);
                    return;
                }
                return;
            }
            InterfaceC1223800hqJ interfaceC1223800hqJ4 = this.LIZ;
            if (interfaceC1223800hqJ4 == null) {
                return;
            }
            interfaceC1223800hqJ4.LIZJ(i, false);
        }
    }
}
