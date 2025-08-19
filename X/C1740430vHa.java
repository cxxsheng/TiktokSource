package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vHa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740430vHa {
    public final C1739530vG8 LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShowPopupWindowEvent:%s", this.LIZ);
    }

    public C1740430vHa(C1739530vG8 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1740430vHa)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1740430vHa) obj).LIZ}, new Object[]{this.LIZ});
    }
}
