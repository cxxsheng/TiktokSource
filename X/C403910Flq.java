package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Flq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C403910Flq {

    @SerializedName("text_sample_rate")
    public final double LIZ;

    @SerializedName("bind_sample_rate")
    public final double LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C403910Flq) {
            return CheckNpe.checkEqual(((C403910Flq) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlogMobConfig:%s,%s", LIZIZ());
    }

    public final double LIZ() {
        return this.LIZIZ;
    }

    public final double LIZJ() {
        return this.LIZ;
    }

    public C403910Flq() {
        this(0.01d, 0.01d);
    }

    public C403910Flq(double d, double d2) {
        this.LIZ = d;
        this.LIZIZ = d2;
    }
}
