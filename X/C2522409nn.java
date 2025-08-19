package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09nn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2522409nn implements InterfaceC21087617Xj {
    public final long LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2522409nn) {
            return CheckNpe.checkEqual(((C2522409nn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Player:%s,%s", LIZ());
    }

    @Override // X.InterfaceC21087617Xj
    public final long getRoomId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC21087617Xj
    public final String getScore() {
        return this.LIZIZ;
    }

    public C2522409nn(long j, String score) {
        Intrinsics.checkNotNullParameter(score, "score");
        this.LIZ = j;
        this.LIZIZ = score;
    }
}
