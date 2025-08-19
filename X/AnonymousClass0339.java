package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0339, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0339 {

    @SerializedName("enable_active_tag_v2")
    public final boolean LIZ;

    @SerializedName("inactive_threshold")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass0339) {
            return CheckNpe.checkEqual(((AnonymousClass0339) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ActiveConfig:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public AnonymousClass0339() {
        this(true, 30);
    }

    public AnonymousClass0339(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
