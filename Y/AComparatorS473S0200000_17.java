package Y;

import X.C729570Scq;
import X.C729580Scr;
import X.InterfaceC729590Scs;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes10.dex */
public class AComparatorS473S0200000_17 implements Comparator {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public AComparatorS473S0200000_17(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final int compare$0(AComparatorS473S0200000_17 aComparatorS473S0200000_17, Object obj, Object obj2) {
        Object next;
        int iIntValue;
        Integer num;
        Integer num2;
        AbsToolbarItemConfiguration absToolbarItemConfiguration = (AbsToolbarItemConfiguration) obj;
        Iterator<T> it = ((C729580Scr) aComparatorS473S0200000_17.l0).a.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!((ArrayList) ((C729580Scr) aComparatorS473S0200000_17.l0).LJII(absToolbarItemConfiguration.LJJIJIL())).contains(Integer.valueOf(((InterfaceC729590Scs) next).getConfig().getAnchor())));
        int iIntValue2 = UserPublishActiveness.INVALID_VALUE;
        if (next != null && (num2 = (Integer) ((Map) aComparatorS473S0200000_17.l1).get(next)) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = UserPublishActiveness.INVALID_VALUE;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        AbsToolbarItemConfiguration absToolbarItemConfiguration2 = (AbsToolbarItemConfiguration) obj2;
        Iterator<T> it2 = ((C729580Scr) aComparatorS473S0200000_17.l0).a.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (((ArrayList) ((C729580Scr) aComparatorS473S0200000_17.l0).LJII(absToolbarItemConfiguration2.LJJIJIL())).contains(Integer.valueOf(((InterfaceC729590Scs) next2).getConfig().getAnchor()))) {
                if (next2 != null && (num = (Integer) ((Map) aComparatorS473S0200000_17.l1).get(next2)) != null) {
                    iIntValue2 = num.intValue();
                }
            }
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(iIntValue2));
    }

    public static final int compare$1(AComparatorS473S0200000_17 aComparatorS473S0200000_17, Object obj, Object obj2) {
        Object next;
        int iIntValue;
        Integer num;
        Integer num2;
        AbsToolbarItemConfiguration absToolbarItemConfiguration = (AbsToolbarItemConfiguration) obj;
        Iterator<T> it = ((C729570Scq) aComparatorS473S0200000_17.l0).a.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!((ArrayList) ((C729570Scq) aComparatorS473S0200000_17.l0).LJII(absToolbarItemConfiguration.LJJIJIL())).contains(Integer.valueOf(((InterfaceC729590Scs) next).getConfig().getAnchor())));
        int iIntValue2 = UserPublishActiveness.INVALID_VALUE;
        if (next != null && (num2 = (Integer) ((Map) aComparatorS473S0200000_17.l1).get(next)) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = UserPublishActiveness.INVALID_VALUE;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        AbsToolbarItemConfiguration absToolbarItemConfiguration2 = (AbsToolbarItemConfiguration) obj2;
        Iterator<T> it2 = ((C729570Scq) aComparatorS473S0200000_17.l0).a.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (((ArrayList) ((C729570Scq) aComparatorS473S0200000_17.l0).LJII(absToolbarItemConfiguration2.LJJIJIL())).contains(Integer.valueOf(((InterfaceC729590Scs) next2).getConfig().getAnchor()))) {
                if (next2 != null && (num = (Integer) ((Map) aComparatorS473S0200000_17.l1).get(next2)) != null) {
                    iIntValue2 = num.intValue();
                }
            }
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(iIntValue2));
    }
}
