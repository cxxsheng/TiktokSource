package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0URm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776550URm {

    @SerializedName("block_size")
    public final int LIZ;

    @SerializedName("idle_time")
    public final long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776550URm) {
            return CheckNpe.checkEqual(((C776550URm) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CacheOption:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public C776550URm() {
        this(20, 60000L);
    }

    public C776550URm(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
