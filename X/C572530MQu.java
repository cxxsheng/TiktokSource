package X;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.0MQu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C572530MQu {
    public final C572460MQn LIZ;
    public final InterfaceC572560MQx LIZIZ;
    public final Rect LIZJ;

    public C572530MQu(C0MR0 c0mr0) {
        C572460MQn c572460MQn = new C572460MQn();
        this.LIZJ = new Rect();
        this.LIZIZ = c0mr0;
        this.LIZ = c572460MQn;
    }

    public final void LIZ(RecyclerView recyclerView, Canvas canvas, View view, Rect rect) {
        canvas.save();
        if (recyclerView.getLayoutManager().getClipToPadding()) {
            Rect rect2 = this.LIZJ;
            this.LIZ.getClass();
            C572460MQn.LIZ(rect2, view);
            if (this.LIZIZ.LIZIZ(recyclerView) == 1) {
                rect2.set(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), (recyclerView.getWidth() - recyclerView.getPaddingRight()) - rect2.right, recyclerView.getHeight() - recyclerView.getPaddingBottom());
            } else {
                rect2.set(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getWidth() - recyclerView.getPaddingRight(), (recyclerView.getHeight() - recyclerView.getPaddingBottom()) - rect2.bottom);
            }
            canvas.clipRect(this.LIZJ);
        }
        canvas.translate(rect.left, rect.top);
        view.draw(canvas);
        canvas.restore();
    }
}
