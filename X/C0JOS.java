package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JOS, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JOS {
    public final int LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0JOS() {
        int i = 0;
        this(null, i, i, i, 0L, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0JOS) {
            return CheckNpe.checkEqual(((C0JOS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SensitiveServiceImpl$PatchResult:%s,%s,%s,%s,%s", LIZ());
    }

    public C0JOS(int i, int i2, int i3, long j, String errMsg) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = errMsg;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0JOS(String str, int i, int i2, int i3, long j, int i4) {
        String str2 = str;
        int i5 = i3;
        int i6 = i2;
        long j2 = j;
        this((i4 & 1) != 0 ? -1 : i, (i4 & 4) != 0 ? -1 : i6, (i4 & 8) != 0 ? -1 : i5, (i4 & 2) != 0 ? -1L : j2, (i4 & 16) != 0 ? "" : str2);
    }
}
