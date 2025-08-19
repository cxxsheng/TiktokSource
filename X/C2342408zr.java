package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.08zr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2342408zr {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("size_byte")
    public final long LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2342408zr) {
            return CheckNpe.checkEqual(((C2342408zr) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoPreloadConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public C2342408zr() {
        this(false, 524288L);
    }

    public C2342408zr(boolean z) {
        this(z, 524288L);
    }

    public C2342408zr(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
