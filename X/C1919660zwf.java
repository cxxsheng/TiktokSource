package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zwf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919660zwf {

    @SerializedName("is_enabled")
    public final boolean LIZ;

    @SerializedName("scroll_distance_scale")
    public final double LIZIZ;

    @SerializedName("scroll_angle")
    public final double LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919660zwf) {
            return CheckNpe.checkEqual(((C1919660zwf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdFeedGestureConfig:%s,%s,%s", LIZ());
    }

    public final double LIZIZ() {
        return this.LIZJ;
    }

    public final double LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public C1919660zwf() {
        this(false, 0.15d, 0.2617993877991494d);
    }

    public C1919660zwf(boolean z, double d, double d2) {
        this.LIZ = z;
        this.LIZIZ = d;
        this.LIZJ = d2;
    }
}
