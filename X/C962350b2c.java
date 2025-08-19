package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b2c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962350b2c {
    public final List<C980600bW3> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyHalfDialogUpdateParamMerged:%s", this.LIZ);
    }

    public C962350b2c(List<C980600bW3> halfDialogUpdateParams) {
        Intrinsics.checkNotNullParameter(halfDialogUpdateParams, "halfDialogUpdateParams");
        this.LIZ = halfDialogUpdateParams;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C962350b2c)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C962350b2c) obj).LIZ}, new Object[]{this.LIZ});
    }
}
