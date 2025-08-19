package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ypg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C890410Ypg {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C890410Ypg) {
            return CheckNpe.checkEqual(((C890410Ypg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MusicServiceController$LunaConfig:%s", LIZ());
    }

    public C890410Ypg(boolean z) {
        this.LIZ = z;
    }
}
