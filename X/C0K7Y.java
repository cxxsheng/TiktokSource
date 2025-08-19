package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K7Y, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0K7Y {
    public final boolean LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0K7Y) {
            return CheckNpe.checkEqual(((C0K7Y) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SidebarSwitchEvent:%s,%s,%s", LIZ());
    }

    public C0K7Y(boolean z, String enterFrom, boolean z2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = z;
        this.LIZIZ = enterFrom;
        this.LIZJ = z2;
    }
}
