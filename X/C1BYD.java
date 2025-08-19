package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BYD, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BYD {
    public final InterfaceC1790950wb4 LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1BYD) {
            return CheckNpe.checkEqual(((C1BYD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HomeTabPzAbility$BadgeComponent:%s,%s", LIZ());
    }

    public C1BYD(InterfaceC1790950wb4 pzComponent, String badgeType) {
        Intrinsics.checkNotNullParameter(pzComponent, "pzComponent");
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        this.LIZ = pzComponent;
        this.LIZIZ = badgeType;
    }
}
