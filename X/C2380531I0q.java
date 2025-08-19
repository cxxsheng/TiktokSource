package X;

import com.ss.android.ugc.aweme.search.monitor.JankReason;
import com.ss.android.ugc.aweme.search.monitor.TraceType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I0q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2380531I0q extends C2380511I0o {
    public final boolean LIZJ;
    public final List<C1G9V> LIZLLL;
    public final List<C1G9V> LJ;
    public C2380421I0f LJFF;
    public final List<C899340Z9t> LJI;

    @Override // X.C2380511I0o
    public final JankReason LIZIZ() {
        C1G9V next;
        long j;
        long j2;
        long j3;
        Iterator<C1G9V> it = this.LIZLLL.iterator();
        C1G9V next2 = null;
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                long j4 = next.LIZ;
                do {
                    C1G9V next3 = it.next();
                    long j5 = next3.LIZ;
                    if (j4 < j5) {
                        next = next3;
                        j4 = j5;
                    }
                } while (it.hasNext());
            }
        }
        C1G9V c1g9v = next;
        Iterator<C1G9V> it2 = this.LJ.iterator();
        if (it2.hasNext()) {
            next2 = it2.next();
            if (it2.hasNext()) {
                long j6 = next2.LIZ;
                do {
                    C1G9V next4 = it2.next();
                    long j7 = next4.LIZ;
                    if (j6 < j7) {
                        next2 = next4;
                        j6 = j7;
                    }
                } while (it2.hasNext());
            }
        }
        C1G9V c1g9v2 = next2;
        Iterator<C899340Z9t> it3 = this.LJI.iterator();
        long j8 = 0;
        while (it3.hasNext()) {
            j8 += it3.next().LIZ.LIZ;
        }
        if (c1g9v2 != null) {
            j = c1g9v2.LIZ;
        } else {
            j = 0;
        }
        if (c1g9v != null) {
            j2 = c1g9v.LIZ;
        } else {
            j2 = 0;
        }
        C2380421I0f c2380421I0f = this.LJFF;
        if (c2380421I0f != null) {
            j3 = c2380421I0f.LIZ;
        } else {
            j3 = 0;
        }
        long jMax = Math.max(j, Math.max(j2, j3));
        if (jMax != 0 && jMax >= this.LIZ.LIZ / 3) {
            if (c1g9v != null && jMax == c1g9v.LIZ) {
                return JankReason.CARD_CREATE;
            }
            if (c1g9v2 != null && jMax == c1g9v2.LIZ) {
                return JankReason.CARD_BIND;
            }
            if (jMax == j8) {
                return JankReason.CARD_CACHE_WAIT;
            }
            C2380421I0f c2380421I0f2 = this.LJFF;
            if (c2380421I0f2 != null && jMax == c2380421I0f2.LIZ) {
                return JankReason.LOAD_MORE;
            }
            return JankReason.UNKNOWN;
        }
        return JankReason.CARD_PREFETCH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2380531I0q(C2380421I0f rootTrace, boolean z) {
        super(rootTrace, TraceType.CARD_PREFETCH);
        Intrinsics.checkNotNullParameter(rootTrace, "rootTrace");
        this.LIZJ = z;
        this.LIZLLL = new ArrayList();
        this.LJ = new ArrayList();
        this.LJI = new ArrayList();
    }
}
