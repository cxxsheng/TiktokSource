package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07u7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2052007u7 {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2052007u7) {
            return CheckNpe.checkEqual(((C2052007u7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECSearchResultSceneKey:%s", LIZ());
    }

    public C2052007u7(int i) {
        this.LIZ = i;
    }
}
