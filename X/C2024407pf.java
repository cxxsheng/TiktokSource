package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07pf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2024407pf {

    @SerializedName("cancelable_by_touch")
    public final boolean LIZ;

    @SerializedName("cancelable_by_back")
    public final boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2024407pf) {
            return CheckNpe.checkEqual(((C2024407pf) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InterstitialAdConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C2024407pf() {
        this(true, true);
    }

    public C2024407pf(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
