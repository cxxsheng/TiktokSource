package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07GO, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07GO extends RecyclerView.ItemDecoration {
    public final Function0<Integer> a;
    public final boolean b;
    public final boolean c;
    public final float d;
    public final Paint e;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.b) {
            return;
        }
        int childCount = parent.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = parent.getChildAt(i);
            if (i == childCount - 1) {
                c.drawRect(new Rect(0, childAt.getBottom(), C826900WPd.LJIIIIZZ(), childAt.getBottom() + C826900WPd.LIZIZ(24.0f)), this.e);
            }
            if (this.c || i != 0) {
                c.drawRect(new Rect(0, childAt.getTop() - C826900WPd.LIZIZ(this.d), C826900WPd.LJIIIIZZ(), childAt.getTop()), this.e);
            }
        }
    }

    public C07GO(Function0<Integer> function0, boolean z, boolean z2, float f) {
        this.a = function0;
        this.b = z;
        this.c = z2;
        this.d = f;
        Paint paint = new Paint();
        this.e = paint;
        paint.setAntiAlias(true);
        paint.setColor(C826900WPd.LIZJ(R.color.transparent));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int childCount;
        Integer numInvoke;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        Function0<Integer> function0 = this.a;
        if (function0 != null && (numInvoke = function0.invoke()) != null) {
            childCount = numInvoke.intValue();
        } else {
            childCount = parent.getChildCount();
        }
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (childAdapterPosition == childCount - 1) {
            outRect.bottom = C826900WPd.LIZIZ(24.0f);
        } else {
            outRect.bottom = C826900WPd.LIZIZ(0.0f);
        }
        int iLIZIZ = 0;
        if (!this.c && childAdapterPosition == 0) {
            outRect.top = 0;
            return;
        }
        float f = this.d;
        if (f != 0.0f) {
            iLIZIZ = C826900WPd.LIZIZ(f);
        }
        outRect.top = iLIZIZ;
    }
}
