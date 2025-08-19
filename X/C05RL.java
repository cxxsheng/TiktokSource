package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;

/* renamed from: X.05RL, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05RL extends RecyclerView.ItemDecoration {
    public final boolean a;
    public final Paint b;
    public final int c;
    public final int e = -1;
    public final int d = 1;

    public C05RL(int i, int i2) {
        this.c = i2;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(i);
        paint.setStyle(Paint.Style.FILL);
        this.a = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        float f = 0.0f;
        Canvas canvas2 = canvas;
        if (this.d == 1) {
            int measuredWidth = recyclerView.getMeasuredWidth();
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i);
                int top = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() + ((ViewGroup.MarginLayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams()).topMargin;
                int i2 = top - this.c;
                if (this.a) {
                    canvas2.drawRect(f, i2, measuredWidth - f, top, this.b);
                } else {
                    float f2 = i2;
                    float f3 = top;
                    canvas2 = canvas2;
                    f = f;
                    canvas2.drawRect(f, f2, f, f3, this.b);
                    float f4 = measuredWidth;
                    canvas2.drawRect(f4 - f, f2, f4, f3, this.b);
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
                canvas2.drawRect(i4, 0 + 0.0f, left, measuredHeight - 0.0f, this.b);
            } else {
                float f5 = i4;
                float f6 = left;
                canvas2.drawRect(f5, 0.0f, f6, 0.0f, this.b);
                float f7 = measuredHeight;
                canvas2.drawRect(f5, f7 - 0.0f, f6, f7, this.b);
            }
        }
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
