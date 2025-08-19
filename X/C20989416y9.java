package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16y9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20989416y9 {

    @SerializedName("from_state")
    public final C04SB LIZ;

    @SerializedName("to_state")
    public final C04SB LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20989416y9) {
            return CheckNpe.checkEqual(((C20989416y9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StateTransition:%s,%s", LIZ());
    }

    public C20989416y9(C04SB from, C04SB to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        this.LIZ = from;
        this.LIZIZ = to;
    }
}
