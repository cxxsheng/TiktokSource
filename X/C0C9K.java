package X;

import android.view.View;
import java.util.WeakHashMap;

/* renamed from: X.0C9K, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0C9K<PARAM_TYPE, SUB> {
    public final WeakHashMap<View, PARAM_TYPE> LIZ = new WeakHashMap<>();

    public final PARAM_TYPE LIZ(View view) {
        PARAM_TYPE param_type = this.LIZ.get(view);
        int i = 0;
        while (view.getId() != 16908290) {
            if (i > 30) {
                return null;
            }
            param_type = this.LIZ.get(view);
            if (param_type != null) {
                break;
            }
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                break;
            }
            view = (View) parent;
            i++;
        }
        return param_type;
    }
}
