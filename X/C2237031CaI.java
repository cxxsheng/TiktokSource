package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1CaI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237031CaI {

    @SerializedName("max_batch_size")
    public int LIZ;

    @SerializedName("max_cache_time")
    public int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2237031CaI) {
            return CheckNpe.checkEqual(((C2237031CaI) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BatchConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C2237031CaI() {
        this(0, 0);
    }

    public C2237031CaI(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
