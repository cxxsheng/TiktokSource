package X;

import android.text.Spanned;
import android.text.TextUtils;
import android.widget.TextView;

/* renamed from: X.1EqL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2297941EqL {
    public static AbstractC2297431EpW[] LIZ(TextView textView) {
        CharSequence text = textView.getText();
        if (!TextUtils.isEmpty(text) && (text instanceof Spanned)) {
            return (AbstractC2297431EpW[]) ((Spanned) text).getSpans(0, text.length(), AbstractC2297431EpW.class);
        }
        return null;
    }
}
