package X;

import android.text.Layout;

/* renamed from: X.0FPy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393950FPy {
    public static final int LIZ(Layout layout, int i, boolean z) {
        if (i <= 0) {
            return 0;
        }
        if (i >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        if (lineStart != i && lineEnd != i) {
            return lineForOffset;
        }
        if (lineStart == i) {
            if (z) {
                return lineForOffset - 1;
            }
            return lineForOffset;
        }
        if (z) {
            return lineForOffset;
        }
        return lineForOffset + 1;
    }
}
