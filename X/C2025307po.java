package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07po, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2025307po {

    @SerializedName("is_in_main_shoot")
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2025307po) {
            return CheckNpe.checkEqual(((C2025307po) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SocialTextFeatureDataDraftModel:%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C2025307po(boolean z) {
        this.LIZ = z;
    }
}
