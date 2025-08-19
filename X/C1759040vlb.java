package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vlb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759040vlb {
    public final int LIZ;
    public final int LIZIZ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1759040vlb() {
        int i = 0;
        this(i, 3, i);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1759040vlb) {
            return CheckNpe.checkEqual(((C1759040vlb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameTabUIStyle:%s,%s", LIZ());
    }

    public C1759040vlb(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }

    public /* synthetic */ C1759040vlb(int i, int i2, int i3) {
        this(0, (i2 & 2) != 0 ? 0 : i);
    }
}
