package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sLZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627580sLZ extends AbstractC1627620sLd {
    public final Function0<AbstractC1627620sLd> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Plan$Lazy:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1627580sLZ(Function0<? extends AbstractC1627620sLd> get) {
        Intrinsics.checkNotNullParameter(get, "get");
        this.LIZ = get;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1627580sLZ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1627580sLZ) obj).LIZ}, new Object[]{this.LIZ});
    }
}
