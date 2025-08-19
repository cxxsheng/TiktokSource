package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RYU, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RYU {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final List<C0RGJ> LIZJ;
    public final List<C0RYT> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0RYU) {
            return CheckNpe.checkEqual(((C0RYU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ToolMusicExtra:%s,%s,%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        if ((!this.LIZJ.isEmpty()) || (!this.LIZLLL.isEmpty())) {
            return true;
        }
        return false;
    }

    public C0RYU(boolean z, boolean z2, List<C0RGJ> pgcMusicList, List<C0RYT> ugcMusicList) {
        Intrinsics.checkNotNullParameter(pgcMusicList, "pgcMusicList");
        Intrinsics.checkNotNullParameter(ugcMusicList, "ugcMusicList");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = pgcMusicList;
        this.LIZLLL = ugcMusicList;
    }
}
