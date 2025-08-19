package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ZI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01ZI {

    @SerializedName("impr_id")
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LogPb:%s", this.LIZ);
    }

    public C01ZI(String impr_id) {
        Intrinsics.checkNotNullParameter(impr_id, "impr_id");
        this.LIZ = impr_id;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01ZI)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C01ZI) obj).LIZ}, new Object[]{this.LIZ});
    }
}
