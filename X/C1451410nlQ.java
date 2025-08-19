package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0nlQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451410nlQ {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("category")
    public final int LIZIZ;

    @SerializedName("error_code")
    public final int LIZJ;

    @SerializedName("max_times")
    public final int LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1451410nlQ) {
            return CheckNpe.checkEqual(((C1451410nlQ) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameLiveHandlerConfig:%s,%s,%s,%s", LJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public C1451410nlQ() {
        this(false, -1, -1, -1);
    }

    public C1451410nlQ(boolean z, int i, int i2, int i3) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
    }
}
