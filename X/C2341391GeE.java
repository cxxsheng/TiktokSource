package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Objects;

/* renamed from: X.1GeE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341391GeE {

    @SerializedName("age_limit")
    public final long LIZ;

    @SerializedName("enable")
    public final boolean LIZIZ;

    @SerializedName("random_time")
    public final int LIZJ;

    @SerializedName("delay_level")
    public final int LIZLLL;
    public String LJ;

    public final Object[] LIZLLL() {
        return new Object[]{Long.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2341391GeE) {
            return CheckNpe.checkEqual(((C2341391GeE) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AggPreloadConfig:%s,%s,%s,%s", LIZLLL());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public C2341391GeE() {
        this(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, false, 1000, 0);
    }

    public C2341391GeE(long j, boolean z, int i, int i2) {
        this.LIZ = j;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = "server";
    }
}
