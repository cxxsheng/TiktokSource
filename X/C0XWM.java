package X;

import android.text.DynamicLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0XWM, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XWM extends C0XWI {
    public final TextPaint LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public boolean LJ;
    public final boolean LJFF = true;
    public final String LJI;
    public final TextView LJII;

    @Override // X.C0XWI
    public final SpannableString LIZ(SpannableString spannableString) {
        if (!this.LJFF) {
            return spannableString;
        }
        DynamicLayout dynamicLayout = new DynamicLayout(spannableString.toString(), this.LIZIZ, this.LIZJ, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        if (dynamicLayout.getLineCount() > this.LIZLLL) {
            int i = 1;
            this.LJ = true;
            TextPaint textPaint = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("...");
            sb.append(this.LJI);
            float fMeasureText = textPaint.measureText(StringBuilderCache.release(sb)) + 45.0f + UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 0.0f);
            int lineStart = dynamicLayout.getLineStart(this.LIZLLL - 1);
            int lineStart2 = dynamicLayout.getLineStart(this.LIZLLL) - 1;
            float fMeasureText2 = this.LIZIZ.measureText(spannableString.subSequence(lineStart, lineStart2).toString());
            float f = (int) (this.LIZJ - fMeasureText);
            if (fMeasureText2 > f) {
                float f2 = fMeasureText2 - f;
                while (this.LIZIZ.measureText(spannableString.subSequence(lineStart2 - i, lineStart2).toString()) <= f2 && (i = i + 1) < 15) {
                }
            } else {
                i = 0;
            }
            new SpannableString("");
            TextView textView = this.LJII;
            if (textView != null) {
                if (LIZIZ(this.LIZJ, textView, C0XWN.LIZ(spannableString, lineStart2, i)) == LIZIZ(this.LIZJ, this.LJII, spannableString)) {
                    this.LJ = false;
                } else {
                    return C0XWN.LIZ(spannableString, lineStart2, i);
                }
            } else {
                return C0XWN.LIZ(spannableString, lineStart2, i);
            }
        }
        return spannableString;
    }

    public final int LIZIZ(int i, TextView textView, CharSequence charSequence) {
        TextView textView2 = new TextView(textView.getContext());
        textView2.setTextSize(0, textView.getTextSize());
        textView2.setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier());
        textView2.setTypeface(textView.getTypeface());
        textView2.setIncludeFontPadding(textView.getIncludeFontPadding());
        textView2.setText(charSequence);
        textView2.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), textView.getPaddingBottom());
        textView2.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        return textView2.getMeasuredHeight();
    }

    public C0XWM(TextPaint textPaint, int i, String str, int i2) {
        this.LIZLLL = 4;
        this.LIZIZ = textPaint;
        this.LIZJ = i;
        this.LJI = str;
        this.LIZLLL = i2;
    }

    public C0XWM(DmtTextView dmtTextView, TextPaint textPaint, int i, String str, int i2) {
        this.LIZLLL = 4;
        this.LIZIZ = textPaint;
        this.LIZJ = i;
        this.LJI = str;
        this.LIZLLL = i2;
        this.LJII = dmtTextView;
    }
}
