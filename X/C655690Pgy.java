package X;

import Y.ASListenerS8S0100000_15;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.0Pgy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C655690Pgy {
    public InterfaceC655430PgY LIZ;
    public RecyclerView LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:27:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(boolean r13) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C655690Pgy.LIZ(boolean):void");
    }

    public final void LIZIZ(RecyclerView recyclerView, InterfaceC655430PgY interfaceC655430PgY) {
        this.LIZ = interfaceC655430PgY;
        this.LIZIZ = recyclerView;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new ASListenerS8S0100000_15(this, 3));
        }
    }
}
