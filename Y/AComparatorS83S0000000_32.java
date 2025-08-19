package Y;

import X.AbstractC1587520rIx;
import X.C1610220rtZ;
import X.C1610230rta;
import X.C1611760rw3;
import X.C1651860syj;
import com.bytedance.android.livesdk.event.ISendInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class AComparatorS83S0000000_32 implements Comparator {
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
            case 9:
                return compare$9(this, obj, obj2);
            case 10:
                return compare$10(this, obj, obj2);
            case 11:
                return compare$11(this, obj, obj2);
            case 12:
                return compare$12(this, obj, obj2);
            default:
                return 0;
        }
    }

    public AComparatorS83S0000000_32(int i) {
        this.$t = i;
    }

    public static final int compare$10(AComparatorS83S0000000_32 aComparatorS83S0000000_32, Object obj, Object obj2) {
        return ((Comparable) obj).compareTo(obj2);
    }

    public static final int compare$9(AComparatorS83S0000000_32 aComparatorS83S0000000_32, Object obj, Object obj2) {
        return Integer.compare(((C1611760rw3) obj).LIZ, ((C1611760rw3) obj2).LIZ);
    }

    public static final int compare$0(AComparatorS83S0000000_32 aComparatorS83S0000000_32, Object obj, Object obj2) {
        return Intrinsics.compare(((ISendInfo) obj).getStart(), ((ISendInfo) obj2).getStart());
    }

    public static final int compare$1(AComparatorS83S0000000_32 aComparatorS83S0000000_32, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C1651860syj) obj).LIZ.getDiamondCount()), Integer.valueOf(((C1651860syj) obj2).LIZ.getDiamondCount()));
    }

    public static final int compare$11(AComparatorS83S0000000_32 aComparatorS83S0000000_32, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C1610220rtZ) obj2).LIZJ.getLevel()), Integer.valueOf(((C1610220rtZ) obj).LIZJ.getLevel()));
    }

    public static final int compare$12(AComparatorS83S0000000_32 aComparatorS83S0000000_32, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C1610230rta) obj2).LIZJ.getLevel()), Integer.valueOf(((C1610230rta) obj).LIZJ.getLevel()));
    }

    public static final int compare$2(AComparatorS83S0000000_32 aComparatorS83S0000000_32, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C1651860syj) obj2).LIZ.getDiamondCount()), Integer.valueOf(((C1651860syj) obj).LIZ.getDiamondCount()));
    }

    public static final int compare$7(AComparatorS83S0000000_32 aComparatorS83S0000000_32, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Boolean.valueOf(((AbstractC1587520rIx) obj).LJJI), Boolean.valueOf(((AbstractC1587520rIx) obj2).LJJI));
    }

    public static final int compare$8(AComparatorS83S0000000_32 aComparatorS83S0000000_32, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((AbstractC1587520rIx) obj).LJIIZILJ(), ((AbstractC1587520rIx) obj2).LJIIZILJ());
    }

    public static final int compare$3(AComparatorS83S0000000_32 aComparatorS83S0000000_32, Object obj, Object obj2) {
        T t2 = ((AbsPanel) obj).LJII;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
        Integer numValueOf = Integer.valueOf(((IGift) t2).getDiamondCount());
        T t3 = ((AbsPanel) obj2).LJII;
        Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(((IGift) t3).getDiamondCount()));
    }

    public static final int compare$4(AComparatorS83S0000000_32 aComparatorS83S0000000_32, Object obj, Object obj2) {
        T t2 = ((AbsPanel) obj2).LJII;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
        Integer numValueOf = Integer.valueOf(((IGift) t2).getDiamondCount());
        T t3 = ((AbsPanel) obj).LJII;
        Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(((IGift) t3).getDiamondCount()));
    }

    public static final int compare$5(AComparatorS83S0000000_32 aComparatorS83S0000000_32, Object obj, Object obj2) {
        T t2 = ((AbsPanel) obj).LJII;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
        Integer numValueOf = Integer.valueOf(((IGift) t2).getDiamondCount());
        T t3 = ((AbsPanel) obj2).LJII;
        Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(((IGift) t3).getDiamondCount()));
    }

    public static final int compare$6(AComparatorS83S0000000_32 aComparatorS83S0000000_32, Object obj, Object obj2) {
        T t2 = ((AbsPanel) obj2).LJII;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
        Integer numValueOf = Integer.valueOf(((IGift) t2).getDiamondCount());
        T t3 = ((AbsPanel) obj).LJII;
        Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(((IGift) t3).getDiamondCount()));
    }
}
