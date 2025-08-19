package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0tJr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1664960tJr {
    public boolean LIZ = false;
    public String LIZIZ = "touch_event";

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1664960tJr) {
            return CheckNpe.checkEqual(((C1664960tJr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlidesSharePlayerManager$SlidesLoopPlayConfig:%s,%s", LIZ());
    }
}
