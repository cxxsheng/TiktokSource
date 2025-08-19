package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Umn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786700Umn extends AbstractC786750Ums {
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C786700Umn) {
            return CheckNpe.checkEqual(((C786700Umn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Event$VIEW_SCROLL:%s", LIZ());
    }

    public C786700Umn(boolean z) {
        super(6);
        this.LIZJ = z;
    }
}
