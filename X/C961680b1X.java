package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b1X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961680b1X {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProfileMemberTagAuthChangeEvent:%s", this.LIZ);
    }

    public C961680b1X(String customizedId) {
        Intrinsics.checkNotNullParameter(customizedId, "customizedId");
        this.LIZ = customizedId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C961680b1X)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C961680b1X) obj).LIZ}, new Object[]{this.LIZ});
    }
}
