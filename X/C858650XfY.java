package X;

import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.0XfY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C858650XfY implements RecyclerView.OnItemTouchListener {
    public final RecyclerView a;
    public final InterfaceC1512505pI b;
    public boolean c;
    public boolean d;
    public final int e;
    public float f;
    public float g;
    public final boolean h = false;

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
    }

    public C858650XfY(RecyclerView recyclerView, InterfaceC1512505pI interfaceC1512505pI) {
        this.a = recyclerView;
        this.b = interfaceC1512505pI;
        this.e = ViewConfiguration.get(recyclerView.getContext()).getScaledTouchSlop();
        recyclerView.addOnItemTouchListener(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f = motionEvent.getX();
            this.g = motionEvent.getY();
            this.d = true;
        }
        RecyclerView recyclerView2 = this.a;
        if (recyclerView2 != null && this.c && this.d && (!this.h ? !(recyclerView2.canScrollVertically(1) || this.g - motionEvent.getY() <= this.e) : !(recyclerView2.canScrollHorizontally(1) || this.f - motionEvent.getX() <= this.e))) {
            InterfaceC1512505pI interfaceC1512505pI = this.b;
            if (interfaceC1512505pI instanceof InterfaceC1334200kiN) {
                ((InterfaceC1334200kiN) interfaceC1512505pI).loadMore(0);
            } else if (interfaceC1512505pI != null) {
                interfaceC1512505pI.loadMore();
            }
            this.c = false;
            this.d = false;
        }
        return false;
    }
}
