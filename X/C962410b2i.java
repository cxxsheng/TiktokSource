package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b2i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962410b2i {
    public final int LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C962410b2i) {
            return CheckNpe.checkEqual(((C962410b2i) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MatchMessageTrayUpdateData:%s,%s", LIZ());
    }

    public C962410b2i(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
