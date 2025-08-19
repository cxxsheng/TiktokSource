package X;

import android.view.View;

/* renamed from: X.0xdQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1830850xdQ {
    public static boolean LIZ;
    public static final ViewOnLayoutChangeListenerC1830860xdR LIZIZ = new View.OnLayoutChangeListener() { // from class: X.0xdR
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (view != null) {
                view.removeOnLayoutChangeListener(this);
            }
            C1830850xdQ.LIZ = false;
        }
    };
}
