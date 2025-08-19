package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uZT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1713080uZT implements State {
    public final boolean a;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1713080uZT) {
            return CheckNpe.checkEqual(((C1713080uZT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PigeonDarenTipState:%s", LIZ());
    }

    public C1713080uZT() {
        this(false);
    }

    public C1713080uZT(boolean z) {
        this.a = z;
    }
}
