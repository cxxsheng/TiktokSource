package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07x2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2070107x2 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("delay_time_second")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2070107x2) {
            return CheckNpe.checkEqual(((C2070107x2) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameLiveBackClearScreen:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C2070107x2() {
        this(false, 0);
    }

    public C2070107x2(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
