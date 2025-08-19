package X;

import android.view.View;
import android.widget.ListView;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.0Yb8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881390Yb8 {
    public static View LIZ(View view) {
        View view2;
        if (view == null) {
            return null;
        }
        C881360Yb5 c881360Yb5 = new C881360Yb5(50);
        while (c881360Yb5.LIZ()) {
            Object parent = view.getParent();
            if ((parent instanceof View) && (view2 = (View) parent) != null) {
                if (view2 instanceof RecyclerView) {
                    return view;
                }
                if (view2 instanceof ListView) {
                    return view;
                }
                if (view2 instanceof InterfaceC881400Yb9) {
                    return view;
                }
                view = view2;
            } else {
                return view;
            }
        }
        return null;
    }
}
