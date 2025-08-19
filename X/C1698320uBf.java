package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uBf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1698320uBf {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("btn_show_timing")
    public final int LIZIZ;

    @SerializedName("change_color_time")
    public final int LIZJ;

    @SerializedName("min_duration")
    public final int LIZLLL;

    @SerializedName("last_update_day")
    public final int LJ;

    @SerializedName("max_show_time")
    public final int LJFF;

    @SerializedName("miss_click_time")
    public final int LJI;

    @SerializedName("exit_mode_day")
    public final int LJII;

    public final Object[] LJIIIIZZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1698320uBf) {
            return CheckNpe.checkEqual(((C1698320uBf) obj).LJIIIIZZ(), LJIIIIZZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIIIZZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SeriesCollectGuideConfig:%s,%s,%s,%s,%s,%s,%s,%s", LJIIIIZZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LJII;
    }

    public final int LJ() {
        return this.LJ;
    }

    public final int LJFF() {
        return this.LJFF;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public final int LJII() {
        return this.LJI;
    }

    public C1698320uBf() {
        this(0, 5, 0, 20, 30, 2, 3, 7);
    }

    public C1698320uBf(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
        this.LJII = i8;
    }
}
