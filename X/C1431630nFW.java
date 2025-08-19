package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nFW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1431630nFW {
    public final List<String> LIZ;
    public final List<Integer> LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1431630nFW) {
            return CheckNpe.checkEqual(((C1431630nFW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TryOutStickerPathInfo:%s,%s,%s", LIZ());
    }

    public C1431630nFW(List<String> paths, List<Integer> ids, String stickerConfig) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(stickerConfig, "stickerConfig");
        this.LIZ = paths;
        this.LIZIZ = ids;
        this.LIZJ = stickerConfig;
    }
}
