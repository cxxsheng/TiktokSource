package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PZk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C651210PZk {
    public final String LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C651210PZk) {
            return CheckNpe.checkEqual(((C651210PZk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SeiInfo:%s,%s", LIZ());
    }

    public C651210PZk(String seiData, long j) {
        Intrinsics.checkNotNullParameter(seiData, "seiData");
        this.LIZ = seiData;
        this.LIZIZ = j;
    }
}
