package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z7o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C898770Z7o {
    public final String LIZ;
    public int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C898770Z7o) {
            return CheckNpe.checkEqual(((C898770Z7o) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchOptimizeCardInfo:%s,%s", LIZ());
    }

    public C898770Z7o(String cardType) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        this.LIZ = cardType;
        this.LIZIZ = 0;
    }
}
