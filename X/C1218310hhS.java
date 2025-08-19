package X;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannedString;
import android.view.View;
import android.widget.TextView;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hhS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1218310hhS {
    @JvmStatic
    public static final boolean LIZ(View view) {
        CharSequence text;
        Spannable spannable;
        CharSequence text2;
        SpannableString spannableString;
        TextView textView;
        SpannedString spannedString;
        TextView textView2;
        TextView textView3;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean z = view instanceof TextView;
        CharSequence text3 = null;
        if (z && (textView3 = (TextView) view) != null) {
            text = textView3.getText();
        } else {
            text = null;
        }
        if (text instanceof Spannable) {
            spannable = (Spannable) text;
        } else {
            spannable = null;
        }
        if (spannable != null) {
            TextView textView4 = (TextView) view;
            Object[] spans = spannable.getSpans(textView4.getSelectionStart(), textView4.getSelectionEnd(), C1218330hhU.class);
            Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
            for (C1218330hhU c1218330hhU : (C1218330hhU[]) spans) {
                c1218330hhU.getClass();
                InterfaceC1218320hhT interfaceC1218320hhT = c1218330hhU.b;
                if (interfaceC1218320hhT != null && interfaceC1218320hhT.LIZ(view, c1218330hhU)) {
                    return true;
                }
            }
        }
        if (z && (textView2 = (TextView) view) != null) {
            text2 = textView2.getText();
        } else {
            text2 = null;
        }
        if ((text2 instanceof SpannedString) && (spannedString = (SpannedString) text2) != null) {
            TextView textView5 = (TextView) view;
            Object[] spans2 = spannedString.getSpans(textView5.getSelectionStart(), textView5.getSelectionEnd(), C1218330hhU.class);
            Intrinsics.checkNotNullExpressionValue(spans2, "getSpans(...)");
            for (C1218330hhU c1218330hhU2 : (C1218330hhU[]) spans2) {
                c1218330hhU2.getClass();
                InterfaceC1218320hhT interfaceC1218320hhT2 = c1218330hhU2.b;
                if (interfaceC1218320hhT2 != null && interfaceC1218320hhT2.LIZ(view, c1218330hhU2)) {
                    return true;
                }
            }
        }
        if (z && (textView = (TextView) view) != null) {
            text3 = textView.getText();
        }
        if ((text3 instanceof SpannableString) && (spannableString = (SpannableString) text3) != null) {
            TextView textView6 = (TextView) view;
            Object[] spans3 = spannableString.getSpans(textView6.getSelectionStart(), textView6.getSelectionEnd(), C1218330hhU.class);
            Intrinsics.checkNotNullExpressionValue(spans3, "getSpans(...)");
            for (C1218330hhU c1218330hhU3 : (C1218330hhU[]) spans3) {
                c1218330hhU3.getClass();
                InterfaceC1218320hhT interfaceC1218320hhT3 = c1218330hhU3.b;
                if (interfaceC1218320hhT3 != null && interfaceC1218320hhT3.LIZ(view, c1218330hhU3)) {
                    return true;
                }
            }
        }
        return false;
    }
}
