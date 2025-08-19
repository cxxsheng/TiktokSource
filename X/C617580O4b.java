package X;

import android.view.View;
import android.view.ViewParent;

/* renamed from: X.0O4b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617580O4b {
    /* JADX WARN: Multi-variable type inference failed */
    public static InterfaceC623140OPl LIZ(InterfaceC622950OOs interfaceC622950OOs) {
        ViewParent parent;
        View view;
        if ((interfaceC622950OOs instanceof View) && (view = (View) interfaceC622950OOs) != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        if (!(parent instanceof InterfaceC623140OPl)) {
            return null;
        }
        return (InterfaceC623140OPl) parent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZIZ(InterfaceC622950OOs interfaceC622950OOs) {
        View view;
        if ((interfaceC622950OOs instanceof View) && (view = (View) interfaceC622950OOs) != null && view.getParent() != null) {
            return true;
        }
        return false;
    }
}
