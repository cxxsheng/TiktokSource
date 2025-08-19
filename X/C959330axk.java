package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0axk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959330axk {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("page_struct_expired_delay_time")
    public final long LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959330axk) {
            return CheckNpe.checkEqual(((C959330axk) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DeliveryGoodsDetailPrefetchCacheExpirationConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public C959330axk() {
        this(false, 259200000L);
    }

    public C959330axk(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
