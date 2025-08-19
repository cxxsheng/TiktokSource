package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Sq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19801312Sq {

    @SerializedName("version")
    public final int LIZ;

    @SerializedName("lastClearBySizeTime")
    public long LIZIZ;

    @SerializedName("lastLfuClearTime")
    public long LIZJ;

    @SerializedName("lastUseTime")
    public long LIZLLL;

    @SerializedName("files")
    public final List<C19801512Ss> LJ;

    @SerializedName("totalSize")
    public long LJFF;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), this.LJ, Long.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19801312Sq) {
            return CheckNpe.checkEqual(((C19801312Sq) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CacheModel:%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public final List<C19801512Ss> LIZ() {
        return this.LJ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LJFF;
    }

    public C19801312Sq() {
        this(1, 0L, 0L, 0L, new ArrayList(), 0L);
    }

    public final void LJ(long j) {
        this.LIZIZ = j;
    }

    public final void LJFF(long j) {
        this.LIZJ = j;
    }

    public final void LJI(long j) {
        this.LIZLLL = j;
    }

    public final void LJII(long j) {
        this.LJFF = j;
    }

    public C19801312Sq(int i, long j, long j2, long j3, List<C19801512Ss> files, long j4) {
        Intrinsics.checkNotNullParameter(files, "files");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = files;
        this.LJFF = j4;
    }
}
