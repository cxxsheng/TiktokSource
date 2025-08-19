package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0IR3, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IR3 {
    public int LIZ;
    public int LIZIZ;

    public C0IR3() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0IR3) {
            return CheckNpe.checkEqual(((C0IR3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Pixel:%s,%s", LIZ());
    }

    public C0IR3(int i) {
        this.LIZ = 0;
        this.LIZIZ = 0;
    }
}
