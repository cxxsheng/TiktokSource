package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zw5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919300zw5 {

    @SerializedName("is_using")
    public final boolean LIZ;

    @SerializedName("click_refresh_interval_hour")
    public final int LIZIZ;

    @SerializedName("not_click_refresh_interval_hour")
    public final int LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919300zw5) {
            return CheckNpe.checkEqual(((C1919300zw5) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RefreshIntervalFcConfig:%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public C1919300zw5() {
        this(false, 1, 1);
    }

    public C1919300zw5(boolean z, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
