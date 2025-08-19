package androidx.core.text;

import X.C1468290oCe;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;

/* loaded from: classes25.dex */
public final class HtmlCompat {
    public static String toHtml(Spanned spanned, int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            return C1468290oCe.LIZJ(spanned, i);
        }
        return Html.toHtml(spanned);
    }

    public static Spanned fromHtml(String str, int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            return C1468290oCe.LIZ(str, i);
        }
        return Html.fromHtml(str);
    }

    public static Spanned fromHtml(String str, int i, Html.ImageGetter imageGetter, Html.TagHandler tagHandler) {
        if (Build.VERSION.SDK_INT >= 24) {
            return C1468290oCe.LIZIZ(str, i, imageGetter, tagHandler);
        }
        return Html.fromHtml(str, imageGetter, tagHandler);
    }
}
