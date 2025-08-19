package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07od, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2018007od {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("cache_ttl")
    public final long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2018007od) {
            return CheckNpe.checkEqual(((C2018007od) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EcomFoldDeviceEventParamsConfig:%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C2018007od() {
        this(true, 5000L);
    }

    public C2018007od(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
