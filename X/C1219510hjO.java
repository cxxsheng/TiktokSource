package X;

import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hjO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1219510hjO {
    public final String LIZ;
    public final ISimPlayer LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1219510hjO) {
            return CheckNpe.checkEqual(((C1219510hjO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreCachePlayer:%s,%s", LIZ());
    }

    public C1219510hjO(ISimPlayer simPlayer, String cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Intrinsics.checkNotNullParameter(simPlayer, "simPlayer");
        this.LIZ = cacheKey;
        this.LIZIZ = simPlayer;
    }
}
