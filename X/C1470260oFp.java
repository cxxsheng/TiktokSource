package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0oFp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1470260oFp {

    @SerializedName("isMounted")
    public final boolean LIZ;

    @SerializedName("mountedPageNum")
    public final int LIZIZ;

    @SerializedName("isModify")
    public final boolean LIZJ;

    @SerializedName("maxPageNum")
    public final int LIZLLL;

    @SerializedName("roomId")
    public final long LJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1470260oFp) {
            return CheckNpe.checkEqual(((C1470260oFp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PageConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public C1470260oFp() {
        this(false, 0, false, C1470590oGM.LIZ.getValue().LJIILJJIL(), 0L);
    }

    public C1470260oFp(boolean z, int i, boolean z2, int i2, long j) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
        this.LIZLLL = i2;
        this.LJ = j;
    }
}
