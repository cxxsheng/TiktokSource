package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LRy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547350LRy {

    @SerializedName("ai_search_full_print_speed")
    public final int LIZ;

    @SerializedName("disable_search_ai_chat_dynamic_type_speed")
    public final boolean LIZIZ;

    @SerializedName("search_ai_typer_split_byte_count")
    public final int LIZJ;

    @SerializedName("search_ai_typer_acceleration")
    public final double LIZLLL;

    @SerializedName("search_ai_typer_min_interval")
    public final int LJ;

    @SerializedName("search_ai_typer_max_interval")
    public final int LJFF;

    @SerializedName("search_ai_typer_default_interval")
    public final int LJI;

    @SerializedName("search_ai_typer_balance_distance")
    public final int LJII;

    @SerializedName("search_ai_typer_performance_delay_increment")
    public final int LJIIIIZZ;

    public final Object[] LJII() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Double.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C547350LRy) {
            return CheckNpe.checkEqual(((C547350LRy) obj).LJII(), LJII());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJII());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TypeWriterParams:%s,%s,%s,%s,%s,%s,%s,%s,%s", LJII());
    }

    public final int LIZ() {
        return this.LJII;
    }

    public final int LIZIZ() {
        return this.LJI;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final double LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LJFF;
    }

    public final int LJI() {
        return this.LJ;
    }

    public final int LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public final int LJIIIZ() {
        return this.LIZJ;
    }

    public C547350LRy() {
        this(400, true, 3, 2.0E-6d, 10, 66, 45, 20, 35);
    }

    public C547350LRy(int i, boolean z, int i2, double d, int i3, int i4, int i5, int i6, int i7) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = i2;
        this.LIZLLL = d;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = i5;
        this.LJII = i6;
        this.LJIIIIZZ = i7;
    }
}
