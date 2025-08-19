package X;

import android.widget.TextView;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M60, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M60 {
    public static void LIZ(SheetAction sheetAction, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setText(textView.getResources().getString(sheetAction.labelId()));
    }
}
