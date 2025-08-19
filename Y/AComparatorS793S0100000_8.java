package Y;

import X.C0F13;
import X.C0F16;
import X.C0F17;
import X.C0F18;
import X.C0F2N;
import X.C375850Ehg;
import X.C387310F0k;
import X.C397240Fb5;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.intimate.IntimateManager;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class AComparatorS793S0100000_8 implements Comparator {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ int compare$18(AComparatorS793S0100000_8 aComparatorS793S0100000_8, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS793S0100000_8.l0).invoke(obj, obj2)).intValue();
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
            case 12:
                return compare$12(this, t2, t3);
            case 13:
                return compare$13(this, t2, t3);
            case 14:
                return compare$14(this, t2, t3);
            case 15:
                return compare$15(this, t2, t3);
            case 16:
                return compare$16(this, t2, t3);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return compare$17(this, t2, t3);
            case 18:
                return compare$18(this, t2, t3);
            default:
                return 0;
        }
    }

    public AComparatorS793S0100000_8(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public AComparatorS793S0100000_8(Function2 function, int i) {
        this.$t = i;
        if (12 - i != 0) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.l0 = function;
        } else {
            this.l0 = function;
        }
    }

    public static final int compare$12(AComparatorS793S0100000_8 aComparatorS793S0100000_8, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS793S0100000_8.l0).invoke(obj, obj2)).intValue();
    }

    public static final int compare$13(AComparatorS793S0100000_8 aComparatorS793S0100000_8, Object obj, Object obj2) {
        int iCompare = ((Comparator) aComparatorS793S0100000_8.l0).compare(obj, obj2);
        if (iCompare == 0) {
            return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((SemanticsNode) obj).LJI), Integer.valueOf(((SemanticsNode) obj2).LJI));
        }
        return iCompare;
    }

    public static final int compare$17(AComparatorS793S0100000_8 aComparatorS793S0100000_8, Object obj, Object obj2) {
        IMMember iMMember = (IMMember) obj;
        ((Function1) aComparatorS793S0100000_8.l0).invoke(iMMember);
        String sortWeight = iMMember.getSortWeight();
        IMMember iMMember2 = (IMMember) obj2;
        ((Function1) aComparatorS793S0100000_8.l0).invoke(iMMember2);
        return ComparisonsKt__ComparisonsKt.compareValues(sortWeight, iMMember2.getSortWeight());
    }

    public static final int compare$0(AComparatorS793S0100000_8 aComparatorS793S0100000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0F2N) aComparatorS793S0100000_8.l0).LIZIZ(((C0F13) obj).LIZIZ)), Integer.valueOf(((C0F2N) aComparatorS793S0100000_8.l0).LIZIZ(((C0F13) obj2).LIZIZ)));
    }

    public static final int compare$1(AComparatorS793S0100000_8 aComparatorS793S0100000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0F18) aComparatorS793S0100000_8.l0).LIZIZ.LIZIZ(((C0F13) obj).LIZIZ)), Integer.valueOf(((C0F18) aComparatorS793S0100000_8.l0).LIZIZ.LIZIZ(((C0F13) obj2).LIZIZ)));
    }

    public static final int compare$10(AComparatorS793S0100000_8 aComparatorS793S0100000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0F2N) aComparatorS793S0100000_8.l0).LIZIZ(((C0F16) obj2).LIZIZ)), Integer.valueOf(((C0F2N) aComparatorS793S0100000_8.l0).LIZIZ(((C0F16) obj).LIZIZ)));
    }

    public static final int compare$11(AComparatorS793S0100000_8 aComparatorS793S0100000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0F17) aComparatorS793S0100000_8.l0).LIZIZ.LIZIZ(((C0F16) obj2).LIZIZ)), Integer.valueOf(((C0F17) aComparatorS793S0100000_8.l0).LIZIZ.LIZIZ(((C0F16) obj).LIZIZ)));
    }

    public static final int compare$2(AComparatorS793S0100000_8 aComparatorS793S0100000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0F2N) aComparatorS793S0100000_8.l0).LIZIZ(((C0F13) obj2).LIZIZ)), Integer.valueOf(((C0F2N) aComparatorS793S0100000_8.l0).LIZIZ(((C0F13) obj).LIZIZ)));
    }

    public static final int compare$3(AComparatorS793S0100000_8 aComparatorS793S0100000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0F18) aComparatorS793S0100000_8.l0).LIZIZ.LIZIZ(((C0F13) obj2).LIZIZ)), Integer.valueOf(((C0F18) aComparatorS793S0100000_8.l0).LIZIZ.LIZIZ(((C0F13) obj).LIZIZ)));
    }

    public static final int compare$4(AComparatorS793S0100000_8 aComparatorS793S0100000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0F2N) aComparatorS793S0100000_8.l0).LIZIZ(((C387310F0k) obj).LJIIJJI)), Integer.valueOf(((C0F2N) aComparatorS793S0100000_8.l0).LIZIZ(((C387310F0k) obj2).LJIIJJI)));
    }

    public static final int compare$5(AComparatorS793S0100000_8 aComparatorS793S0100000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0F2N) aComparatorS793S0100000_8.l0).LIZIZ(((C387310F0k) obj).LJIIJJI)), Integer.valueOf(((C0F2N) aComparatorS793S0100000_8.l0).LIZIZ(((C387310F0k) obj2).LJIIJJI)));
    }

    public static final int compare$6(AComparatorS793S0100000_8 aComparatorS793S0100000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0F2N) aComparatorS793S0100000_8.l0).LIZIZ(((C387310F0k) obj2).LJIIJJI)), Integer.valueOf(((C0F2N) aComparatorS793S0100000_8.l0).LIZIZ(((C387310F0k) obj).LJIIJJI)));
    }

    public static final int compare$7(AComparatorS793S0100000_8 aComparatorS793S0100000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0F2N) aComparatorS793S0100000_8.l0).LIZIZ(((C387310F0k) obj2).LJIIJJI)), Integer.valueOf(((C0F2N) aComparatorS793S0100000_8.l0).LIZIZ(((C387310F0k) obj).LJIIJJI)));
    }

    public static final int compare$8(AComparatorS793S0100000_8 aComparatorS793S0100000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0F2N) aComparatorS793S0100000_8.l0).LIZIZ(((C0F16) obj).LIZIZ)), Integer.valueOf(((C0F2N) aComparatorS793S0100000_8.l0).LIZIZ(((C0F16) obj2).LIZIZ)));
    }

    public static final int compare$9(AComparatorS793S0100000_8 aComparatorS793S0100000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0F17) aComparatorS793S0100000_8.l0).LIZIZ.LIZIZ(((C0F16) obj).LIZIZ)), Integer.valueOf(((C0F17) aComparatorS793S0100000_8.l0).LIZIZ.LIZIZ(((C0F16) obj2).LIZIZ)));
    }

    public static final int compare$15(AComparatorS793S0100000_8 aComparatorS793S0100000_8, Object obj, Object obj2) {
        int iLIZ;
        int iLIZ2;
        Integer num;
        Integer num2;
        IMMember iMMember = (IMMember) obj;
        Map map = (Map) ((GroupAtMemberListViewModel) aComparatorS793S0100000_8.l0).D.getValue();
        if (map != null && (num2 = (Integer) map.get(iMMember.getSecUid())) != null) {
            iLIZ = num2.intValue();
        } else {
            iLIZ = IntimateManager.LIZ(iMMember.getImUser());
        }
        Integer numValueOf = Integer.valueOf(iLIZ);
        IMMember iMMember2 = (IMMember) obj2;
        Map map2 = (Map) ((GroupAtMemberListViewModel) aComparatorS793S0100000_8.l0).D.getValue();
        if (map2 != null && (num = (Integer) map2.get(iMMember2.getSecUid())) != null) {
            iLIZ2 = num.intValue();
        } else {
            iLIZ2 = IntimateManager.LIZ(iMMember2.getImUser());
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(iLIZ2));
    }

    public static final int compare$16(AComparatorS793S0100000_8 aComparatorS793S0100000_8, Object obj, Object obj2) {
        IMConversation iMConversation;
        IMContact iMContact = (IMContact) obj;
        IMContact iMContact2 = (IMContact) obj2;
        IMConversation iMConversation2 = null;
        if (iMContact instanceof IMConversation) {
            iMConversation = (IMConversation) iMContact;
        } else {
            iMConversation = null;
        }
        if (iMContact2 instanceof IMConversation) {
            iMConversation2 = (IMConversation) iMContact2;
        }
        if (iMConversation == null) {
            if (iMConversation2 != null) {
                return 1;
            }
        } else if (iMConversation2 != null) {
            List<IMContact> list = ((C397240Fb5) aComparatorS793S0100000_8.l0).u;
            if (list != null) {
                boolean zContains = list.contains(iMContact);
                boolean zContains2 = list.contains(iMContact2);
                if (!zContains) {
                    if (zContains2) {
                        return 1;
                    }
                } else if (zContains2) {
                    if (iMConversation.getSelectTime().longValue() < iMConversation2.getSelectTime().longValue()) {
                        return 1;
                    }
                    if (iMConversation.getSelectTime().longValue() > iMConversation2.getSelectTime().longValue()) {
                        return -1;
                    }
                } else {
                    return -1;
                }
            }
        } else {
            return -1;
        }
        return 0;
    }

    public static final int compare$14(AComparatorS793S0100000_8 aComparatorS793S0100000_8, Object obj, Object obj2) {
        int iIntValue;
        Integer num;
        Integer num2;
        C375850Ehg c375850Ehg = (C375850Ehg) obj;
        C375850Ehg c375850Ehg2 = (C375850Ehg) obj2;
        int iCompareValues = ComparisonsKt__ComparisonsKt.compareValues(c375850Ehg.LIZIZ, c375850Ehg2.LIZIZ);
        int i = -ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(c375850Ehg.LIZJ), Long.valueOf(c375850Ehg2.LIZJ));
        Map map = (Map) ((GroupAtMemberListViewModel) aComparatorS793S0100000_8.l0).D.getValue();
        int iIntValue2 = UserPublishActiveness.INVALID_VALUE;
        if (map != null && (num2 = (Integer) map.get(c375850Ehg.LIZ)) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = UserPublishActiveness.INVALID_VALUE;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        Map map2 = (Map) ((GroupAtMemberListViewModel) aComparatorS793S0100000_8.l0).D.getValue();
        if (map2 != null && (num = (Integer) map2.get(c375850Ehg2.LIZ)) != null) {
            iIntValue2 = num.intValue();
        }
        int iCompareValues2 = ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(iIntValue2));
        int iCompareValues3 = ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(c375850Ehg.LIZLLL), Integer.valueOf(c375850Ehg2.LIZLLL));
        if (i != 0) {
            return i;
        }
        if (iCompareValues2 != 0) {
            return iCompareValues2;
        }
        if (iCompareValues3 != 0) {
            return iCompareValues3;
        }
        return iCompareValues;
    }
}
