package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NyG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615450NyG extends RecyclerView.ItemDecoration {
    public int a;
    public final Rect b = new Rect();
    public final Paint c;

    public C615450NyG() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.c = paint;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        AbstractC618120O6d abstractC618120O6d;
        AbstractC608380Nmr abstractC608380Nmr;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.onDraw(c, parent, state);
        if (this.a == 0) {
            this.a = parent.getPaddingLeft();
            parent.getPaddingRight();
        }
        int childCount = parent.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = parent.getChildAt(i);
            Object tag = childAt.getTag(R.id.g57);
            if ((tag instanceof AbstractC618120O6d) && (abstractC618120O6d = (AbstractC618120O6d) tag) != null) {
                Object tag2 = childAt.getTag(R.id.g58);
                if ((tag2 instanceof AbstractC608380Nmr) && (abstractC608380Nmr = (AbstractC608380Nmr) tag2) != null) {
                    parent.getDecoratedBoundsWithMargins(childAt, this.b);
                    this.b.left += C357840Dtj.LIZIZ(Float.valueOf(12.0f));
                    this.b.right -= C357840Dtj.LIZIZ(Float.valueOf(12.0f));
                    abstractC618120O6d.LIZ(c, this.b, this.c, abstractC608380Nmr);
                }
            }
        }
    }
}
