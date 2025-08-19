package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0USw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776910USw {

    @SerializedName("red_dot_max_count")
    public final int LIZ;

    @SerializedName("red_dot_refresh_days")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776910USw) {
            return CheckNpe.checkEqual(((C776910USw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchWidgetStyleV2RedDotSettingsData:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C776910USw() {
        this(2, 14);
    }

    public C776910USw(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
