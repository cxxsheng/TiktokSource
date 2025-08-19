package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0aXg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C943170aXg {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C943170aXg) {
            return CheckNpe.checkEqual(((C943170aXg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AwemeIndex:%s,%s", LIZ());
    }

    public C943170aXg() {
        this(-1, 0);
    }

    public C943170aXg(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
