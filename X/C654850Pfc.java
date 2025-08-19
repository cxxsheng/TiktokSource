package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pfc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C654850Pfc {
    public final C655000Pfr LIZ;
    public final C655200PgB LIZIZ;

    public C654850Pfc() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C654850Pfc) {
            return CheckNpe.checkEqual(((C654850Pfc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommonOrderSongConfig:%s,%s", LIZ());
    }

    public /* synthetic */ C654850Pfc(int i) {
        this(new C655000Pfr(0), new C655200PgB(null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, 65535));
    }

    public C654850Pfc(C655000Pfr requiredConfig, C655200PgB optionalConfig) {
        Intrinsics.checkNotNullParameter(requiredConfig, "requiredConfig");
        Intrinsics.checkNotNullParameter(optionalConfig, "optionalConfig");
        this.LIZ = requiredConfig;
        this.LIZIZ = optionalConfig;
    }
}
