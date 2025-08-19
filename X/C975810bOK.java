package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bOK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975810bOK {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("min_use_cache_num")
    public final int LIZIZ;

    @SerializedName("cache_valid_time")
    public final long LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C975810bOK) {
            return CheckNpe.checkEqual(((C975810bOK) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CacheRenderConfig:%s,%s,%s", LIZLLL());
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C975810bOK() {
        this(0, 4, 172800000L);
    }

    public C975810bOK(int i, int i2, long j) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
    }
}
