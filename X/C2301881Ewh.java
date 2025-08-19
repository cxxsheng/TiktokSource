package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1Ewh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301881Ewh {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("size")
    public final int LIZIZ;

    @SerializedName("concurrence_count")
    public final int LIZJ;

    @SerializedName("commit_type_no_commit")
    public final boolean LIZLLL;

    @SerializedName("preload")
    public final boolean LJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2301881Ewh) {
            return CheckNpe.checkEqual(((C2301881Ewh) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AICreationLoraUploadShortLength$UploadConfig:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LJ;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public C2301881Ewh() {
        this(true, 1080, 3, true, true);
    }

    public C2301881Ewh(boolean z, int i, int i2, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = z2;
        this.LJ = z3;
    }
}
