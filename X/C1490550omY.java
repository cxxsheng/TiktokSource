package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0omY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1490550omY {

    @SerializedName("enabled_before_detail")
    public final boolean LIZ;

    @SerializedName("enabled_after_detail")
    public final boolean LIZIZ;

    @SerializedName("enabled_cache_data")
    public final boolean LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1490550omY) {
            return CheckNpe.checkEqual(((C1490550omY) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DeliverGoodsDetailPreloadAB$DeliverGoodsDetailPreloadConfig:%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public C1490550omY() {
        this(false, false, false);
    }

    public C1490550omY(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }
}
