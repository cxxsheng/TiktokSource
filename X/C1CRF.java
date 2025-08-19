package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.ReplacementSpan;
import android.view.ViewGroup;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;

/* renamed from: X.1CRF, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CRF extends ReplacementSpan {
    public C1CRH a;

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return 0;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        C1CRH c1crh = this.a;
        if (c1crh == null) {
            return;
        }
        int marginEnd = (int) f;
        C1CRG c1crg = (C1CRG) c1crh;
        CommonItemView commonItemView = c1crg.LIZ;
        if (commonItemView.r) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) commonItemView.j.getLayoutParams();
            int iDip2Px = (int) UIUtils.dip2Px(c1crg.LIZ.getContext(), 1.0f);
            Layout layout = c1crg.LIZ.c.getLayout();
            if (layout != null && layout.getLineCount() > 0) {
                marginEnd = (int) layout.getLineWidth(layout.getLineCount() - 1);
            }
            CommonItemView commonItemView2 = c1crg.LIZ;
            if (commonItemView2.x == 1) {
                i3 += (commonItemView2.c.getLineHeight() - c1crg.LIZ.j.getMeasuredHeight()) / 2;
                marginEnd = (int) (marginEnd + UIUtils.dip2Px(c1crg.LIZ.getContext(), 4.0f));
            }
            if (c1crg.LIZ.f.getVisibility() == 0) {
                marginEnd = marginEnd + ((ViewGroup.MarginLayoutParams) c1crg.LIZ.f.getLayoutParams()).getMarginEnd() + c1crg.LIZ.f.getMeasuredWidth();
            }
            if (marginLayoutParams != null) {
                int i6 = marginEnd + iDip2Px;
                marginLayoutParams.leftMargin = i6;
                marginLayoutParams.setMarginStart(i6);
                marginLayoutParams.topMargin = (int) (c1crg.LIZ.c.getY() + i3);
            }
            c1crg.LIZ.j.requestLayout();
        }
    }
}
