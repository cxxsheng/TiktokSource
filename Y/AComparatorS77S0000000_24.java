package Y;

import X.AbstractC1038310d18;
import X.AbstractC1041000d5T;
import X.C1034400cup;
import X.C1090580eNR;
import com.ss.android.ugc.aweme.commercialize.coupon.model.WalletCouponInfo;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPConfigSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPInteractiveSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPShareSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes18.dex */
public class AComparatorS77S0000000_24 implements Comparator {
    public final int $t;

    @Override // java.util.Comparator
    public final int compare(T t2, T t3) {
        switch (this.$t) {
            case 0:
                return compare$0(this, t2, t3);
            case 1:
                return compare$1(this, t2, t3);
            case 2:
                return compare$2(this, t2, t3);
            case 3:
                return compare$3(this, t2, t3);
            case 4:
                return compare$4(this, t2, t3);
            case 5:
                return compare$5(this, t2, t3);
            case 6:
                return compare$6(this, t2, t3);
            case 7:
                return compare$7(this, t2, t3);
            case 8:
                return compare$8(this, t2, t3);
            case 9:
                return compare$9(this, t2, t3);
            case 10:
                return compare$10(this, t2, t3);
            case 11:
                return compare$11(this, t2, t3);
            default:
                return 0;
        }
    }

    public AComparatorS77S0000000_24(int i) {
        this.$t = i;
    }

    public static final int compare$9(AComparatorS77S0000000_24 aComparatorS77S0000000_24, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((C1034400cup) obj).LJ, ((C1034400cup) obj2).LJ);
    }

    public static final int compare$0(AComparatorS77S0000000_24 aComparatorS77S0000000_24, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((WalletCouponInfo) obj).getValidTimeEnd(), ((WalletCouponInfo) obj2).getValidTimeEnd());
    }

    public static final int compare$1(AComparatorS77S0000000_24 aComparatorS77S0000000_24, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((WalletCouponInfo) obj2).getGrantTime(), ((WalletCouponInfo) obj).getGrantTime());
    }

    public static final int compare$10(AComparatorS77S0000000_24 aComparatorS77S0000000_24, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((AbstractC1041000d5T) obj2).LIZLLL()), Integer.valueOf(((AbstractC1041000d5T) obj).LIZLLL()));
    }

    public static final int compare$11(AComparatorS77S0000000_24 aComparatorS77S0000000_24, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((AbstractC1041000d5T) obj2).LIZLLL()), Integer.valueOf(((AbstractC1041000d5T) obj).LIZLLL()));
    }

    public static final int compare$2(AComparatorS77S0000000_24 aComparatorS77S0000000_24, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((WalletCouponInfo) obj2).getValidTimeEnd(), ((WalletCouponInfo) obj).getValidTimeEnd());
    }

    public static final int compare$4(AComparatorS77S0000000_24 aComparatorS77S0000000_24, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((LPPConfigSpace) obj2).getPriority()), Integer.valueOf(((LPPConfigSpace) obj).getPriority()));
    }

    public static final int compare$5(AComparatorS77S0000000_24 aComparatorS77S0000000_24, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((LPPFeedbackAndControlSpace) obj2).getPriority()), Integer.valueOf(((LPPFeedbackAndControlSpace) obj).getPriority()));
    }

    public static final int compare$6(AComparatorS77S0000000_24 aComparatorS77S0000000_24, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((LPPInteractiveSpace) obj2).getPriority()), Integer.valueOf(((LPPInteractiveSpace) obj).getPriority()));
    }

    public static final int compare$7(AComparatorS77S0000000_24 aComparatorS77S0000000_24, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((LPPShareSpace) obj2).getPriority()), Integer.valueOf(((LPPShareSpace) obj).getPriority()));
    }

    public static final int compare$3(AComparatorS77S0000000_24 aComparatorS77S0000000_24, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((AbstractC1038310d18) obj).LJJI().getPosition()), Integer.valueOf(((AbstractC1038310d18) obj2).LJJI().getPosition()));
    }

    public static final int compare$8(AComparatorS77S0000000_24 aComparatorS77S0000000_24, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(C1090580eNR.LIZ(((LongPressPanelAbsModule) obj2).LJJ())), Integer.valueOf(C1090580eNR.LIZ(((LongPressPanelAbsModule) obj).LJJ())));
    }
}
