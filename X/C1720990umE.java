package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0umE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720990umE implements State {
    public final boolean a;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1720990umE) {
            return CheckNpe.checkEqual(((C1720990umE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ThreadProfileState:%s", LIZ());
    }

    public C1720990umE() {
        this(false);
    }

    public C1720990umE(boolean z) {
        this.a = z;
    }
}
