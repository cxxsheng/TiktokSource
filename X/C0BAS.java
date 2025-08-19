package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BAS, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BAS {
    public static final View LIZ(RecyclerView recyclerView, Class<? extends View> type) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (Intrinsics.areEqual(childAt.getClass(), type)) {
                return childAt;
            }
        }
        return null;
    }
}
