package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0RAo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C695710RAo {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C695710RAo) {
            return CheckNpe.checkEqual(((C695710RAo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecordFollowingShootComponent$MaterialRatio:%s,%s", LIZ());
    }

    public C695710RAo(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
