package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zVY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1902850zVY {
    public final int LIZ;
    public final boolean LIZIZ;

    public C1902850zVY() {
        this(0, 3);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1902850zVY) {
            return CheckNpe.checkEqual(((C1902850zVY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreCreateConfig:%s,%s", LIZ());
    }

    public /* synthetic */ C1902850zVY(int i, int i2) {
        this((i2 & 1) != 0 ? 0 : i, false);
    }

    public C1902850zVY(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
