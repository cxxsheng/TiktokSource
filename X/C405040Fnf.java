package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fnf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405040Fnf {
    public final long LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C405040Fnf) {
            return CheckNpe.checkEqual(((C405040Fnf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GuideViewConfig:%s,%s", LIZ());
    }

    public C405040Fnf() {
        this(5L, false);
    }

    public C405040Fnf(long j, boolean z) {
        this.LIZ = j;
        this.LIZIZ = z;
    }
}
