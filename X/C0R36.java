package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R36, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R36 {
    public final String LIZ;

    public final int hashCode() {
        return super.hashCode();
    }

    public C0R36(String toast) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        this.LIZ = toast;
    }

    public final boolean equals(Object obj) {
        if (obj == null || super.hashCode() != obj.hashCode()) {
            return false;
        }
        return true;
    }
}
