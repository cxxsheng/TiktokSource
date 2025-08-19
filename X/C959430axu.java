package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0axu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959430axu {
    public static final /* synthetic */ int LIZJ = 0;
    public final boolean LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959430axu) {
            return CheckNpe.checkEqual(((C959430axu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LtedTagManager$TagMeta:%s,%s", LIZ());
    }

    public C959430axu(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
