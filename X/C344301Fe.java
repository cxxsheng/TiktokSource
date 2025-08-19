package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Fe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C344301Fe {
    public final Object[] LIZ() {
        return new Object[]{0, 0};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C344301Fe) {
            return CheckNpe.checkEqual(((C344301Fe) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlcPoint:%s,%s", LIZ());
    }
}
