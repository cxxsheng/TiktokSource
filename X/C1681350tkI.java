package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0tkI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1681350tkI {

    @SerializedName("long_press_duration")
    public final long LIZ;

    @SerializedName("x")
    public final int LIZIZ;

    @SerializedName("y")
    public final int LIZJ;

    @SerializedName("z")
    public final int LIZLLL;

    @SerializedName("disable_debug_tools")
    public final boolean LJ;

    @SerializedName("avoid_bottom_tab")
    public final boolean LJFF;

    @SerializedName("avoid_bottom_bar")
    public final boolean LJI;

    @SerializedName("avoid_music")
    public final boolean LJII;

    public final Object[] LJ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1681350tkI) {
            return CheckNpe.checkEqual(((C1681350tkI) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SeekBarLongPressAB$Config:%s,%s,%s,%s,%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LJI;
    }

    public final boolean LIZIZ() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        return this.LJII;
    }

    public final long LIZLLL() {
        return this.LIZ;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public final int LJI() {
        return this.LIZJ;
    }

    public final int LJII() {
        return this.LIZLLL;
    }

    public C1681350tkI() {
        this(400L, 48, 48, 58, false, false, false, false);
    }

    public C1681350tkI(long j, int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = z3;
        this.LJII = z4;
    }
}
