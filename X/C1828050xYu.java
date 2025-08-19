package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xYu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1828050xYu {
    public final View LIZ;
    public InterfaceC1828080xYx LIZIZ;

    public C1828050xYu(View watchedView) {
        Intrinsics.checkNotNullParameter(watchedView, "watchedView");
        this.LIZ = watchedView;
    }

    public final void LIZ(int i) {
        this.LIZ.setVisibility(i);
        InterfaceC1828080xYx interfaceC1828080xYx = this.LIZIZ;
        if (interfaceC1828080xYx != null) {
            Intrinsics.checkNotNull(interfaceC1828080xYx);
            interfaceC1828080xYx.LIZ(i);
        }
    }
}
