package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07tb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2048807tb {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NotSeeUserEvent:%s", this.LIZ);
    }

    public C2048807tb(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = uid;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2048807tb)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2048807tb) obj).LIZ}, new Object[]{this.LIZ});
    }
}
