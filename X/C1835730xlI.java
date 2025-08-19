package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xlI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1835730xlI implements RecyclerView.OnItemTouchListener {
    public final InterfaceC1835720xlH a;
    public final GestureDetector b;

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
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(e, "e");
        this.b.onTouchEvent(e);
        return false;
    }

    public C1835730xlI(Context context, RecyclerView recycleView, C1835710xlG c1835710xlG) {
        Intrinsics.checkNotNullParameter(recycleView, "recycleView");
        this.a = c1835710xlG;
        this.b = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.0xlJ
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                InterfaceC1835720xlH interfaceC1835720xlH = this.a.a;
                if (interfaceC1835720xlH != null) {
                    interfaceC1835720xlH.LIZ(e);
                }
            }
        });
    }
}
