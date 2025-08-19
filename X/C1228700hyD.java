package X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hyD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1228700hyD {
    public final View LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public C1228660hy9 LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.0hy9, java.lang.Object] */
    public final void LIZ() {
        View view;
        C564270Lxu c564270Lxu;
        final Rect rect = new Rect(this.LIZ.getLeft() - this.LIZIZ, this.LIZ.getTop() - this.LIZJ, this.LIZ.getRight() + this.LIZLLL, this.LIZ.getBottom() + this.LJ);
        final View view2 = this.LIZ;
        ?? r4 = new TouchDelegate(rect, view2) { // from class: X.0hy9
            public final View LIZ;

            @Override // android.view.TouchDelegate
            public final boolean onTouchEvent(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (this.LIZ.getVisibility() != 0) {
                    return false;
                }
                return super.onTouchEvent(event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(rect, view2);
                Intrinsics.checkNotNullParameter(rect, "bounds");
                Intrinsics.checkNotNullParameter(view2, "mDelegateView");
                this.LIZ = view2;
            }
        };
        Object parent = this.LIZ.getParent();
        if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
            TouchDelegate touchDelegate = view.getTouchDelegate();
            boolean z = touchDelegate instanceof C564270Lxu;
            if (!z || (c564270Lxu = (C564270Lxu) touchDelegate) == null) {
                c564270Lxu = new C564270Lxu(view);
            }
            if (!z) {
                if (touchDelegate != null && !c564270Lxu.LIZIZ.contains(touchDelegate)) {
                    c564270Lxu.LIZIZ.add(touchDelegate);
                }
                view.setTouchDelegate(c564270Lxu);
            }
            C1228660hy9 c1228660hy9 = this.LJFF;
            if (c1228660hy9 != null) {
                c564270Lxu.LIZIZ.remove(c1228660hy9);
            }
            if (!c564270Lxu.LIZIZ.contains(r4)) {
                c564270Lxu.LIZIZ.add(r4);
            }
            this.LJFF = r4;
        }
    }

    public C1228700hyD(View mTargetView) {
        Intrinsics.checkNotNullParameter(mTargetView, "mTargetView");
        this.LIZ = mTargetView;
        mTargetView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0hyE
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                this.a.LIZ();
            }
        });
    }
}
