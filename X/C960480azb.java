package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0azb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960480azb {

    @SerializedName("condOpt")
    public final boolean LIZ;

    @SerializedName("enable")
    public final boolean LIZIZ;

    @SerializedName("miniGameDayUsed")
    public final int LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960480azb) {
            return CheckNpe.checkEqual(((C960480azb) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommonCardPreloadMiniAppExp$CommonCardPreloadMiniAppExpConfig:%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public C960480azb() {
        this(false, false, 0);
    }

    public C960480azb(boolean z, boolean z2, int i) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
    }
}
