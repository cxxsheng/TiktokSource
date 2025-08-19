package Y;

import X.C1G0J;
import X.C1G5L;
import X.C1GA0;
import X.C1GA2;
import X.C1GA4;
import X.C1GIA;
import X.C2332001G9z;
import com.ss.android.ugc.aweme.global.config.settings.pojo.EffectTime;
import com.ss.android.ugc.aweme.global.config.settings.pojo.ResourceMaterial;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes47.dex */
public class AComparatorS99S0000000_50 implements Comparator {
    public final int $t;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return compare$0(this, obj, obj2);
            case 1:
                return compare$1(this, obj, obj2);
            case 2:
                return compare$2(this, obj, obj2);
            case 3:
                return compare$3(this, obj, obj2);
            case 4:
                return compare$4(this, obj, obj2);
            case 5:
                return compare$5(this, obj, obj2);
            case 6:
                return compare$6(this, obj, obj2);
            case 7:
                return compare$7(this, obj, obj2);
            case 8:
                return compare$8(this, obj, obj2);
            default:
                return 0;
        }
    }

    public AComparatorS99S0000000_50(int i) {
        this.$t = i;
    }

    public static final int compare$3(AComparatorS99S0000000_50 aComparatorS99S0000000_50, Object obj, Object obj2) {
        return ((C1GIA) obj2).LIZIZ - ((C1GIA) obj).LIZIZ;
    }

    public static final int compare$7(AComparatorS99S0000000_50 aComparatorS99S0000000_50, Object obj, Object obj2) {
        return ((C1G5L) obj).getKey().compareTo(((C1G5L) obj2).getKey());
    }

    public static final int compare$8(AComparatorS99S0000000_50 aComparatorS99S0000000_50, Object obj, Object obj2) {
        C1G0J c1g0j = (C1G0J) obj;
        C1G0J c1g0j2 = (C1G0J) obj2;
        int i = c1g0j.LIZJ;
        int i2 = c1g0j2.LIZJ;
        if (i < i2) {
            return -1;
        }
        if (i > i2) {
            return 1;
        }
        return Integer.compare(c1g0j2.LIZLLL, c1g0j.LIZLLL);
    }

    public static final int compare$0(AComparatorS99S0000000_50 aComparatorS99S0000000_50, Object obj, Object obj2) {
        C1GA2 c1ga2 = (C1GA2) obj;
        C1GA2 c1ga22 = (C1GA2) obj2;
        return ((((c1ga22.LJ - c1ga22.LIZLLL) + 1) * ((c1ga22.LJI - c1ga22.LJFF) + 1)) * ((c1ga22.LJIIIIZZ - c1ga22.LJII) + 1)) - ((((c1ga2.LJ - c1ga2.LIZLLL) + 1) * ((c1ga2.LJI - c1ga2.LJFF) + 1)) * ((c1ga2.LJIIIIZZ - c1ga2.LJII) + 1));
    }

    public static final int compare$1(AComparatorS99S0000000_50 aComparatorS99S0000000_50, Object obj, Object obj2) {
        Long lValueOf;
        EffectTime currentTime = ((ResourceMaterial) obj).getCurrentTime();
        Long lValueOf2 = null;
        if (currentTime != null) {
            lValueOf = Long.valueOf(currentTime.getStartTime());
        } else {
            lValueOf = null;
        }
        EffectTime currentTime2 = ((ResourceMaterial) obj2).getCurrentTime();
        if (currentTime2 != null) {
            lValueOf2 = Long.valueOf(currentTime2.getStartTime());
        }
        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, lValueOf2);
    }

    public static final int compare$2(AComparatorS99S0000000_50 aComparatorS99S0000000_50, Object obj, Object obj2) {
        Long lValueOf;
        EffectTime currentTime = ((ResourceMaterial) obj).getCurrentTime();
        Long lValueOf2 = null;
        if (currentTime != null) {
            lValueOf = Long.valueOf(currentTime.getStartTime());
        } else {
            lValueOf = null;
        }
        EffectTime currentTime2 = ((ResourceMaterial) obj2).getCurrentTime();
        if (currentTime2 != null) {
            lValueOf2 = Long.valueOf(currentTime2.getStartTime());
        }
        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, lValueOf2);
    }

    public static final int compare$4(AComparatorS99S0000000_50 aComparatorS99S0000000_50, Object obj, Object obj2) {
        C2332001G9z c2332001G9z = (C2332001G9z) obj;
        C2332001G9z c2332001G9z2 = (C2332001G9z) obj2;
        return ((((c2332001G9z2.LJ - c2332001G9z2.LIZLLL) + 1) * ((c2332001G9z2.LJI - c2332001G9z2.LJFF) + 1)) * ((c2332001G9z2.LJIIIIZZ - c2332001G9z2.LJII) + 1)) - ((((c2332001G9z.LJ - c2332001G9z.LIZLLL) + 1) * ((c2332001G9z.LJI - c2332001G9z.LJFF) + 1)) * ((c2332001G9z.LJIIIIZZ - c2332001G9z.LJII) + 1));
    }

    public static final int compare$5(AComparatorS99S0000000_50 aComparatorS99S0000000_50, Object obj, Object obj2) {
        C1GA4 c1ga4 = (C1GA4) obj;
        C1GA4 c1ga42 = (C1GA4) obj2;
        return ((((c1ga42.LJ - c1ga42.LIZLLL) + 1) * ((c1ga42.LJI - c1ga42.LJFF) + 1)) * ((c1ga42.LJIIIIZZ - c1ga42.LJII) + 1)) - ((((c1ga4.LJ - c1ga4.LIZLLL) + 1) * ((c1ga4.LJI - c1ga4.LJFF) + 1)) * ((c1ga4.LJIIIIZZ - c1ga4.LJII) + 1));
    }

    public static final int compare$6(AComparatorS99S0000000_50 aComparatorS99S0000000_50, Object obj, Object obj2) {
        C1GA0 c1ga0 = (C1GA0) obj;
        C1GA0 c1ga02 = (C1GA0) obj2;
        return ((((c1ga02.LJ - c1ga02.LIZLLL) + 1) * ((c1ga02.LJI - c1ga02.LJFF) + 1)) * ((c1ga02.LJIIIIZZ - c1ga02.LJII) + 1)) - ((((c1ga0.LJ - c1ga0.LIZLLL) + 1) * ((c1ga0.LJI - c1ga0.LJFF) + 1)) * ((c1ga0.LJIIIIZZ - c1ga0.LJII) + 1));
    }
}
