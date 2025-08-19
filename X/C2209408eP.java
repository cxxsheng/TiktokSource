package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ReplacementSpan;
import android.util.TypedValue;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.08eP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2209408eP extends ReplacementSpan {
    public final Drawable a;
    public final Drawable b;
    public final int c;
    public final float d;
    public final TextView e;
    public int f;
    public final float g;
    public final float h;
    public final int i;
    public final int j;
    public final Lazy k;

    public C2209408eP(Drawable iconDrawable, Drawable bgDrawable, float f, ScrollMentionTextView scrollMentionTextView) {
        Intrinsics.checkNotNullParameter(iconDrawable, "iconDrawable");
        Intrinsics.checkNotNullParameter(bgDrawable, "bgDrawable");
        this.a = iconDrawable;
        this.b = bgDrawable;
        this.c = -1;
        this.d = f;
        this.e = scrollMentionTextView;
        this.g = TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        float f2 = 3;
        this.h = TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.i = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.j = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.k = FeedDescExternalKt.LIZLLL(new ALambdaS835S0100000_4(this, 249));
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        int iWidth = (int) (this.g + this.h + this.a.getBounds().width() + ((Paint) this.k.getValue()).measureText(charSequence, i, i2) + this.i);
        this.f = iWidth;
        return iWidth + this.j;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float f2;
        CharSequence charSequence2 = charSequence;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (this.e == null) {
            return;
        }
        paint.getFontMetricsInt();
        int i6 = C2173208Wp.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
        float f3 = 1.0f;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 == 3) {
                    f2 = 1.333f;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                f2 = 1.167f;
            }
            f3 = 1.0f * f2;
        }
        int i7 = (int) f3;
        canvas.save();
        int i8 = (int) f;
        this.b.setBounds(new Rect(i8, i3 + i7, this.f + i8, i5 - i7));
        this.b.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(this.g + f, (r8 + ((r7 - r8) / 2)) - (this.a.getBounds().bottom / 2.0f));
        this.a.draw(canvas);
        canvas.restore();
        Paint paint2 = (Paint) this.k.getValue();
        paint2.set(paint);
        paint2.setTextSize(this.d);
        paint2.setColor(this.c);
        paint2.setFakeBoldText(true);
        Paint.FontMetricsInt fontMetricsInt = paint2.getFontMetricsInt();
        float f4 = i4 - (((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2.0f) - ((i3 + i5) / 2.0f));
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        canvas.drawText(charSequence2, i, i2, f + this.g + this.h + this.a.getBounds().width(), f4, paint2);
    }
}
