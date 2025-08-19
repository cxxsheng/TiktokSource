package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.GestureDetectorCompat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FWk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2312351FWk {
    public final InterfaceC2312371FWm LIZ;
    public final boolean LIZIZ;
    public final GestureDetectorCompat LIZJ;
    public final C1FWY LIZLLL;
    public final C2312411FWq LJ;

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1FWo] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.1FWj] */
    public C2312351FWk(Context context, C1FWX c1fwx) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = c1fwx;
        this.LIZIZ = true;
        GestureDetector.OnDoubleTapListener onDoubleTapListener = new GestureDetector.OnDoubleTapListener() { // from class: X.1FWn
            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTapEvent(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return false;
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent e) {
                InterfaceC2312371FWm interfaceC2312371FWm;
                Intrinsics.checkNotNullParameter(e, "e");
                C2312351FWk c2312351FWk = this.a;
                if (c2312351FWk.LIZIZ && (interfaceC2312371FWm = c2312351FWk.LIZ) != null) {
                    interfaceC2312371FWm.onDoubleTap(e);
                    return true;
                }
                return false;
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                InterfaceC2312371FWm interfaceC2312371FWm = this.a.LIZ;
                if (interfaceC2312371FWm != null) {
                    interfaceC2312371FWm.onSingleTapConfirmed(e);
                    return true;
                }
                return false;
            }
        };
        GestureDetector.OnGestureListener onGestureListener = new GestureDetector.OnGestureListener() { // from class: X.1FWl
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
                InterfaceC2312371FWm interfaceC2312371FWm = this.a.LIZ;
                if (interfaceC2312371FWm != null) {
                    interfaceC2312371FWm.onLongPress(e);
                }
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                InterfaceC2312371FWm interfaceC2312371FWm = this.a.LIZ;
                if (interfaceC2312371FWm != null) {
                    return interfaceC2312371FWm.onDown(e);
                }
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                InterfaceC2312371FWm interfaceC2312371FWm;
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent == null || (interfaceC2312371FWm = this.a.LIZ) == null) {
                    return false;
                }
                interfaceC2312371FWm.onFling(motionEvent, e2, f, f2);
                return true;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                InterfaceC2312371FWm interfaceC2312371FWm;
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent == null || (interfaceC2312371FWm = this.a.LIZ) == null) {
                    return false;
                }
                return interfaceC2312371FWm.onScroll(motionEvent, e2, f, f2);
            }
        };
        ?? r3 = new InterfaceC2312301FWf() { // from class: X.1FWj
            @Override // X.InterfaceC2312301FWf
            public final void LIZ(View view, C1FWY detector) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(detector, "detector");
                InterfaceC2312371FWm interfaceC2312371FWm = this.LIZ.LIZ;
                if (interfaceC2312371FWm != null) {
                    interfaceC2312371FWm.LIZJ(detector);
                }
            }

            @Override // X.InterfaceC2312301FWf
            public final boolean LIZIZ(View view, C1FWY detector) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(detector, "detector");
                InterfaceC2312371FWm interfaceC2312371FWm = this.LIZ.LIZ;
                if (interfaceC2312371FWm != null) {
                    return interfaceC2312371FWm.LIZLLL(detector);
                }
                return false;
            }

            @Override // X.InterfaceC2312301FWf
            public final boolean LIZJ(View view, C1FWY detector) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(detector, "detector");
                InterfaceC2312371FWm interfaceC2312371FWm = this.LIZ.LIZ;
                if (interfaceC2312371FWm != null) {
                    return interfaceC2312371FWm.LIZIZ(detector);
                }
                return false;
            }
        };
        ?? r2 = new InterfaceC2312431FWs() { // from class: X.1FWo
            @Override // X.InterfaceC2312431FWs
            public final void LIZIZ(C2312411FWq detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
            }

            @Override // X.InterfaceC2312431FWs
            public final void LIZJ(C2312411FWq detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
            }

            @Override // X.InterfaceC2312431FWs
            public final void LIZ(C2312411FWq detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                InterfaceC2312371FWm interfaceC2312371FWm = this.LIZ.LIZ;
                if (interfaceC2312371FWm != null) {
                    interfaceC2312371FWm.LIZ(detector);
                }
            }
        };
        GestureDetectorCompat gestureDetectorCompat = new GestureDetectorCompat(context, onGestureListener);
        this.LIZJ = gestureDetectorCompat;
        this.LIZLLL = new C1FWY(r3);
        this.LJ = new C2312411FWq(context, r2);
        gestureDetectorCompat.setOnDoubleTapListener(onDoubleTapListener);
    }
}
