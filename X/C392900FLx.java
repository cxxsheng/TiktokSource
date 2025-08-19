package X;

import android.R;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0FLx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392900FLx {
    @JvmStatic
    public static final void LIZ(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, SemanticsNode semanticsNode) {
        if (C0FLL.LIZ(semanticsNode)) {
            C0FLM c0flm = semanticsNode.LIZLLL;
            C0FLQ<C392750FLi<Function1<List<C391700FHh>, Boolean>>> c0flq = C392760FLj.LIZ;
            C392750FLi c392750FLi = (C392750FLi) SemanticsConfigurationKt.LIZ(c0flm, C392760FLj.LJFF);
            if (c392750FLi != null) {
                accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.accessibilityActionSetProgress, c392750FLi.LIZ));
            }
        }
    }
}
