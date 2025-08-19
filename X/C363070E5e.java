package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E5e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363070E5e<T> {
    public final int LIZ;
    public final T LIZIZ;

    public final int hashCode() {
        int iHashCode;
        int i = this.LIZ * 31;
        T t2 = this.LIZIZ;
        if (t2 != null) {
            iHashCode = t2.hashCode();
        } else {
            iHashCode = 0;
        }
        return i + iHashCode;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C363070E5e) {
            C363070E5e c363070E5e = (C363070E5e) obj;
            if (this.LIZ == c363070E5e.LIZ && Intrinsics.areEqual(this.LIZIZ, c363070E5e.LIZIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C363070E5e(int i, InterfaceC363490E6u interfaceC363490E6u) {
        this.LIZ = i;
        this.LIZIZ = interfaceC363490E6u;
    }
}
