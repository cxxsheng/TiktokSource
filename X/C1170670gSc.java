package X;

import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gSc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170670gSc {
    public final Lazy<String> LIZ;

    public final String toString() {
        return this.LIZ.getValue();
    }

    public C1170670gSc(Lazy<String> lazy) {
        Intrinsics.checkNotNullParameter(lazy, "lazy");
        this.LIZ = lazy;
    }
}
