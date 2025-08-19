package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yoD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1875980yoD {
    public final long LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1875980yoD() {
        int i = 0;
        this(i, i, 0L, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1875980yoD) {
            return CheckNpe.checkEqual(((C1875980yoD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AlbumAutoFilmDownloadResource$DownloadResult:%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1875980yoD(int i, int i2, long j, int i3) {
        String str;
        int i4 = i2;
        int i5 = i;
        long j2 = (i3 & 1) != 0 ? 0L : j;
        i5 = (i3 & 2) != 0 ? 3 : i5;
        i4 = (i3 & 4) != 0 ? 0 : i4;
        if ((i3 & 16) != 0) {
            str = "";
        } else {
            str = null;
        }
        this(j2, i5, i4, 0, str);
    }

    public C1875980yoD(long j, int i, int i2, int i3, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = errorMsg;
    }
}
