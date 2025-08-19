package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zxh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920300zxh {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;

    public C1920300zxh() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1920300zxh) {
            return CheckNpe.checkEqual(((C1920300zxh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveRecord:%s,%s,%s", LIZ());
    }

    public C1920300zxh(int i) {
        this.LIZ = 0L;
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
    }
}
