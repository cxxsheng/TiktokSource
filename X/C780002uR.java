package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02uR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C780002uR {
    public final boolean LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C780002uR) {
            return CheckNpe.checkEqual(((C780002uR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LatestRandomEmojiMessageInfo:%s,%s", LIZ());
    }

    public C780002uR(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
