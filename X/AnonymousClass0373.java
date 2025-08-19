package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0373, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0373 {
    public final long LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass0373) {
            return CheckNpe.checkEqual(((AnonymousClass0373) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdInsertCacheCenter$AdInsertCache:%s,%s,%s", LIZ());
    }

    public AnonymousClass0373(long j, String awemeId, int i) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.LIZ = j;
        this.LIZIZ = awemeId;
        this.LIZJ = i;
    }
}
