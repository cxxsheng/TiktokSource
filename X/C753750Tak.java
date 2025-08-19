package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Tak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C753750Tak {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C753750Tak) {
            return CheckNpe.checkEqual(((C753750Tak) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SubTaskQueue$Status:%s,%s", LIZ());
    }

    public C753750Tak(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
