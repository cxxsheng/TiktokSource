package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.055r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C13388055r {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LinkCastItemInfo:%s", this.LIZ);
    }

    public C13388055r(String tips) {
        Intrinsics.checkNotNullParameter(tips, "tips");
        this.LIZ = tips;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13388055r)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C13388055r) obj).LIZ}, new Object[]{this.LIZ});
    }
}
