package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11z9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19721611z9 {
    public final String LIZ;
    public final String LIZIZ;
    public int LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final Map<String, C19721611z9> LJFF;
    public final Map<String, C19722011zD> LJI;
    public final Map<String, String> LJII;
    public final Map<String, String> LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;

    public C19721611z9() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, Boolean.valueOf(this.LJIIIZ), Boolean.valueOf(this.LJIIJ), Boolean.valueOf(this.LJIIJJI), Boolean.valueOf(this.LJIIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19721611z9) {
            return CheckNpe.checkEqual(((C19721611z9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FMPMonitorTracker$TrackNode:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C19721611z9(String trackId, String eventName, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = trackId;
        this.LIZIZ = eventName;
        this.LIZJ = -1;
        this.LIZLLL = j;
        this.LJ = jCurrentTimeMillis;
        this.LJFF = linkedHashMap;
        this.LJI = linkedHashMap2;
        this.LJII = linkedHashMap3;
        this.LJIIIIZZ = linkedHashMap4;
        this.LJIIIZ = false;
        this.LJIIJ = false;
        this.LJIIJJI = false;
        this.LJIIL = false;
    }
}
