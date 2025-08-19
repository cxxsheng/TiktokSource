package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01G0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01G0 {
    public final long LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01G0) {
            return CheckNpe.checkEqual(((C01G0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LongVideoAlbumStatus:%s,%s", LIZ());
    }

    public C01G0() {
        this(0L, 1);
    }

    public C01G0(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
