package X;

import android.view.View;
import kotlin.TypeCastException;

/* renamed from: X.0ieL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254820ieL {
    public static final View LIZ(View view) {
        if (view.getParent() != null && (view.getParent() instanceof View)) {
            Object parent = view.getParent();
            if (parent != null) {
                return (View) parent;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.view.View");
        }
        return null;
    }
}
