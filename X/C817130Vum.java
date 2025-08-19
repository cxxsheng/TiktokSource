package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Vum, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817130Vum {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("left")
    public final int LIZIZ;

    @SerializedName("top")
    public final int LIZJ;

    @SerializedName("right")
    public final int LIZLLL;

    @SerializedName("bottom")
    public final int LJ;

    @SerializedName("margin_bottom")
    public final int LJFF;

    @SerializedName("margin_top")
    public final int LJI;

    public final Object[] LJFF() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C817130Vum) {
            return CheckNpe.checkEqual(((C817130Vum) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("C2RecommendEntryHotZoneConfig:%s,%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LJI;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public final int LJII() {
        return this.LIZJ;
    }

    public C817130Vum() {
        this(0, 8, 8, 10, 0, 0, 0);
    }

    public C817130Vum(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
    }
}
