package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0XZ2, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XZ2 {
    public int LIZ;
    public int LIZIZ;

    public C0XZ2() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0XZ2) {
            return CheckNpe.checkEqual(((C0XZ2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiScreenSize:%s,%s", LIZ());
    }

    public C0XZ2(int i) {
        this.LIZ = 0;
        this.LIZIZ = 0;
    }
}
