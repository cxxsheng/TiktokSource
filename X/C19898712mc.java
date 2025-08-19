package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12mc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19898712mc {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19898712mc) {
            return CheckNpe.checkEqual(((C19898712mc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Vec2i:%s,%s", LIZ());
    }

    public C19898712mc() {
        this(0, 0);
    }

    public final Integer LIZIZ() {
        return Integer.valueOf(this.LIZ);
    }

    public final Integer LIZJ() {
        return Integer.valueOf(this.LIZIZ);
    }

    public C19898712mc(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
