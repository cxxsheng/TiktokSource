package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.024Z, reason: invalid class name */
/* loaded from: classes.dex */
public final class C024Z {

    @SerializedName("update")
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C024Z) {
            return CheckNpe.checkEqual(((C024Z) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMCloseFriendWsPayload:%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C024Z() {
        this(0);
    }

    public C024Z(int i) {
        this.LIZ = i;
    }
}
