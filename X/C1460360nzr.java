package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nzr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1460360nzr {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InteractGroupNameItem:%s", this.LIZ);
    }

    public C1460360nzr(String groupNames) {
        Intrinsics.checkNotNullParameter(groupNames, "groupNames");
        this.LIZ = groupNames;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1460360nzr)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1460360nzr) obj).LIZ}, new Object[]{this.LIZ});
    }
}
