package X;

import android.text.DynamicLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.regex.Matcher;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XWQ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XWQ extends C0XWI {
    public final TextPaint LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public boolean LJ;
    public final String LJFF;

    @Override // X.C0XWI
    public final SpannableString LIZ(SpannableString spannableString) {
        int i;
        Matcher matcher;
        boolean zMatches;
        DynamicLayout dynamicLayout = new DynamicLayout(spannableString.toString(), this.LIZIZ, this.LIZJ, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        if (dynamicLayout.getLineCount() > this.LIZLLL) {
            int i2 = 1;
            this.LJ = true;
            TextPaint textPaint = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("...");
            sb.append(this.LJFF);
            float fMeasureText = textPaint.measureText(StringBuilderCache.release(sb)) + 0.0f + UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 17.0f);
            int lineStart = dynamicLayout.getLineStart(this.LIZLLL - 1);
            int lineStart2 = dynamicLayout.getLineStart(this.LIZLLL) - 1;
            float fMeasureText2 = this.LIZIZ.measureText(spannableString.subSequence(lineStart, lineStart2).toString());
            float f = (int) (this.LIZJ - fMeasureText);
            if (fMeasureText2 > f) {
                float f2 = fMeasureText2 - f;
                while (i2 < 15 && this.LIZIZ.measureText(spannableString.subSequence(lineStart2 - i2, lineStart2).toString()) <= f2) {
                    i2++;
                }
            } else {
                i2 = 0;
            }
            C0XWR c0xwr = C0XWR.LIZ;
            String string = spannableString.subSequence(lineStart2 - i2, lineStart2).toString();
            C0XWR.LIZ.getClass();
            if (TextUtils.isEmpty(string)) {
                i = 0;
            } else {
                Intrinsics.checkNotNull(string);
                char[] charArray = string.toCharArray();
                Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
                i = 0;
                for (char c : charArray) {
                    try {
                        matcher = C0XWR.LIZIZ.matcher(String.valueOf(c));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.pla151", "chcha7cn", "java/lang/Exception", ProfileManager.VERSION);
                        matcher = null;
                    }
                    if (matcher != null) {
                        zMatches = matcher.matches();
                    } else {
                        zMatches = false;
                    }
                    if (zMatches) {
                        i++;
                    }
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((Object) spannableString.subSequence(0, lineStart2 - ((i2 + i2) - i)));
            sb2.append("...");
            return new SpannableString(StringBuilderCache.release(sb2));
        }
        return spannableString;
    }

    public C0XWQ(TextPaint textPaint, int i, String str) {
        this.LIZLLL = 4;
        this.LIZIZ = textPaint;
        this.LIZJ = i;
        this.LJFF = str;
        this.LIZLLL = 2;
    }
}
