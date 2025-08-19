package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01dq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C422301dq {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("unic_id")
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C422301dq) {
            return CheckNpe.checkEqual(((C422301dq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VrEffectResourceLoadResult:%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C422301dq(String type, String unicId) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(unicId, "unicId");
        this.LIZ = type;
        this.LIZIZ = unicId;
    }
}
