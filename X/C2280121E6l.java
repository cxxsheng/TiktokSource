package X;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E6l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2280121E6l {
    public static final C2280111E6k LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof C2280111E6k) {
            return (C2280111E6k) layoutParams;
        }
        return null;
    }
}
