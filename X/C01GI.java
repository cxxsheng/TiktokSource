package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01GI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01GI {
    public final Object[] LIZ() {
        return new Object[]{0};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01GI) {
            return CheckNpe.checkEqual(((C01GI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StartFoldButtonData:%s", LIZ());
    }
}
