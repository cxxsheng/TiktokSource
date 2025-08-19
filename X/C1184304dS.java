package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04dS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1184304dS {

    @SerializedName("user_id")
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IFlowUserSecUID:%s", this.LIZ);
    }

    public C1184304dS(String secUid) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        this.LIZ = secUid;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1184304dS)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1184304dS) obj).LIZ}, new Object[]{this.LIZ});
    }
}
