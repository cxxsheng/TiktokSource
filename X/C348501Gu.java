package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Gu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C348501Gu {
    public final int LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C348501Gu) {
            return CheckNpe.checkEqual(((C348501Gu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchSyncTimerModel:%s,%s", LIZ());
    }

    public C348501Gu() {
        this(0, 0L);
    }

    public C348501Gu(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
