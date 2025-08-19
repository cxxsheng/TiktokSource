package X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.1EfK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2291111EfK extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final /* synthetic */ ItemTouchHelper b;

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    public C2291111EfK(ItemTouchHelper itemTouchHelper) {
        this.b = itemTouchHelper;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        View viewLJII;
        RecyclerView.ViewHolder childViewHolder;
        if (this.a && (viewLJII = this.b.LJII(motionEvent)) != null && (childViewHolder = this.b.r.getChildViewHolder(viewLJII)) != null) {
            ItemTouchHelper itemTouchHelper = this.b;
            if (!itemTouchHelper.f5098m.hasDragFlag(itemTouchHelper.r, childViewHolder)) {
                return;
            }
            int pointerId = motionEvent.getPointerId(0);
            int i = this.b.l;
            if (pointerId == i) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i);
                float x = motionEvent.getX(iFindPointerIndex);
                float y = motionEvent.getY(iFindPointerIndex);
                ItemTouchHelper itemTouchHelper2 = this.b;
                itemTouchHelper2.d = x;
                itemTouchHelper2.e = y;
                itemTouchHelper2.i = 0.0f;
                itemTouchHelper2.h = 0.0f;
                if (itemTouchHelper2.f5098m.isLongPressDragEnabled()) {
                    this.b.LJIIL(2, childViewHolder);
                }
            }
        }
    }
}
