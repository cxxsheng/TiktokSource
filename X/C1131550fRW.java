package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0fRW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131550fRW {

    @SerializedName("left_top_margin")
    public final float LIZ;

    @SerializedName("left_bottom_margin")
    public final float LIZIZ;

    @SerializedName("right_top_margin")
    public final float LIZJ;

    @SerializedName("right_bottom_margin")
    public final float LIZLLL;

    @SerializedName("slide_right")
    public final boolean LJ;

    public final Object[] LIZJ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1131550fRW) {
            return CheckNpe.checkEqual(((C1131550fRW) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SafePosConfig:%s,%s,%s,%s,%s", LIZJ());
    }

    public final float LIZ() {
        return this.LIZIZ;
    }

    public final float LIZIZ() {
        return this.LIZ;
    }

    public final float LIZLLL() {
        return this.LIZLLL;
    }

    public final float LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public C1131550fRW() {
        this(0.0f, 0.0f, 0.0f, 0.0f, true);
    }

    public C1131550fRW(float f, float f2, float f3, float f4, boolean z) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = z;
    }
}
