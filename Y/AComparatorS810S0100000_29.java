package Y;

import X.C1393270mFe;
import X.C1393710mGM;
import X.C1395000mIR;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.toolbar.ToolbarManager;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes24.dex */
public class AComparatorS810S0100000_29 implements Comparator {
    public final int $t;
    public Object l0;

    @Override // java.util.Comparator
    public final int compare(T t2, T t3) {
        switch (this.$t) {
            case 0:
                return compare$0(this, t2, t3);
            case 1:
                return compare$1(this, t2, t3);
            default:
                return 0;
        }
    }

    public AComparatorS810S0100000_29(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final int compare$1(AComparatorS810S0100000_29 aComparatorS810S0100000_29, Object obj, Object obj2) {
        return ((C1393270mFe) aComparatorS810S0100000_29.l0).LIZJ.indexOf(new C1393710mGM(((ComposerBeauty) obj).getEffect().getEffectId(), 1)) - ((C1393270mFe) aComparatorS810S0100000_29.l0).LIZJ.indexOf(new C1393710mGM(((ComposerBeauty) obj2).getEffect().getEffectId(), 1));
    }

    public static final int compare$0(AComparatorS810S0100000_29 aComparatorS810S0100000_29, Object obj, Object obj2) {
        AbsToolbarItemConfiguration absToolbarItemConfiguration = (AbsToolbarItemConfiguration) obj;
        AbsToolbarItemConfiguration absToolbarItemConfiguration2 = (AbsToolbarItemConfiguration) obj2;
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(C1395000mIR.LIZIZ(absToolbarItemConfiguration.LJJIJIL(), absToolbarItemConfiguration.LJJIJIL().getOrdinal(), ((ToolbarManager) aComparatorS810S0100000_29.l0).LIZ.LJIIIIZZ)), Integer.valueOf(C1395000mIR.LIZIZ(absToolbarItemConfiguration2.LJJIJIL(), absToolbarItemConfiguration2.LJJIJIL().getOrdinal(), ((ToolbarManager) aComparatorS810S0100000_29.l0).LIZ.LJIIIIZZ)));
    }
}
