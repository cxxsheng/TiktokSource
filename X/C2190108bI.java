package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.widget.TextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08bI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2190108bI {
    public static final void LIZ(DmtTextView dmtTextView) {
        Intrinsics.checkNotNullParameter(dmtTextView, "<this>");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(UiExtKt.LJIILJJIL(R.string.__res_0x7f118806));
        spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
        final Context context = dmtTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final int iDp2px = UnitUtils.dp2px(4);
        spannableStringBuilder.setSpan(new ImageSpan(context, iDp2px) { // from class: X.08bD
            public final int a;
            public WeakReference<Drawable> b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, R.drawable.__res_0x7f085d2d, 2);
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = iDp2px;
            }

            @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
            public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
                Intrinsics.checkNotNullParameter(paint, "paint");
                return super.getSize(paint, charSequence, i, i2, fontMetricsInt) + this.a;
            }

            @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
            public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                Drawable drawable;
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                Intrinsics.checkNotNullParameter(paint, "paint");
                WeakReference<Drawable> weakReference = this.b;
                if (weakReference == null || (drawable = weakReference.get()) == null) {
                    drawable = getDrawable();
                    Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
                }
                if (this.b == null) {
                    this.b = new WeakReference<>(drawable);
                }
                canvas.save();
                int iHeight = i5 - drawable.getBounds().bottom;
                int i6 = ((ImageSpan) this).mVerticalAlignment;
                if (i6 == 1) {
                    iHeight -= paint.getFontMetricsInt().descent;
                } else if (i6 == 2) {
                    iHeight = (i3 + ((i5 - i3) / 2)) - (drawable.getBounds().height() / 2);
                }
                canvas.translate(f, iHeight);
                drawable.draw(canvas);
                canvas.restore();
            }
        }, 0, 1, 33);
        dmtTextView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
    }
}
