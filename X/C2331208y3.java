package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08y3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2331208y3 {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2331208y3) {
            return CheckNpe.checkEqual(((C2331208y3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InstantShareReplyParams:%s,%s", LIZ());
    }

    public C2331208y3(String shareId, int i) {
        Intrinsics.checkNotNullParameter(shareId, "shareId");
        this.LIZ = shareId;
        this.LIZIZ = i;
    }
}
