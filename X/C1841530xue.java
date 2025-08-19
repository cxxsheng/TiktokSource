package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0xue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841530xue {
    public final int LIZ;
    public final int LIZIZ;

    public C1841530xue() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1841530xue) {
            return CheckNpe.checkEqual(((C1841530xue) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchAnimationParams:%s,%s", LIZ());
    }

    public C1841530xue(int i) {
        this.LIZ = C1841540xuf.LIZJ;
        this.LIZIZ = 300;
    }
}
