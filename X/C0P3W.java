package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P3W, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P3W {
    public final Runnable LIZ;

    public final void LIZ() {
        this.LIZ.run();
    }

    public C0P3W(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.LIZ = runnable;
    }
}
