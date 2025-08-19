package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v6X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1733580v6X {
    public final View LIZ;
    public InterfaceC1733600v6Z LIZIZ;

    public C1733580v6X(View watchedView) {
        Intrinsics.checkNotNullParameter(watchedView, "watchedView");
        this.LIZ = watchedView;
    }

    public final void LIZ(int i) {
        this.LIZ.setVisibility(i);
        InterfaceC1733600v6Z interfaceC1733600v6Z = this.LIZIZ;
        if (interfaceC1733600v6Z != null) {
            Intrinsics.checkNotNull(interfaceC1733600v6Z);
            interfaceC1733600v6Z.LIZ(i);
        }
    }
}
