package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0IQW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IQW {

    @SerializedName("x")
    public final double LIZ;

    @SerializedName("y")
    public final double LIZIZ;

    @SerializedName("width")
    public final double LIZJ;

    @SerializedName("height")
    public final double LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ), Double.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0IQW) {
            return CheckNpe.checkEqual(((C0IQW) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BulletWebViewTouchDelegate$DisableInterceptRegion:%s,%s,%s,%s", LIZIZ());
    }

    public final double LIZ() {
        return this.LIZLLL;
    }

    public final double LIZJ() {
        return this.LIZJ;
    }

    public final double LIZLLL() {
        return this.LIZ;
    }

    public final double LJ() {
        return this.LIZIZ;
    }

    public C0IQW() {
        this(Double.MIN_VALUE, Double.MIN_VALUE, Double.MAX_VALUE, Double.MAX_VALUE);
    }

    public C0IQW(double d, double d2, double d3, double d4) {
        this.LIZ = d;
        this.LIZIZ = d2;
        this.LIZJ = d3;
        this.LIZLLL = d4;
    }
}
