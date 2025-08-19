package Y;

import X.C1841440xuV;
import X.C1841960xvL;
import com.bytedance.im.core.model.Member;
import com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonSorter;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.Comparator;
import java.util.LinkedHashMap;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class AComparatorS815S0100000_36 implements Comparator {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ int compare$1(AComparatorS815S0100000_36 aComparatorS815S0100000_36, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS815S0100000_36.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$2(AComparatorS815S0100000_36 aComparatorS815S0100000_36, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS815S0100000_36.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$3(AComparatorS815S0100000_36 aComparatorS815S0100000_36, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS815S0100000_36.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$4(AComparatorS815S0100000_36 aComparatorS815S0100000_36, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS815S0100000_36.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$5(AComparatorS815S0100000_36 aComparatorS815S0100000_36, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS815S0100000_36.l0).invoke(obj, obj2)).intValue();
    }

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
            default:
                return 0;
        }
    }

    public AComparatorS815S0100000_36(Function2 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public AComparatorS815S0100000_36(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final int compare$6(AComparatorS815S0100000_36 aComparatorS815S0100000_36, Object obj, Object obj2) {
        int iCompare = ((Comparator) aComparatorS815S0100000_36.l0).compare(obj, obj2);
        if (iCompare == 0) {
            return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(C1841440xuV.LIZIZ(C1841960xvL.LIZ((IMContact) obj2))), Long.valueOf(C1841440xuV.LIZIZ(C1841960xvL.LIZ((IMContact) obj))));
        }
        return iCompare;
    }

    public static final int compare$0(AComparatorS815S0100000_36 aComparatorS815S0100000_36, Object obj, Object obj2) {
        int role;
        int role2;
        long sortOrder;
        IMMember iMMember = (IMMember) obj;
        IMMember iMMember2 = (IMMember) obj2;
        Member member = iMMember.getMember();
        int iIntValue = 0;
        if (member != null) {
            role = member.getRole();
        } else {
            role = 0;
        }
        Member member2 = iMMember2.getMember();
        if (member2 != null) {
            role2 = member2.getRole();
        } else {
            role2 = 0;
        }
        if (role != role2) {
            Integer num = (Integer) ((LinkedHashMap) ((GroupMemberCommonSorter) aComparatorS815S0100000_36.l0).LIZIZ).get(Integer.valueOf(role2));
            if (num == null) {
                return 0;
            }
            int iIntValue2 = num.intValue();
            Integer num2 = (Integer) ((LinkedHashMap) ((GroupMemberCommonSorter) aComparatorS815S0100000_36.l0).LIZIZ).get(Integer.valueOf(role));
            if (num2 != null) {
                iIntValue = num2.intValue();
            }
            return Intrinsics.compare(iIntValue2, iIntValue);
        }
        Member member3 = iMMember.getMember();
        long sortOrder2 = 0;
        if (member3 != null) {
            sortOrder = member3.getSortOrder();
        } else {
            sortOrder = 0;
        }
        Member member4 = iMMember2.getMember();
        if (member4 != null) {
            sortOrder2 = member4.getSortOrder();
        }
        return Intrinsics.compare(sortOrder, sortOrder2);
    }
}
