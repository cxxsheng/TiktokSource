package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oAS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1466930oAS extends AbstractC1466910oAQ {
    public final Throwable LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IXplayPanelService$PanelState$Failed:%s", this.LIZ);
    }

    public C1466930oAS(Throwable cause) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        this.LIZ = cause;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1466930oAS)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1466930oAS) obj).LIZ}, new Object[]{this.LIZ});
    }
}
