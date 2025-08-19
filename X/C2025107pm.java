package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07pm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2025107pm {

    @SerializedName("xss_callback_id_switch")
    public final boolean LIZ;

    @SerializedName("xss_url_change_switch")
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2025107pm) {
            return CheckNpe.checkEqual(((C2025107pm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Js2XssConfig:%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C2025107pm() {
        this(false, false);
    }

    public C2025107pm(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
