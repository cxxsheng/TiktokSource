package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.DoubleCompanionObject;

/* renamed from: X.0qCI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1544950qCI {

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
        if (obj instanceof C1544950qCI) {
            return CheckNpe.checkEqual(((C1544950qCI) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WebViewTouchDelegate$DisableInterceptRegion:%s,%s,%s,%s", LIZIZ());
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

    public C1544950qCI() {
        this(DoubleCompanionObject.INSTANCE.getMIN_VALUE(), DoubleCompanionObject.INSTANCE.getMIN_VALUE(), DoubleCompanionObject.INSTANCE.getMAX_VALUE(), DoubleCompanionObject.INSTANCE.getMAX_VALUE());
    }

    public C1544950qCI(double d, double d2, double d3, double d4) {
        this.LIZ = d;
        this.LIZIZ = d2;
        this.LIZJ = d3;
        this.LIZLLL = d4;
    }
}
