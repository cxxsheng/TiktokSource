package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QPW, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QPW implements InterfaceC19675511ri {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0QPW) {
            return CheckNpe.checkEqual(((C0QPW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    @Override // X.InterfaceC19675511ri
    public final boolean isGlobal() {
        return true;
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InstantRunMiniGameIntent:%s,%s", LIZ());
    }

    public C0QPW(String gameId) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        this.LIZ = 2;
        this.LIZIZ = gameId;
    }
}
