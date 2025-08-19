package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b1S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961630b1S {
    public boolean LIZ;
    public long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961630b1S) {
            return CheckNpe.checkEqual(((C961630b1S) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMGameRoomReqHistory:%s,%s", LIZ());
    }

    public C961630b1S() {
        this(false, 0L);
    }

    public C961630b1S(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
