package X;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;

/* renamed from: X.08Zk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2180508Zk extends CenterImageSpan {
    public final int d;

    public C2180508Zk(Drawable drawable, int i) {
        super(drawable, (Integer) 1);
        this.d = i;
    }

    @Override // com.bytedance.ies.dmt.ui.common.CenterImageSpan, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return super.getSize(paint, charSequence, i, i2, fontMetricsInt) + this.d;
    }
}
