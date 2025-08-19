package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.route_monitor.ComponentType;
import java.util.Objects;

/* renamed from: X.0iaw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252710iaw {
    public final String LIZ;
    public final ComponentType LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1252710iaw) {
            return CheckNpe.checkEqual(((C1252710iaw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ComponentLaunchInfo:%s,%s,%s", LIZ());
    }

    public C1252710iaw(String str, ComponentType componentType, long j) {
        this.LIZ = str;
        this.LIZIZ = componentType;
        this.LIZJ = j;
    }
}
