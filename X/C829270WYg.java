package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0WYg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829270WYg {
    public final long LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C829270WYg) {
            return CheckNpe.checkEqual(((C829270WYg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShowDotTipsEvent:%s,%s", LIZ());
    }

    public C829270WYg(long j, boolean z) {
        this.LIZ = j;
        this.LIZIZ = z;
    }
}
