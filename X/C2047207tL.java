package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07tL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2047207tL {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("delay")
    public final long LIZIZ;

    @SerializedName("enter_clean")
    public final boolean LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2047207tL) {
            return CheckNpe.checkEqual(((C2047207tL) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TopViewFeedModuleDelayConfig:%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C2047207tL() {
        this(0, 0L, false);
    }

    public C2047207tL(int i, long j, boolean z) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = z;
    }
}
