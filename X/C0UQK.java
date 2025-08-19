package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UQK, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UQK {

    @SerializedName("enable_snack_bar_offset")
    public final boolean LIZ;

    @SerializedName("enable")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UQK) {
            return CheckNpe.checkEqual(((C0UQK) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShareAnnualReportImageSettingData:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C0UQK() {
        this(true, true);
    }

    public C0UQK(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
