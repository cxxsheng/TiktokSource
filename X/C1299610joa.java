package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0joa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1299610joa {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowRelationTabParams:%s", this.LIZ);
    }

    public C1299610joa(String previousPage) {
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        this.LIZ = previousPage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1299610joa)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1299610joa) obj).LIZ}, new Object[]{this.LIZ});
    }
}
