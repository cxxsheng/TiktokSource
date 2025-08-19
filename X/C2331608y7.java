package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08y7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2331608y7 {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InstantShareCancelParams:%s", this.LIZ);
    }

    public C2331608y7(String shareId) {
        Intrinsics.checkNotNullParameter(shareId, "shareId");
        this.LIZ = shareId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2331608y7)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2331608y7) obj).LIZ}, new Object[]{this.LIZ});
    }
}
