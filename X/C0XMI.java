package X;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;

/* renamed from: X.0XMI, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XMI extends RecyclerView.ItemDecoration {
    public final C0XMP a;
    public final SparseArray<Rect> b;
    public final C0XMK c;
    public final C0XML d;
    public final C0XMH e;
    public final C851370XLg f;
    public final C851320XLb g;
    public final Rect h;

    public final int LIZLLL(int i, int i2) {
        for (int i3 = 0; i3 < this.b.size(); i3++) {
            SparseArray<Rect> sparseArray = this.b;
            if (sparseArray.get(sparseArray.keyAt(i3)).contains(i, i2)) {
                return this.b.keyAt(i3);
            }
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        boolean zLJ;
        super.onDrawOver(canvas, recyclerView, state);
        int childCount = recyclerView.getChildCount();
        if (childCount > 0 && this.a.getItemCount() > 0) {
            int i = 0;
            do {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i);
                int childAdapterPosition = recyclerView.getChildAdapterPosition(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                if (childAdapterPosition != -1 && ((zLJ = this.e.LJ(this.d.LIZIZ(recyclerView), childAdapterPosition, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) || this.e.LIZLLL(childAdapterPosition, this.d.LIZ(recyclerView)))) {
                    View viewLIZ = this.c.LIZ(recyclerView, childAdapterPosition);
                    Rect rect = this.b.get(childAdapterPosition);
                    if (rect == null) {
                        rect = new Rect();
                        this.b.put(childAdapterPosition, rect);
                    }
                    this.e.LJFF(rect, recyclerView, viewLIZ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, zLJ);
                    this.f.LIZ(recyclerView, canvas, viewLIZ, rect);
                }
                i++;
            } while (i < childCount);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        super.getItemOffsets(rect, view, recyclerView, state);
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition != -1 && this.e.LIZLLL(childAdapterPosition, this.d.LIZ(recyclerView))) {
            View viewLIZ = this.c.LIZ(recyclerView, childAdapterPosition);
            int iLIZIZ = this.d.LIZIZ(recyclerView);
            C851320XLb c851320XLb = this.g;
            Rect rect2 = this.h;
            c851320XLb.getClass();
            C851320XLb.LIZ(rect2, viewLIZ);
            if (iLIZIZ == 1) {
                int height = viewLIZ.getHeight();
                Rect rect3 = this.h;
                rect.top = height + rect3.top + rect3.bottom;
            } else {
                int width = viewLIZ.getWidth();
                Rect rect4 = this.h;
                rect.left = width + rect4.left + rect4.right;
            }
        }
    }

    public C0XMI(C0XMP c0xmp, C0XMT c0xmt, C851320XLb c851320XLb, C851370XLg c851370XLg, C0XMK c0xmk) {
        C0XMH c0xmh = new C0XMH(c0xmp, c0xmk, c0xmt, c851320XLb);
        this.b = new SparseArray<>();
        this.h = new Rect();
        this.a = c0xmp;
        this.c = c0xmk;
        this.d = c0xmt;
        this.f = c851370XLg;
        this.g = c851320XLb;
        this.e = c0xmh;
    }
}
