package X;

import android.text.Selection;
import android.text.Spannable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hWE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1211350hWE {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Spannable text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int selectionStart = Selection.getSelectionStart(text);
        Object[] spans = text.getSpans(selectionStart, Selection.getSelectionEnd(text), InterfaceC1211360hWF.class);
        Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
        for (Object obj : spans) {
            if (text.getSpanEnd(obj) == selectionStart) {
                if (obj != null) {
                    Selection.setSelection(text, text.getSpanStart(obj), text.getSpanEnd(obj));
                    return;
                }
                return;
            }
        }
    }
}
