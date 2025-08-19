package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02Yr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C649802Yr {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("data_available_duration_second")
    public final long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C649802Yr) {
            return CheckNpe.checkEqual(((C649802Yr) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayletCategoryPageDataPreloadConfig:%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C649802Yr() {
        this(false, -1L);
    }

    public C649802Yr(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
