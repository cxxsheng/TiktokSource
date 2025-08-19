package X;

import android.widget.TextView;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03cn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C925403cn {
    public static final void LIZ(TextView textView, CharSequence charSequence) {
        int i;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (charSequence != null && ((String) charSequence).length() != 0) {
            i = 0;
        } else {
            i = 8;
        }
        UIUtils.setViewVisibility(textView, i);
        if (charSequence != null && ((String) charSequence).length() != 0) {
            textView.setText(charSequence);
        }
    }
}
