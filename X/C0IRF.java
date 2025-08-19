package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0IRF, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IRF {

    @SerializedName("enabled")
    public boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0IRF) {
            return CheckNpe.checkEqual(((C0IRF) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WebViewHttpsGuardSettings$HttpsGuardConfig:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C0IRF() {
        this(false);
    }

    public C0IRF(boolean z) {
        this.LIZ = z;
    }
}
