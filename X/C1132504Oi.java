package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Oi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1132504Oi {
    public final C2536209q1 LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShowFollowGuideEvent:%s", this.LIZ);
    }

    public C1132504Oi(C2536209q1 message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1132504Oi)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1132504Oi) obj).LIZ}, new Object[]{this.LIZ});
    }
}
