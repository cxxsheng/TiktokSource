package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0M7D, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M7D {

    @SerializedName("max_show_cnt")
    public final int LIZ;

    @SerializedName("max_global_cache_cnt")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0M7D) {
            return CheckNpe.checkEqual(((C0M7D) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CacheConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C0M7D() {
        this(1000, 100);
    }

    public C0M7D(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
