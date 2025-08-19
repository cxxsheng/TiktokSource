package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0i9Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235730i9Y {
    public final C1235750i9a LIZ;
    public final C1235360i8x LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1235730i9Y) {
            return CheckNpe.checkEqual(((C1235730i9Y) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PageTrace$PageTrace:%s,%s", LIZ());
    }

    public C1235730i9Y(C1235750i9a c1235750i9a, C1235360i8x c1235360i8x) {
        this.LIZ = c1235750i9a;
        this.LIZIZ = c1235360i8x;
    }
}
