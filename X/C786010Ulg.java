package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ulg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786010Ulg {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C786010Ulg) {
            return CheckNpe.checkEqual(((C786010Ulg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FooterCardInfo:%s,%s", LIZ());
    }

    public C786010Ulg() {
        this("", 0);
    }

    public C786010Ulg(String cardKey, int i) {
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        this.LIZ = cardKey;
        this.LIZIZ = i;
    }
}
