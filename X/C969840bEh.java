package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bEh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969840bEh implements State {
    public final boolean a;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C969840bEh) {
            return CheckNpe.checkEqual(((C969840bEh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FormatIdleTipsState:%s", LIZ());
    }

    public C969840bEh() {
        this(true);
    }

    public C969840bEh(boolean z) {
        this.a = z;
    }
}
