package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lYb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1366580lYb implements RecyclerView.OnItemTouchListener {
    public final Function2<Float, Float, Boolean> a;
    public final GestureDetector b;

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onTouchEvent(RecyclerView rv, MotionEvent e) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(e, "e");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1366580lYb(Context context, Function2<? super Float, ? super Float, Boolean> onScrolledIntercept) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onScrolledIntercept, "onScrolledIntercept");
        this.a = onScrolledIntercept;
        this.b = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.0lYc
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (this.a.a.invoke(Float.valueOf(f), Float.valueOf(f2)).booleanValue()) {
                    return true;
                }
                return false;
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(e, "e");
        return this.b.onTouchEvent(e);
    }
}
