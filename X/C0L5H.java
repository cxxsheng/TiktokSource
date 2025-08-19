package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L5H, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L5H {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EditItemShowEvent:%s", this.LIZ);
    }

    public C0L5H(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = eventName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0L5H)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0L5H) obj).LIZ}, new Object[]{this.LIZ});
    }
}
