package X;

import com.bytedance.creativex.mediaimport.repository.api.MediaType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;

/* renamed from: X.0M7V, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M7V {
    public final boolean LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public boolean LJ;
    public long LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public boolean LJIILJJIL;
    public int LJIILL;
    public Map<String, Integer> LJIILLIIL;
    public String LJIIZILJ;
    public ConcurrentHashMap<MediaType, Integer> LJIJ;
    public ConcurrentHashMap<MediaType, Integer> LJIJI;
    public ConcurrentHashMap<Pair<MediaType, Integer>, Integer> LJIJJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0M7V) {
            return CheckNpe.checkEqual(((C0M7V) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobData:%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C0M7V(boolean z, long j, boolean z2) {
        this(-1, j, z, z2);
    }

    public C0M7V(int i, long j, boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = z2;
        this.LIZLLL = i;
        this.LJIIJJI = -1;
        this.LJIIL = -1;
        this.LJIILIIL = -1;
        this.LJIILLIIL = new LinkedHashMap();
        this.LJIIZILJ = "";
        this.LJIJ = new ConcurrentHashMap<>();
        this.LJIJI = new ConcurrentHashMap<>();
        this.LJIJJ = new ConcurrentHashMap<>();
    }
}
