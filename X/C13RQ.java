package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.13RQ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13RQ {

    @SerializedName("file_offset_size_type")
    public final int LIZ;

    @SerializedName("file_offset_size_value")
    public final int LIZIZ;

    @SerializedName("preload_second")
    public final int LIZJ;

    @SerializedName("dash_preload_second")
    public final int LIZLLL;

    @SerializedName("dash_mock_header_size")
    public final int LJ;

    @SerializedName("min_preload_size")
    public final int LJFF;

    @SerializedName("max_preload_size")
    public final int LJI;

    @SerializedName("min_dash_preload_size")
    public final int LJII;

    @SerializedName("max_dash_preload_size")
    public final int LJIIIIZZ;

    public final Object[] LJI() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C13RQ) {
            return CheckNpe.checkEqual(((C13RQ) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DynamicPreloadConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LJIIIIZZ;
    }

    public final int LIZLLL() {
        return this.LJI;
    }

    public final int LJ() {
        return this.LJII;
    }

    public final int LJFF() {
        return this.LJFF;
    }

    public final int LJII() {
        return this.LIZ;
    }

    public final int LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final int LJIIIZ() {
        return this.LIZJ;
    }

    public C13RQ() {
        this(2, 1, 1, 1, 102400, 204800, 1024000, 153600, 819200);
    }

    public C13RQ(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
        this.LJII = i8;
        this.LJIIIIZZ = i9;
    }
}
