package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ojm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C631950Ojm {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("max_size")
    public int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C631950Ojm) {
            return CheckNpe.checkEqual(((C631950Ojm) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CacheConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C631950Ojm() {
        this(true, 1);
    }

    public C631950Ojm(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
