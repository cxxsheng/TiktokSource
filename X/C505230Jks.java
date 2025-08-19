package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Jks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505230Jks {

    @SerializedName("on")
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C505230Jks) {
            return CheckNpe.checkEqual(((C505230Jks) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChatroomScreencastConfig:%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C505230Jks() {
        this(false);
    }

    public C505230Jks(boolean z) {
        this.LIZ = z;
    }
}
