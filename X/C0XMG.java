package X;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XMG, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XMG extends RecyclerView.ItemDecoration {
    public final C0XMP<?> a;
    public final C851370XLg b;
    public final C0XML c;
    public final C851320XLb d;
    public final C0XMK e;
    public final C0XMH f;
    public final SparseArray<Rect> g;
    public final Rect h;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas canvas, RecyclerView parent, RecyclerView.State state) {
        boolean zLJ;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.onDrawOver(canvas, parent, state);
        int childCount = parent.getChildCount();
        if (childCount > 0 && this.a.getItemCount() > 0) {
            int i = 0;
            do {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i);
                int childAdapterPosition = parent.getChildAdapterPosition(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                if (childAdapterPosition != -1 && ((zLJ = this.f.LJ(this.c.LIZIZ(parent), childAdapterPosition, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) || this.f.LIZLLL(childAdapterPosition, this.c.LIZ(parent)))) {
                    View viewLIZ = this.e.LIZ(parent, childAdapterPosition);
                    Rect rect = this.g.get(childAdapterPosition);
                    if (rect == null) {
                        rect = new Rect();
                        this.g.put(childAdapterPosition, rect);
                    }
                    this.f.LJFF(rect, parent, viewLIZ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, zLJ);
                    this.b.LIZ(parent, canvas, viewLIZ, rect);
                }
                i++;
            } while (i < childCount);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (childAdapterPosition != -1 && this.f.LIZLLL(childAdapterPosition, this.c.LIZ(parent))) {
            View viewLIZ = this.e.LIZ(parent, childAdapterPosition);
            Intrinsics.checkNotNullExpressionValue(viewLIZ, "getHeader(...)");
            int iLIZIZ = this.c.LIZIZ(parent);
            C851320XLb c851320XLb = this.d;
            Rect rect = this.h;
            c851320XLb.getClass();
            C851320XLb.LIZ(rect, viewLIZ);
            if (iLIZIZ == 1) {
                int height = viewLIZ.getHeight();
                Rect rect2 = this.h;
                outRect.top = height + rect2.top + rect2.bottom;
            } else {
                int width = viewLIZ.getWidth();
                Rect rect3 = this.h;
                outRect.left = width + rect3.left + rect3.right;
            }
        }
    }

    public C0XMG(C0XMP adapter, C0XMT orientationProvider, C851320XLb dimensionCalculator, C851370XLg headerRenderer, C0XMQ headerProvider) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(orientationProvider, "orientationProvider");
        Intrinsics.checkNotNullParameter(dimensionCalculator, "dimensionCalculator");
        Intrinsics.checkNotNullParameter(headerRenderer, "headerRenderer");
        Intrinsics.checkNotNullParameter(headerProvider, "headerProvider");
        C0XMH c0xmh = new C0XMH(adapter, headerProvider, orientationProvider, dimensionCalculator);
        this.a = adapter;
        this.b = headerRenderer;
        this.c = orientationProvider;
        this.d = dimensionCalculator;
        this.e = headerProvider;
        this.f = c0xmh;
        this.g = new SparseArray<>();
        this.h = new Rect();
    }
}
