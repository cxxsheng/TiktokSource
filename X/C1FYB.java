package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.GestureDetectorCompat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FYB, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FYB {
    public final C1FYD LIZ;
    public boolean LIZIZ;
    public final GestureDetectorCompat LIZJ;
    public final C1FYA LIZLLL;
    public final C1FYK LJ;

    /* JADX WARN: Type inference failed for: r3v0, types: [X.1FYE] */
    public C1FYB(Context context, C1FYD c1fyd) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = c1fyd;
        this.LIZIZ = true;
        GestureDetector.OnDoubleTapListener onDoubleTapListener = new GestureDetector.OnDoubleTapListener() { // from class: X.1FYF
            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTapEvent(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return false;
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent e) {
                C1FYD c1fyd2;
                Intrinsics.checkNotNullParameter(e, "e");
                C1FYB c1fyb = this.a;
                if (c1fyb.LIZIZ && (c1fyd2 = c1fyb.LIZ) != null) {
                    c1fyd2.onDoubleTap(e);
                    return true;
                }
                return false;
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C1FYD c1fyd2 = this.a.LIZ;
                if (c1fyd2 != null) {
                    c1fyd2.onSingleTapConfirmed(e);
                    return true;
                }
                return false;
            }
        };
        GestureDetector.OnGestureListener onGestureListener = new GestureDetector.OnGestureListener() { // from class: X.1FYC
            @Override // android.view.GestureDetector.OnGestureListener
            public final void onShowPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C1FYD c1fyd2 = this.a.LIZ;
                if (c1fyd2 != null) {
                    c1fyd2.onLongPress(e);
                }
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C1FYD c1fyd2 = this.a.LIZ;
                if (c1fyd2 != null) {
                    return c1fyd2.onDown(e);
                }
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                C1FYD c1fyd2;
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent == null || (c1fyd2 = this.a.LIZ) == null) {
                    return false;
                }
                c1fyd2.onFling(motionEvent, e2, f, f2);
                return true;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                C1FYD c1fyd2;
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent == null || (c1fyd2 = this.a.LIZ) == null) {
                    return false;
                }
                return c1fyd2.onScroll(motionEvent, e2, f, f2);
            }
        };
        ?? r3 = new C1FYH() { // from class: X.1FYE
            @Override // X.C1FYH
            public final boolean LIZ(View view, C1FYA detector) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(detector, "detector");
                C1FYD c1fyd2 = this.LIZ.LIZ;
                if (c1fyd2 != null) {
                    return c1fyd2.LIZJ(detector);
                }
                return false;
            }

            @Override // X.C1FYH
            public final boolean LIZIZ(View view, C1FYA detector) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(detector, "detector");
                C1FYD c1fyd2 = this.LIZ.LIZ;
                if (c1fyd2 != null) {
                    return c1fyd2.LIZ(detector);
                }
                return false;
            }

            @Override // X.C1FYH
            public final void LIZJ(View view, C1FYA detector) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(detector, "detector");
                C1FYD c1fyd2 = this.LIZ.LIZ;
                if (c1fyd2 != null) {
                    c1fyd2.LIZIZ(detector);
                }
            }
        };
        C1FYM c1fym = new C1FYM() { // from class: X.1FYG
            @Override // X.C1FYM
            public final boolean onMove(C1FYK detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                return true;
            }

            @Override // X.C1FYM
            public final void onMoveBegin(C1FYK detector, float f, float f2) {
                Intrinsics.checkNotNullParameter(detector, "detector");
            }

            @Override // X.C1FYM
            public final void onMoveEnd(C1FYK detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                C1FYD c1fyd2 = this.LIZ.LIZ;
                if (c1fyd2 != null) {
                    c1fyd2.onMoveEnd(detector);
                }
            }
        };
        GestureDetectorCompat gestureDetectorCompat = new GestureDetectorCompat(context, onGestureListener);
        this.LIZJ = gestureDetectorCompat;
        this.LIZLLL = new C1FYA(r3);
        this.LJ = new C1FYK(context, c1fym);
        gestureDetectorCompat.setOnDoubleTapListener(onDoubleTapListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.MotionEvent r9, android.view.View r10) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1FYB.LIZ(android.view.MotionEvent, android.view.View):void");
    }
}
