package X;

import android.view.View;
import android.view.WindowId;

/* renamed from: X.1CHb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2231921CHb implements InterfaceC2231931CHc {
    public final WindowId LIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public C2231921CHb(View view) {
        this.LIZ = view.getWindowId();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C2231921CHb) && ((C2231921CHb) obj).LIZ.equals(this.LIZ)) {
            return true;
        }
        return false;
    }
}
