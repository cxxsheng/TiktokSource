package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ayp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960000ayp {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960000ayp) {
            return CheckNpe.checkEqual(((C960000ayp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ItemRightDetail:%s,%s", LIZ());
    }

    public C960000ayp() {
        this(0, 0);
    }

    public C960000ayp(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
