package X;

import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.0lZJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1367020lZJ implements RecyclerView.OnItemTouchListener {
    public final RecyclerView a;
    public final InterfaceC1367050lZM b;
    public boolean c;
    public boolean d;
    public final int e;
    public float f;

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
    }

    public C1367020lZJ(RecyclerView recyclerView, InterfaceC1367050lZM interfaceC1367050lZM) {
        this.a = recyclerView;
        this.b = interfaceC1367050lZM;
        this.e = ViewConfiguration.get(recyclerView.getContext()).getScaledTouchSlop();
        recyclerView.addOnItemTouchListener(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f = motionEvent.getY();
            this.d = true;
        }
        RecyclerView recyclerView2 = this.a;
        if (recyclerView2 != null && this.c && this.d && !recyclerView2.canScrollVertically(1) && this.f - motionEvent.getY() > this.e) {
            InterfaceC1367050lZM interfaceC1367050lZM = this.b;
            if (interfaceC1367050lZM != null) {
                interfaceC1367050lZM.loadMore();
            }
            this.c = false;
            this.d = false;
        }
        return false;
    }
}
