package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0axl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959340axl {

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
        if (obj instanceof C959340axl) {
            return CheckNpe.checkEqual(((C959340axl) obj).LIZIZ(), LIZIZ());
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

    public C959340axl() {
        this(false, 259200000L);
    }

    public C959340axl(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
