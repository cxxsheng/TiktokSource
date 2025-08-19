package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C9j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C313200C9j {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;

    /* JADX WARN: Illegal instructions before constructor call */
    public C313200C9j() {
        String str = null;
        int i = 0;
        this(i, i, str, 0L, str, 63);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C313200C9j) {
            return CheckNpe.checkEqual(((C313200C9j) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReplyParams:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C313200C9j(long j, String secToUserId, String toUserIdString, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(secToUserId, "secToUserId");
        Intrinsics.checkNotNullParameter(toUserIdString, "toUserIdString");
        this.LIZ = j;
        this.LIZIZ = secToUserId;
        this.LIZJ = toUserIdString;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
    }

    public /* synthetic */ C313200C9j(int i, int i2, String str, long j, String str2, int i3) {
        this((i3 & 1) != 0 ? 0L : j, (i3 & 2) != 0 ? "" : str, (i3 & 4) == 0 ? str2 : "", (i3 & 8) != 0 ? 0 : i, (i3 & 16) != 0 ? 0 : i2, 0);
    }
}
