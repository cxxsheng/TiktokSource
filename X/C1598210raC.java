package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0raC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1598210raC {
    public final C1598800rb9 LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SendNormalBarrageEvent:%s", this.LIZ);
    }

    public C1598210raC(C1598800rb9 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1598210raC)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1598210raC) obj).LIZ}, new Object[]{this.LIZ});
    }
}
