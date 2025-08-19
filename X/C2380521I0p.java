package X;

import com.ss.android.ugc.aweme.search.monitor.JankReason;
import com.ss.android.ugc.aweme.search.monitor.TraceType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I0p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2380521I0p extends C2380511I0o {
    public final List<C1G9V> LIZJ;
    public final List<C1G9V> LIZLLL;
    public final List<C2380421I0f> LJ;
    public final List<C2380421I0f> LJFF;
    public C2380421I0f LJI;
    public C2380421I0f LJII;
    public final List<C899340Z9t> LJIIIIZZ;

    @Override // X.C2380511I0o
    public final JankReason LIZIZ() {
        long j;
        long j2;
        Iterator<C1G9V> it = this.LIZJ.iterator();
        long j3 = 0;
        while (it.hasNext()) {
            j3 += it.next().LIZ;
        }
        Iterator<C1G9V> it2 = this.LIZLLL.iterator();
        long j4 = 0;
        while (it2.hasNext()) {
            j4 += it2.next().LIZ;
        }
        Iterator<C2380421I0f> it3 = this.LJ.iterator();
        long j5 = 0;
        while (it3.hasNext()) {
            j5 += it3.next().LIZ;
        }
        Iterator<C2380421I0f> it4 = this.LJFF.iterator();
        long j6 = 0;
        while (it4.hasNext()) {
            j6 += it4.next().LIZ;
        }
        Iterator<C899340Z9t> it5 = this.LJIIIIZZ.iterator();
        long j7 = 0;
        while (it5.hasNext()) {
            j7 += it5.next().LIZ.LIZ;
        }
        long[] jArr = new long[5];
        jArr[0] = j3;
        jArr[1] = j5;
        jArr[2] = j6;
        C2380421I0f c2380421I0f = this.LJII;
        if (c2380421I0f != null) {
            j = c2380421I0f.LIZ;
        } else {
            j = 0;
        }
        jArr[3] = j;
        C2380421I0f c2380421I0f2 = this.LJI;
        if (c2380421I0f2 != null) {
            j2 = c2380421I0f2.LIZ;
        } else {
            j2 = 0;
        }
        jArr[4] = j2;
        long jMaxOf = ComparisonsKt___ComparisonsJvmKt.maxOf(j4, jArr);
        if (jMaxOf != 0 && jMaxOf >= this.LIZ.LIZ / 3) {
            if (jMaxOf == j3) {
                return JankReason.CARD_CREATE;
            }
            if (jMaxOf == j4) {
                return JankReason.CARD_BIND;
            }
            if (jMaxOf == j5) {
                return JankReason.CARD_ATTACH;
            }
            if (jMaxOf == j6) {
                return JankReason.CARD_MEASURE_LAYOUT;
            }
            if (jMaxOf == j7) {
                return JankReason.CARD_CACHE_WAIT;
            }
            C2380421I0f c2380421I0f3 = this.LJII;
            if (c2380421I0f3 != null && jMaxOf == c2380421I0f3.LIZ) {
                return JankReason.LOAD_MORE;
            }
            C2380421I0f c2380421I0f4 = this.LJI;
            if (c2380421I0f4 != null && jMaxOf == c2380421I0f4.LIZ) {
                return JankReason.CARD_RECYCLE;
            }
            return JankReason.RV_SCROLL;
        }
        return JankReason.RV_SCROLL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2380521I0p(C2380421I0f rootTrace) {
        super(rootTrace, TraceType.RV_SCROLL);
        Intrinsics.checkNotNullParameter(rootTrace, "rootTrace");
        this.LIZJ = new ArrayList();
        this.LIZLLL = new ArrayList();
        this.LJ = new ArrayList();
        this.LJFF = new ArrayList();
        this.LJIIIIZZ = new ArrayList();
    }
}
