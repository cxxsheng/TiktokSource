package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C575360Mah {
    public final boolean LIZ;
    public boolean LIZIZ;
    public final long LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public String LJIILJJIL;

    public C575360Mah() {
        this(false, 0L, 32767);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Long.valueOf(this.LJI), Long.valueOf(this.LJII), Long.valueOf(this.LJIIIIZZ), this.LJIIIZ, this.LJIIJ, Long.valueOf(this.LJIIJJI), Long.valueOf(this.LJIIL), Long.valueOf(this.LJIILIIL), this.LJIILJJIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C575360Mah) {
            return CheckNpe.checkEqual(((C575360Mah) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StoryPicBindMob$MobInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C575360Mah(boolean z, long j, int i) {
        String loadType;
        String frescoType;
        z = (i & 1) != 0 ? false : z;
        j = (i & 4) != 0 ? 0L : j;
        if ((i & 512) != 0) {
            loadType = "";
        } else {
            loadType = null;
        }
        if ((i & 1024) != 0) {
            frescoType = "";
        } else {
            frescoType = null;
        }
        String size = (i & 16384) != 0 ? "" : null;
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(frescoType, "frescoType");
        Intrinsics.checkNotNullParameter(size, "size");
        this.LIZ = z;
        this.LIZIZ = false;
        this.LIZJ = j;
        this.LIZLLL = 0L;
        this.LJ = false;
        this.LJFF = false;
        this.LJI = 0L;
        this.LJII = 0L;
        this.LJIIIIZZ = 0L;
        this.LJIIIZ = loadType;
        this.LJIIJ = frescoType;
        this.LJIIJJI = 0L;
        this.LJIIL = 0L;
        this.LJIILIIL = 0L;
        this.LJIILJJIL = size;
    }
}
