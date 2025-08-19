package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OPE, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OPE {
    public final Context LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public CharSequence LIZLLL;
    public int LJ;
    public List<? extends View> LJFF;
    public int LJI;
    public float LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public StaticLayout LJIIJ;
    public SpannableStringBuilder LJIIJJI;
    public boolean LJIIL;
    public final TextPaint LJIILIIL;

    public final StaticLayout LIZ() {
        String string;
        boolean z = this.LJIIL;
        if (!z) {
            return this.LJIIJ;
        }
        SpannableStringBuilder spannableStringBuilder = this.LJIIJJI;
        if (spannableStringBuilder == null || !(!z)) {
            TextPaint textPaint = this.LJIILIIL;
            textPaint.setTypeface(C1879040yt9.LIZ(this.LJIIIIZZ, textPaint));
            this.LJIILIIL.setColor(this.LJIIIZ);
            spannableStringBuilder = new SpannableStringBuilder();
            List<? extends View> list = this.LJFF;
            if (list != null) {
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    final View view = (View) obj;
                    if (view != null) {
                        if (i > 0) {
                            spannableStringBuilder.append((CharSequence) " ");
                            spannableStringBuilder.setSpan(new C837600Wmh(this.LIZIZ), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 17);
                        }
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.setSpan(new ReplacementSpan(view) { // from class: X.04BK
                            public final View a;
                            public int b;
                            public int c;

                            {
                                Intrinsics.checkNotNullParameter(view, "view");
                                this.a = view;
                                if (view.getLayoutParams() == null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-2, -2));
                                }
                            }

                            @Override // android.text.style.ReplacementSpan
                            public final int getSize(Paint paint, CharSequence charSequence, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
                                Intrinsics.checkNotNullParameter(paint, "paint");
                                this.a.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                                this.b = this.a.getMeasuredWidth();
                                int measuredHeight = this.a.getMeasuredHeight();
                                this.c = measuredHeight;
                                if (fontMetricsInt != null) {
                                    int i5 = -measuredHeight;
                                    fontMetricsInt.ascent = i5;
                                    fontMetricsInt.descent = 0;
                                    fontMetricsInt.top = i5;
                                    fontMetricsInt.bottom = 0;
                                }
                                return this.b;
                            }

                            @Override // android.text.style.ReplacementSpan
                            public final void draw(Canvas canvas, CharSequence charSequence, int i3, int i4, float f, int i5, int i6, int i7, Paint paint) {
                                Intrinsics.checkNotNullParameter(canvas, "canvas");
                                Intrinsics.checkNotNullParameter(paint, "paint");
                                canvas.save();
                                Paint.FontMetrics fontMetrics = paint.getFontMetrics();
                                canvas.translate(f, (i6 + ((fontMetrics.ascent + fontMetrics.descent) / 2)) - (this.c / 2));
                                this.a.layout(0, 0, this.b, this.c);
                                this.a.draw(canvas);
                                canvas.restore();
                            }
                        }, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 17);
                    }
                    i = i2;
                }
            }
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new C837600Wmh(this.LIZJ), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 17);
            CharSequence charSequence = this.LIZLLL;
            if (charSequence == null || (string = charSequence.toString()) == null) {
                string = "";
            }
            spannableStringBuilder.append((CharSequence) string);
            this.LJIIJJI = spannableStringBuilder;
        }
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(spannableStringBuilder, 0, spannableStringBuilder.length(), this.LJIILIIL, this.LJI).setAlignment(Layout.Alignment.ALIGN_NORMAL).setMaxLines(this.LJ).setLineSpacing(this.LJII, 1.0f).setEllipsize(TextUtils.TruncateAt.END).build();
        Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "build(...)");
        this.LJIIJ = staticLayoutBuild;
        this.LJIIL = false;
        return staticLayoutBuild;
    }

    public C0OPE(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = UtilityKotlinExtentionsKt.LIZJ(4);
        this.LIZJ = UtilityKotlinExtentionsKt.LIZJ(4);
        this.LJ = 2;
        this.LJII = UtilityKotlinExtentionsKt.LIZIZ(2);
        this.LJIIIIZZ = LivePhotoEditExperiments.DEFAULT;
        this.LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060a71);
        this.LJIIL = true;
        TextPaint textPaint = new TextPaint(1);
        textPaint.setColor(ViewCompat.MEASURED_STATE_MASK);
        textPaint.setTextSize(UtilityKotlinExtentionsKt.LIZIZ(14));
        textPaint.setTypeface(C1879040yt9.LIZ(LivePhotoEditExperiments.DEFAULT, textPaint));
        this.LJIILIIL = textPaint;
    }
}
