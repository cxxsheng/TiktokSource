package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12E5, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12E5 {

    @SerializedName("min")
    public final float LIZ;

    @SerializedName("max")
    public final float LIZIZ;

    @SerializedName("update_profile")
    public final boolean LIZJ;

    @SerializedName("timeout")
    public final long LIZLLL;

    @SerializedName("timeout_strategy")
    public final int LJ;

    public final Object[] LIZJ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C12E5) {
            return CheckNpe.checkEqual(((C12E5) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedAdPythiaDynamicConfig:%s,%s,%s,%s,%s", LIZJ());
    }

    public final float LIZ() {
        return this.LIZIZ;
    }

    public final float LIZIZ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LJ;
    }

    public final boolean LJFF() {
        return this.LIZJ;
    }

    public C12E5() {
        this(0.0f, 100.0f, false, 2000L, 0);
    }

    public C12E5(float f, float f2, boolean z, long j, int i) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = z;
        this.LIZLLL = j;
        this.LJ = i;
    }
}
