package X;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.0XLg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851370XLg {
    public final C851320XLb LIZ;
    public final C0XML LIZIZ;
    public final Rect LIZJ;

    public C851370XLg(C0XMT c0xmt) {
        C851320XLb c851320XLb = new C851320XLb();
        this.LIZJ = new Rect();
        this.LIZIZ = c0xmt;
        this.LIZ = c851320XLb;
    }

    public final void LIZ(RecyclerView recyclerView, Canvas canvas, View view, Rect rect) {
        canvas.save();
        if (recyclerView.getLayoutManager().getClipToPadding()) {
            Rect rect2 = this.LIZJ;
            this.LIZ.getClass();
            C851320XLb.LIZ(rect2, view);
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
