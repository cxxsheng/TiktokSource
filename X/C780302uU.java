package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02uU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C780302uU {
    public final long LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C780302uU) {
            return CheckNpe.checkEqual(((C780302uU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OnIMRoomStatusChange:%s,%s", LIZ());
    }

    public C780302uU(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
