package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0URq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776590URq {

    @SerializedName("load_url_enable")
    public boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776590URq) {
            return CheckNpe.checkEqual(((C776590URq) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SeclinkReHttpsSettings$HttpsGuardConfig:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C776590URq() {
        this(false);
    }

    public C776590URq(boolean z) {
        this.LIZ = z;
    }
}
