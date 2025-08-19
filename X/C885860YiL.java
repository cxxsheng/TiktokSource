package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0YiL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C885860YiL {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C885860YiL) {
            return CheckNpe.checkEqual(((C885860YiL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PopularRecommendCardStyle$ItemDecorationConfig:%s,%s", LIZ());
    }

    public C885860YiL(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
