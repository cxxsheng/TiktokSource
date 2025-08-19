package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;

/* renamed from: X.05RM, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05RM extends RecyclerView.ItemDecoration {
    public final boolean a;
    public final Paint b;
    public final int c;
    public final int d;
    public final int e;
    public final float f;
    public final float g;

    public C05RM(int i, int i2, int i3) {
        this(0.0f, i, i2, i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        if (this.d == 1) {
            int measuredWidth = recyclerView.getMeasuredWidth();
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i);
                int top = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() + ((ViewGroup.MarginLayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams()).topMargin;
                int i2 = top - this.c;
                if (this.a) {
                    canvas.drawRect(this.f + 0.0f, i2, measuredWidth - this.g, top, this.b);
                } else {
                    float f = i2;
                    float f2 = top;
                    canvas.drawRect(0.0f, f, this.f, f2, this.b);
                    float f3 = measuredWidth;
                    canvas.drawRect(f3 - this.g, f, f3, f2, this.b);
                }
            }
            return;
        }
        int measuredHeight = recyclerView.getMeasuredHeight();
        int childCount2 = recyclerView.getChildCount();
        for (int i3 = 0; i3 < childCount2; i3++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i3);
            int left = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLeft() + ((ViewGroup.MarginLayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams()).leftMargin;
            int i4 = left - this.c;
            if (this.a) {
                canvas.drawRect(i4, 0 + this.f, left, measuredHeight - this.g, this.b);
            } else {
                float f4 = i4;
                float f5 = this.f;
                float f6 = left;
                canvas.drawRect(f4, f5 + 0.0f, f6, f5, this.b);
                float f7 = measuredHeight;
                canvas.drawRect(f4, f7 - this.g, f6, f7, this.b);
            }
        }
    }

    public C05RM(float f, int i, int i2, int i3) {
        this.e = -1;
        this.c = i2;
        this.d = i3;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(i);
        paint.setStyle(Paint.Style.FILL);
        this.f = f;
        this.g = 0.0f;
        this.a = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int i;
        int i2;
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (this.d == 1) {
            if (childAdapterPosition == this.e) {
                i2 = 0;
            } else {
                i2 = this.c;
            }
            rect.set(0, 0, 0, i2);
            return;
        }
        if (childAdapterPosition == this.e) {
            i = 0;
        } else {
            i = this.c;
        }
        rect.set(0, 0, i, 0);
    }
}
