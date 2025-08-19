package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0CbO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320990CbO {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C320990CbO) {
            return CheckNpe.checkEqual(((C320990CbO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlcSize:%s,%s", LIZ());
    }

    public C320990CbO(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
