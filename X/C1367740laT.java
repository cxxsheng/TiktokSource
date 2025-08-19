package X;

import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0laT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1367740laT implements InterfaceC2312851FYi {
    public final C1367710laQ a;
    public final View b;
    public float c;
    public boolean d;
    public final int e;
    public boolean f;
    public boolean g;
    public boolean h;

    @Override // X.InterfaceC2312851FYi
    public final boolean onDoubleClick(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onDown(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onMove(C1FYK detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMoveEnd(C1FYK detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMultiPointerDown(MotionEvent event, int[] location) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(location, "location");
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMultiPointerMove(MotionEvent event, int[] location) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(location, "location");
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMultiPointerSingleTapDown(MotionEvent event, int[] location) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(location, "location");
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMultiPointerSingleTapUp(MotionEvent event, int[] location) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(location, "location");
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMultiPointerUp(MotionEvent event, int[] location) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(location, "location");
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onPointerDown() {
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onPointerUp() {
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onRotation(float f) {
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onRotationBegin(C1FYP detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onRotationEnd(float f) {
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onScale(ScaleGestureDetector scaleFactor) {
        Intrinsics.checkNotNullParameter(scaleFactor, "scaleFactor");
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onScaleBegin(ScaleGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onScaleEnd(float f) {
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onSingleTapConfirmed(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onSingleTapUp(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public void onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.g) {
            this.f = false;
        } else {
            this.f = true;
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked != 1 && actionMasked != 3) {
            return;
        }
        this.g = false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onUp(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.h) {
            TimonTransmit.android_view_View_postDelayed(this.b, new Runnable() { // from class: X.0laS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    C1367740laT c1367740laT = this.a;
                    if (!c1367740laT.h) {
                        return;
                    }
                    boolean z2 = false;
                    c1367740laT.h = false;
                    float f = c1367740laT.c;
                    if ((f >= 0.5d || f < 0.0f) && f > -0.5d) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ((f > 0.0f && f < 0.5d) || f <= -0.5d) {
                        z2 = true;
                    }
                    if (z) {
                        c1367740laT.a.LIZIZ(-1.0E-5f, f);
                        this.a.c = 0.0f;
                    } else {
                        if (!z2) {
                            return;
                        }
                        c1367740laT.a.LIZIZ(1.0E-5f, f);
                        this.a.c = 0.0f;
                    }
                }
            }, 100L);
            return false;
        }
        return false;
    }

    public C1367740laT(C1367710laQ mGestureAdapter, View mView) {
        Intrinsics.checkNotNullParameter(mGestureAdapter, "mGestureAdapter");
        Intrinsics.checkNotNullParameter(mView, "mView");
        this.a = mGestureAdapter;
        this.b = mView;
        this.e = ViewConfiguration.get(C704300RdB.LIZIZ()).getScaledPagingTouchSlop();
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onMoveBegin(C1FYK detector, float f, float f2) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        this.g = true;
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onFling(MotionEvent e1, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e1, "e1");
        Intrinsics.checkNotNullParameter(e2, "e2");
        boolean zLIZIZ = false;
        this.h = false;
        if (this.f) {
            this.f = false;
            if (!this.d) {
                if (Math.abs(e1.getX() - e2.getX()) > Math.abs(e1.getY() - e2.getY())) {
                    zLIZIZ = this.a.LIZIZ(f, this.c);
                }
                this.c = 0.0f;
            }
        }
        return zLIZIZ;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onScroll(MotionEvent e1, MotionEvent e2, float f, float f2) {
        boolean z;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(e1, "e1");
        Intrinsics.checkNotNullParameter(e2, "e2");
        int iAbs = (int) Math.abs(e1.getX() - e2.getX());
        int iAbs2 = (int) Math.abs(e1.getY() - e2.getY());
        int i = this.e;
        if (iAbs > i && iAbs > iAbs2) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        if (iAbs <= i || iAbs <= iAbs2 || this.d) {
            return false;
        }
        float width = this.c + (f / this.b.getWidth());
        this.c = width;
        float fMin = Math.min(width, 1.0f);
        this.c = fMin;
        float fMax = Math.max(fMin, -1.0f);
        this.c = fMax;
        C1367710laQ c1367710laQ = this.a;
        if (!c1367710laQ.LJIIIIZZ) {
            return false;
        }
        if (c1367710laQ.LJIIIZ != -1) {
            List list = (List) c1367710laQ.LIZJ.LJIIL().C9().getValue();
            Integer numValueOf2 = null;
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            } else {
                numValueOf = null;
            }
            List list2 = (List) c1367710laQ.LIZJ.LJIIL().LIZLLL().getValue();
            if (list2 != null) {
                numValueOf2 = Integer.valueOf(list2.size());
            }
            if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
                c1367710laQ.LIZJ.LJIIIZ(-1, true);
            }
        }
        c1367710laQ.LIZ(fMax);
        return true;
    }
}
