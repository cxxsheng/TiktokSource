package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.reflect.Type;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GNJ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GNJ {
    public final Type LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIGCPerfMonitorExtraData$ParamKey:%s", this.LIZ);
    }

    public C0GNJ(Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GNJ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0GNJ) obj).LIZ}, new Object[]{this.LIZ});
    }
}
