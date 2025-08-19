package X;

import android.view.View;
import com.bytedance.android.shopping.store.home.view.TopSheetLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E3V, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E3V {
    public final View LIZ;

    public C0E3V(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
    }

    public static TopSheetLayout LIZ(View view) {
        View view2 = null;
        if (view == null) {
            return null;
        }
        if (view instanceof TopSheetLayout) {
            return (TopSheetLayout) view;
        }
        Object parent = view.getParent();
        if (parent instanceof View) {
            view2 = (View) parent;
        }
        return LIZ(view2);
    }
}
