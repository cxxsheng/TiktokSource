package X;

import O.O;
import java.util.Objects;

/* renamed from: X.19vT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21737219vT {
    public final String LIZ;
    public final String LIZIZ;

    public C21737219vT(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }

    public final int hashCode() {
        return (Objects.hashCode(this.LIZ) * 37) + Objects.hashCode(this.LIZIZ);
    }

    public final String toString() {
        return O.C("[packageName=", this.LIZ, ",libraryName=", this.LIZIZ, "]");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C21737219vT) {
            C21737219vT c21737219vT = (C21737219vT) obj;
            if (Objects.equals(this.LIZ, c21737219vT.LIZ) && Objects.equals(this.LIZIZ, c21737219vT.LIZIZ)) {
                return true;
            }
        }
        return false;
    }
}
