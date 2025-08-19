package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IbN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C473860IbN {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C473860IbN) {
            return CheckNpe.checkEqual(((C473860IbN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameScreenDelectPerfCollector$GameScreenDelectPerfData:%s,%s,%s,%s", LIZ());
    }

    public C473860IbN(boolean z, boolean z2, long j, String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = j;
        this.LIZLLL = sceneName;
    }
}
