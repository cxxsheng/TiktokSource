package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0awa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958610awa {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("refresh_interval")
    public int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C958610awa) {
            return CheckNpe.checkEqual(((C958610awa) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImAwemeCardOptimizeSettingData:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C958610awa(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
