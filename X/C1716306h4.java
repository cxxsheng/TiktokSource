package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.06h4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1716306h4 {
    public final int LIZ;
    public final long LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1716306h4) {
            return CheckNpe.checkEqual(((C1716306h4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VSProgressGestureEvent:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1716306h4(int i) {
        this(i, 0L, 0L);
    }

    public C1716306h4(int i, long j, long j2) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
