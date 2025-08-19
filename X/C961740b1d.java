package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b1d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961740b1d {

    @SerializedName("margin_top")
    public final double LIZ;

    @SerializedName("height")
    public final double LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961740b1d) {
            return CheckNpe.checkEqual(((C961740b1d) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImStreakLabelBgExpConfigInfo:%s,%s", LIZJ());
    }

    public final double LIZ() {
        return this.LIZIZ;
    }

    public final double LIZIZ() {
        return this.LIZ;
    }

    public C961740b1d() {
        this(1.4d, 18.3d);
    }

    public C961740b1d(double d, double d2) {
        this.LIZ = d;
        this.LIZIZ = d2;
    }
}
