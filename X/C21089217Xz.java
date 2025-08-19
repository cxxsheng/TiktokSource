package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Xz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21089217Xz implements InterfaceC21087617Xj {
    public final long LIZ;
    public String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21089217Xz) {
            return CheckNpe.checkEqual(((C21089217Xz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScoreboardMatchManager$MutablePlayer:%s,%s", LIZ());
    }

    @Override // X.InterfaceC21087617Xj
    public final long getRoomId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC21087617Xj
    public final String getScore() {
        return this.LIZIZ;
    }

    public C21089217Xz(long j, String score) {
        Intrinsics.checkNotNullParameter(score, "score");
        this.LIZ = j;
        this.LIZIZ = score;
    }
}
