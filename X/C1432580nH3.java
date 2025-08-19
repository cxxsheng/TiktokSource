package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nH3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1432580nH3 {
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final long LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1432580nH3) {
            return CheckNpe.checkEqual(((C1432580nH3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickerSearchViewModel$StickerSearchTraceInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public C1432580nH3(long j, String searchContent, boolean z, boolean z2, int i) {
        Intrinsics.checkNotNullParameter(searchContent, "searchContent");
        this.LIZ = searchContent;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = z2;
        this.LJ = j;
    }
}
