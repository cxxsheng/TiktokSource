package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iUs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248950iUs {

    @SerializedName("max_normal_memory_cache_size_mb")
    public final int LIZ;

    @SerializedName("cdn_retry_times")
    public final int LIZIZ;

    @SerializedName("load_to_memory")
    public final boolean LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1248950iUs) {
            return CheckNpe.checkEqual(((C1248950iUs) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdForestConfig:%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C1248950iUs() {
        this(30, 1, true);
    }

    public C1248950iUs(int i, int i2, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
    }
}
