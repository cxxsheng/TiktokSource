package X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0XMN, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XMN implements RecyclerView.OnItemTouchListener {
    public final GestureDetector a;
    public final RecyclerView b;
    public final C0XMI c;
    public C0XMO d;

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
    }

    public C0XMN(RecyclerView recyclerView, C0XMI c0xmi) {
        this.a = new GestureDetector(recyclerView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.0XMM
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent motionEvent) {
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent motionEvent) {
                int iLIZLLL = this.a.c.LIZLLL((int) motionEvent.getX(), (int) motionEvent.getY());
                if (iLIZLLL == -1) {
                    return false;
                }
                C0XMN c0xmn = this.a;
                C0XMI c0xmi2 = c0xmn.c;
                View viewLIZ = c0xmi2.c.LIZ(c0xmn.b, iLIZLLL);
                C0XMN c0xmn2 = this.a;
                if (c0xmn2.b.getAdapter() instanceof C0XMP) {
                    ((C0XMP) c0xmn2.b.getAdapter()).LJIIJJI(iLIZLLL);
                    this.a.d.getClass();
                    this.a.b.playSoundEffect(0);
                    viewLIZ.onTouchEvent(motionEvent);
                    return true;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("A RecyclerView with ");
                sb.append(C0XMN.class.getSimpleName());
                sb.append(" requires a ");
                sb.append(C0XMP.class.getSimpleName());
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        });
        this.b = recyclerView;
        this.c = c0xmi;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.d == null) {
            return false;
        }
        if (this.a.onTouchEvent(motionEvent)) {
            return true;
        }
        if (motionEvent.getAction() != 0 || this.c.LIZLLL((int) motionEvent.getX(), (int) motionEvent.getY()) == -1) {
            return false;
        }
        return true;
    }
}
