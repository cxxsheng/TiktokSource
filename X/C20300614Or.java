package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Or, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20300614Or {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20300614Or) {
            return CheckNpe.checkEqual(((C20300614Or) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMGreetReasonData:%s,%s,%s", LIZ());
    }

    public C20300614Or(int i, String reasonText, String btnText) {
        Intrinsics.checkNotNullParameter(reasonText, "reasonText");
        Intrinsics.checkNotNullParameter(btnText, "btnText");
        this.LIZ = i;
        this.LIZIZ = reasonText;
        this.LIZJ = btnText;
    }
}
