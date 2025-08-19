package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07qL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2028607qL {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("duration")
    public final long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2028607qL) {
            return CheckNpe.checkEqual(((C2028607qL) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PinchVideoBottomBarConfig:%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C2028607qL() {
        this(0, 60L);
    }

    public C2028607qL(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
