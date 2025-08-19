package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1251, reason: invalid class name */
/* loaded from: classes35.dex */
public final class AnonymousClass1251 {
    public final String LIZ;
    public final long LIZIZ;
    public final Map<String, String> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass1251) {
            return CheckNpe.checkEqual(((AnonymousClass1251) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameDetailMonitor$CloudGameExit:%s,%s,%s", LIZ());
    }

    public AnonymousClass1251(String gameId, long j, Map<String, String> gameParams) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(gameParams, "gameParams");
        this.LIZ = gameId;
        this.LIZIZ = j;
        this.LIZJ = gameParams;
    }
}
