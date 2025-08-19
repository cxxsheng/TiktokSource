package X;

import android.R;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0FLw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392890FLw {
    @JvmStatic
    public static final void LIZ(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, SemanticsNode semanticsNode) {
        if (C0FLL.LIZ(semanticsNode)) {
            C0FLM c0flm = semanticsNode.LIZLLL;
            C0FLQ<C392750FLi<Function1<List<C391700FHh>, Boolean>>> c0flq = C392760FLj.LIZ;
            C392750FLi c392750FLi = (C392750FLi) SemanticsConfigurationKt.LIZ(c0flm, C392760FLj.LJIJJ);
            if (c392750FLi != null) {
                accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.accessibilityActionPageUp, c392750FLi.LIZ));
            }
            C392750FLi c392750FLi2 = (C392750FLi) SemanticsConfigurationKt.LIZ(semanticsNode.LIZLLL, C392760FLj.LJIL);
            if (c392750FLi2 != null) {
                accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.accessibilityActionPageDown, c392750FLi2.LIZ));
            }
            C392750FLi c392750FLi3 = (C392750FLi) SemanticsConfigurationKt.LIZ(semanticsNode.LIZLLL, C392760FLj.LJIJJLI);
            if (c392750FLi3 != null) {
                accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.accessibilityActionPageLeft, c392750FLi3.LIZ));
            }
            C392750FLi c392750FLi4 = (C392750FLi) SemanticsConfigurationKt.LIZ(semanticsNode.LIZLLL, C392760FLj.LJJ);
            if (c392750FLi4 != null) {
                accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.accessibilityActionPageRight, c392750FLi4.LIZ));
            }
        }
    }
}
