package X;

import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nuo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C613310Nuo {
    public static final boolean LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewParent parent = view.getParent();
        while (parent != null) {
            if (parent instanceof RecyclerView) {
                return false;
            }
            ViewParent parent2 = parent.getParent();
            if (Intrinsics.areEqual(parent, parent2)) {
                return true;
            }
            parent = parent2;
        }
        return true;
    }
}
