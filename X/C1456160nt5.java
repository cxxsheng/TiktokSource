package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0nt5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1456160nt5 {

    @SerializedName("enabled")
    public boolean LIZ;

    @SerializedName("volume_sample_interval_seconds")
    public int LIZIZ;

    @SerializedName("screen_click_sample_interval_seconds")
    public int LIZJ;

    @SerializedName("screen_click_sample_duration_seconds")
    public int LIZLLL;

    @SerializedName("flush_interval_seconds")
    public int LJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1456160nt5) {
            return CheckNpe.checkEqual(((C1456160nt5) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveDataCollectConfig:%s,%s,%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public C1456160nt5() {
        this(false, 30, 10, 5, 600);
    }

    public C1456160nt5(boolean z, int i, int i2, int i3, int i4) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
    }
}
