package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.10mo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19390310mo extends AbstractC19389910mk {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19390310mo) {
            return CheckNpe.checkEqual(((C19390310mo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedAddMateCardAction$MateObdRequestEvent:%s,%s", LIZ());
    }

    public C19390310mo(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
