package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02va, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C787102va {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("max_count")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C787102va) {
            return CheckNpe.checkEqual(((C787102va) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MarketInfoConfigModel:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C787102va() {
        this(false, 50);
    }

    public C787102va(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
