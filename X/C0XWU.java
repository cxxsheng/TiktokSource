package X;

import android.text.DynamicLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XWU, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XWU extends C0XWI {
    public final TextPaint LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public boolean LJ;
    public final boolean LJFF;
    public final String LJI;

    @Override // X.C0XWI
    public final SpannableString LIZ(SpannableString spannableString) {
        Intrinsics.checkNotNullParameter(spannableString, "spannableString");
        if (!this.LJFF) {
            return spannableString;
        }
        DynamicLayout dynamicLayout = new DynamicLayout(spannableString.toString(), this.LIZIZ, this.LIZJ, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        if (dynamicLayout.getLineCount() <= this.LIZLLL) {
            return spannableString;
        }
        int i = 1;
        this.LJ = true;
        TextPaint textPaint = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("...");
        sb.append(this.LJI);
        float fMeasureText = textPaint.measureText(StringBuilderCache.release(sb)) + 0.0f + UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 20.0f);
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
        int i2 = lineStart2 - i;
        String string = spannableString.subSequence(i2, lineStart2).toString();
        if (!TextUtils.isEmpty(string)) {
            char[] charArray = string.toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
            for (char c : charArray) {
                String strValueOf = String.valueOf(c);
                Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[一-龥]");
                Intrinsics.checkNotNull(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile);
                Matcher matcherLIZJ = C0IIE.LIZJ(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, strValueOf);
                if (matcherLIZJ != null) {
                    matcherLIZJ.matches();
                }
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append((Object) spannableString.subSequence(0, i2));
        sb2.append("...");
        return new SpannableString(StringBuilderCache.release(sb2));
    }

    public C0XWU(TextPaint textPaint, int i, String expandText, int i2) {
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        Intrinsics.checkNotNullParameter(expandText, "expandText");
        this.LIZLLL = 4;
        this.LIZIZ = textPaint;
        this.LIZJ = i;
        this.LJI = expandText;
        this.LJFF = true;
        this.LIZLLL = i2;
    }
}
