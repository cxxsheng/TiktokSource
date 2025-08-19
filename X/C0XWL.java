package X;

import android.text.DynamicLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextPaint;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0XWL, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XWL extends C0XWI {
    public final TextPaint LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public boolean LJ;
    public final boolean LJFF = true;
    public final String LJI;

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
            return C0XWN.LIZ(spannableString, lineStart2, i);
        }
        return spannableString;
    }

    public C0XWL(TextPaint textPaint, int i, String str) {
        this.LIZLLL = 4;
        this.LIZIZ = textPaint;
        this.LIZJ = i;
        this.LJI = str;
        this.LIZLLL = 3;
    }
}
