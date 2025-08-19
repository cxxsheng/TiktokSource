package X;

import android.text.TextPaint;
import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.05ZC, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05ZC {
    public static final /* synthetic */ int LIZ = 0;

    public static CharSequence LIZ(TextView textView, CharSequence charSequence) {
        if (textView == null || charSequence == null) {
            return "";
        }
        float width = (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight();
        if (textView.getPaint().measureText(charSequence.toString()) < width) {
            return charSequence;
        }
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default(charSequence, "\"", 0, false, 6, (Object) null);
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default(charSequence, "\"", 0, false, 6, (Object) null);
        if (iIndexOf$default != -1 && iLastIndexOf$default != -1 && iIndexOf$default < iLastIndexOf$default) {
            int i = iIndexOf$default + 1;
            String string = charSequence.subSequence(i, iLastIndexOf$default).toString();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(charSequence.subSequence(0, i).toString());
            sb.append(charSequence.subSequence(iLastIndexOf$default, charSequence.length()).toString());
            String strRelease = StringBuilderCache.release(sb);
            float fMeasureText = width - textView.getPaint().measureText(strRelease);
            if (fMeasureText <= 0.0f) {
                return strRelease;
            }
            TextPaint paint = textView.getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
            int length = string.length();
            while (length > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                String strSubstring = string.substring(0, length);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb2.append(strSubstring);
                sb2.append("...");
                if (paint.measureText(StringBuilderCache.release(sb2)) <= fMeasureText) {
                    break;
                }
                length--;
            }
            if (string.length() > length && length > 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                String strSubstring2 = string.substring(0, length);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                sb3.append(strSubstring2);
                sb3.append("...");
                String strRelease2 = StringBuilderCache.release(sb3);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(charSequence.subSequence(0, i).toString());
                sb4.append(strRelease2);
                sb4.append(charSequence.subSequence(iLastIndexOf$default, charSequence.length()).toString());
                return StringBuilderCache.release(sb4);
            }
        }
        return charSequence;
    }
}
