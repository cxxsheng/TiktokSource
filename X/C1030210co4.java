package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0co4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030210co4 {
    public final boolean LIZ;
    public final long LIZIZ;

    public C1030210co4() {
        this(0L, false, 15);
    }

    public C1030210co4(long j, boolean z, int i) {
        String actionType;
        z = (i & 2) != 0 ? false : z;
        j = (i & 4) != 0 ? 0L : j;
        if ((i & 8) != 0) {
            actionType = "";
        } else {
            actionType = null;
        }
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
