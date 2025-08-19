package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cCL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1006820cCL {
    public final AbstractC1021500ca1 LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CollectParamContext:%s", this.LIZ);
    }

    public C1006820cCL(AbstractC1021500ca1 trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.LIZ = trigger;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1006820cCL)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1006820cCL) obj).LIZ}, new Object[]{this.LIZ});
    }
}
