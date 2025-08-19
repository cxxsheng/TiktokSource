package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zwF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919400zwF {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("grope_name")
    public final String LIZIZ;

    @SerializedName("prediction_offset")
    public final int LIZJ;

    @SerializedName("prediction_count")
    public final int LIZLLL;

    @SerializedName("prediction_score_threshold")
    public final float LJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Float.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919400zwF) {
            return CheckNpe.checkEqual(((C1919400zwF) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SmartPreloadConfig:%s,%s,%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final float LJFF() {
        return this.LJ;
    }

    public C1919400zwF() {
        this(false, "", 0, 0, 0.0f);
    }

    public C1919400zwF(boolean z, String gropeName, int i, int i2, float f) {
        Intrinsics.checkNotNullParameter(gropeName, "gropeName");
        this.LIZ = z;
        this.LIZIZ = gropeName;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = f;
    }
}
