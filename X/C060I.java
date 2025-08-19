package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.060I, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C060I extends C1528505rs {
    public final C1481430oXq LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RemindMessageEvent:%s", this.LIZ);
    }

    public C060I(C1481430oXq remindMessage) {
        Intrinsics.checkNotNullParameter(remindMessage, "remindMessage");
        this.LIZ = remindMessage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C060I)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C060I) obj).LIZ}, new Object[]{this.LIZ});
    }
}
