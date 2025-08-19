package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1GM2, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GM2 extends C1GM4 {
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1GM2) {
            return CheckNpe.checkEqual(((C1GM2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CardState$VISIBLE:%s", LIZ());
    }

    public C1GM2() {
        this(0L);
    }

    public C1GM2(long j) {
        this.LIZIZ = j;
    }
}
