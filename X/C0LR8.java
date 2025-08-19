package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LR8, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LR8 {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiFeedLynxCardSyncDataEvent:%s", this.LIZ);
    }

    public C0LR8(String param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ = param;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0LR8)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0LR8) obj).LIZ}, new Object[]{this.LIZ});
    }
}
