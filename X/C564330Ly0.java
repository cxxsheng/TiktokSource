package X;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ly0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C564330Ly0 implements RecyclerView.OnItemTouchListener {
    public float a;
    public float b;
    public float c;
    public float d;

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onTouchEvent(RecyclerView rv, MotionEvent e) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
        boolean z;
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(e, "e");
        if (e.getAction() == 0) {
            this.a = e.getX();
            this.c = e.getY();
        }
        if (e.getAction() == 1) {
            this.b = e.getX();
            this.d = e.getY();
            float fAbs = Math.abs(this.a - this.b);
            float fAbs2 = Math.abs(this.c - this.d);
            if (fAbs / fAbs2 < 0.5d) {
                z = true;
            } else {
                z = false;
            }
            if (this.d > this.c && z && fAbs2 > 50.0f) {
                return true;
            }
        }
        return false;
    }
}
