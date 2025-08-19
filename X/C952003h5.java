package X;

import android.content.Context;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03h5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C952003h5 {
    public static final void LIZ(DmtTextView dmtTextView, Context context, long j) {
        Intrinsics.checkNotNullParameter(dmtTextView, "<this>");
        if (context != null && j >= 0) {
            dmtTextView.setText(C951903h4.LIZ(j, context));
            dmtTextView.setVisibility(0);
        } else {
            dmtTextView.setVisibility(8);
        }
    }
}
