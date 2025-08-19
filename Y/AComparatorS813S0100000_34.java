package Y;

import X.C1707120uPr;
import X.C1707200uPz;
import X.InterfaceC1741420vJB;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.indicator.EmoticonIndicator;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelImpl;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class AComparatorS813S0100000_34 implements Comparator {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ int compare$2(AComparatorS813S0100000_34 aComparatorS813S0100000_34, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS813S0100000_34.l0).invoke(obj, obj2)).intValue();
    }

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
            default:
                return 0;
        }
    }

    public AComparatorS813S0100000_34(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public AComparatorS813S0100000_34(Function2 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public static final int compare$0(AComparatorS813S0100000_34 aComparatorS813S0100000_34, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((InterfaceC1741420vJB) obj).LJ(((EmoticonIndicator) aComparatorS813S0100000_34.l0).LIZIZ.getCallerType())), Integer.valueOf(((InterfaceC1741420vJB) obj2).LJ(((EmoticonIndicator) aComparatorS813S0100000_34.l0).LIZIZ.getCallerType())));
    }

    public static final int compare$1(AComparatorS813S0100000_34 aComparatorS813S0100000_34, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((AbsEmoticonPage) obj).LJ(((EmoticonPanelImpl.PageManager) aComparatorS813S0100000_34.l0).LIZIZ.getCallerType())), Integer.valueOf(((AbsEmoticonPage) obj2).LJ(((EmoticonPanelImpl.PageManager) aComparatorS813S0100000_34.l0).LIZIZ.getCallerType())));
    }

    public static final int compare$3(AComparatorS813S0100000_34 aComparatorS813S0100000_34, Object obj, Object obj2) {
        String uid;
        long j;
        C1707120uPr c1707120uPr = (C1707120uPr) obj2;
        IMUser iMUser = c1707120uPr.LIZ;
        String uid2 = null;
        if (iMUser != null) {
            uid = iMUser.getUid();
        } else {
            uid = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(uid, ((C1707200uPz) aComparatorS813S0100000_34.l0).LIZLLL);
        long j2 = Long.MAX_VALUE;
        if (zAreEqual) {
            j = Long.MAX_VALUE;
        } else {
            j = c1707120uPr.LIZIZ;
        }
        Long lValueOf = Long.valueOf(j);
        C1707120uPr c1707120uPr2 = (C1707120uPr) obj;
        IMUser iMUser2 = c1707120uPr2.LIZ;
        if (iMUser2 != null) {
            uid2 = iMUser2.getUid();
        }
        if (!Intrinsics.areEqual(uid2, ((C1707200uPz) aComparatorS813S0100000_34.l0).LIZLLL)) {
            j2 = c1707120uPr2.LIZIZ;
        }
        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, Long.valueOf(j2));
    }
}
