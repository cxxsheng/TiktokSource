package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1CbV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237781CbV {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("block")
    public final boolean LIZIZ;

    @SerializedName("delay")
    public final long LIZJ;

    @SerializedName("timeout")
    public final long LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2237781CbV) {
            return CheckNpe.checkEqual(((C2237781CbV) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedCacheDelayOnSplashConfig:%s,%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public C2237781CbV() {
        this(0, false, 50L, 1000L);
    }

    public C2237781CbV(int i, boolean z, long j, long j2) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = j;
        this.LIZLLL = j2;
    }
}
