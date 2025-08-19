package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Y9F, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y9F {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0Y9F) {
            return CheckNpe.checkEqual(((C0Y9F) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AwemeIndex:%s,%s", LIZ());
    }

    public C0Y9F() {
        this(-1, 0);
    }

    public C0Y9F(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
