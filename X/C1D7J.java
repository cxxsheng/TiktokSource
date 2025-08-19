package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D7J, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D7J {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public C1D7J(int i, int i2, String errMsg, boolean z, int i3) {
        i = (i3 & 2) != 0 ? 0 : i;
        errMsg = (i3 & 4) != 0 ? "" : errMsg;
        i2 = (i3 & 8) != 0 ? 1 : i2;
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
