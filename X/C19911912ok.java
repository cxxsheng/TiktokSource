package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12ok, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19911912ok extends AbstractC19912112om {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19911912ok) {
            return CheckNpe.checkEqual(((C19911912ok) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabUnreadShowMsg$HasLoadAll:%s", LIZ());
    }

    public C19911912ok(int i) {
        this.LIZ = i;
    }
}
