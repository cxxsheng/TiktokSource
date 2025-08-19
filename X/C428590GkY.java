package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0GkY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C428590GkY {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("max_resolution_enable")
    public final boolean LIZIZ;

    @SerializedName("max_resolution")
    public final int LIZJ;

    @SerializedName("compress_quality")
    public final int LIZLLL;

    @SerializedName("format_enable")
    public final boolean LJ;

    @SerializedName("force_webp")
    public final boolean LJFF;

    public final Object[] LJI() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C428590GkY) {
            return CheckNpe.checkEqual(((C428590GkY) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CompressConfig:%s,%s,%s,%s,%s,%s", LJI());
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LIZIZ;
    }

    public C428590GkY() {
        this(false, false, 1024, 80, false, false);
    }

    public C428590GkY(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = z3;
        this.LJFF = z4;
    }
}
