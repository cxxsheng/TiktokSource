package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UXT, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UXT {
    public final InterfaceC983030bZy LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyTabShowPinTopEvent:%s", this.LIZ);
    }

    public C0UXT(InterfaceC983030bZy config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UXT)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0UXT) obj).LIZ}, new Object[]{this.LIZ});
    }
}
