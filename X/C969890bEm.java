package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bEm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969890bEm implements State {
    public final int a;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.a)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C969890bEm) {
            return CheckNpe.checkEqual(((C969890bEm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChooseSchoolStatusState:%s", LIZ());
    }

    public C969890bEm() {
        this(0);
    }

    public C969890bEm(int i) {
        this.a = i;
    }
}
