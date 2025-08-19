package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0XF8, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XF8 {
    public final long LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0XF8) {
            return CheckNpe.checkEqual(((C0XF8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShowDotTipsEvent:%s,%s", LIZ());
    }

    public C0XF8(long j, boolean z) {
        this.LIZ = j;
        this.LIZIZ = z;
    }
}
