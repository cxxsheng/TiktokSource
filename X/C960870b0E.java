package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b0E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960870b0E {
    public final String LIZ;
    public final long LIZIZ;

    public C960870b0E() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960870b0E) {
            return CheckNpe.checkEqual(((C960870b0E) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BizApiMediaController$BgmInfo:%s,%s", LIZ());
    }

    public /* synthetic */ C960870b0E(int i) {
        this("", 0L);
    }

    public C960870b0E(String bgmPaths, long j) {
        Intrinsics.checkNotNullParameter(bgmPaths, "bgmPaths");
        this.LIZ = bgmPaths;
        this.LIZIZ = j;
    }
}
