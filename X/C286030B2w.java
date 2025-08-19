package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0B2w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C286030B2w {
    public final long LIZ;
    public final boolean LIZIZ = true;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C286030B2w) {
            return CheckNpe.checkEqual(((C286030B2w) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShowLoading:%s,%s", LIZ());
    }

    public C286030B2w(long j) {
        this.LIZ = j;
    }
}
