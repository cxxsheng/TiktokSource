package Y;

import X.C1723450uqC;
import X.C1797010wkq;
import X.C19TC;
import X.C20433414qf;
import X.C789000UqV;
import X.C790700UtF;
import com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesState;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.flux.component.FluxComponentWrapper;
import com.ss.android.ugc.aweme.im.selectpanel.MixedLoader;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class AComparatorS802S0100000_19 implements Comparator {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ int compare$1(AComparatorS802S0100000_19 aComparatorS802S0100000_19, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS802S0100000_19.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$2(AComparatorS802S0100000_19 aComparatorS802S0100000_19, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS802S0100000_19.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$4(AComparatorS802S0100000_19 aComparatorS802S0100000_19, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS802S0100000_19.l0).invoke(obj, obj2)).intValue();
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
            default:
                return 0;
        }
    }

    public AComparatorS802S0100000_19(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public AComparatorS802S0100000_19(Function2 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public static final int compare$8(AComparatorS802S0100000_19 aComparatorS802S0100000_19, Object obj, Object obj2) {
        int iCompare = ((Comparator) aComparatorS802S0100000_19.l0).compare(obj, obj2);
        if (iCompare == 0) {
            return ComparisonsKt__ComparisonsKt.compareValues((String) obj, (String) obj2);
        }
        return iCompare;
    }

    public static final int compare$3(AComparatorS802S0100000_19 aComparatorS802S0100000_19, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues((Comparable) ((LinkedHashMap) ((C19TC) aComparatorS802S0100000_19.l0).LJII).get(obj2), (Comparable) ((LinkedHashMap) ((C19TC) aComparatorS802S0100000_19.l0).LJII).get(obj));
    }

    public static final int compare$5(AComparatorS802S0100000_19 aComparatorS802S0100000_19, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(ArraysKt___ArraysKt.indexOf((Integer[]) aComparatorS802S0100000_19.l0, ((C790700UtF) obj).LIZIZ())), Integer.valueOf(ArraysKt___ArraysKt.indexOf((Integer[]) aComparatorS802S0100000_19.l0, ((C790700UtF) obj2).LIZIZ())));
    }

    public static final int compare$6(AComparatorS802S0100000_19 aComparatorS802S0100000_19, Object obj, Object obj2) {
        int iCompare = ((Comparator) aComparatorS802S0100000_19.l0).compare(obj, obj2);
        if (iCompare == 0) {
            return ComparisonsKt__ComparisonsKt.compareValues(Boolean.valueOf(!((C1797010wkq) obj).LJFF), Boolean.valueOf(!((C1797010wkq) obj2).LJFF));
        }
        return iCompare;
    }

    public static final int compare$7(AComparatorS802S0100000_19 aComparatorS802S0100000_19, Object obj, Object obj2) {
        Integer num;
        FluxComponentWrapper fluxComponentWrapper = ((C789000UqV) aComparatorS802S0100000_19.l0).LIZIZ.LIZ.get(obj2);
        Integer num2 = null;
        if (fluxComponentWrapper != null) {
            num = fluxComponentWrapper.LIZLLL;
        } else {
            num = null;
        }
        FluxComponentWrapper fluxComponentWrapper2 = ((C789000UqV) aComparatorS802S0100000_19.l0).LIZIZ.LIZ.get(obj);
        if (fluxComponentWrapper2 != null) {
            num2 = fluxComponentWrapper2.LIZLLL;
        }
        return ComparisonsKt__ComparisonsKt.compareValues(num, num2);
    }

    public static final int compare$0(AComparatorS802S0100000_19 aComparatorS802S0100000_19, Object obj, Object obj2) {
        User user = (User) obj2;
        Set<UserStruct> selectedRoles = ((ProfileNaviMultipleRolesState) aComparatorS802S0100000_19.l0).getSelectedRoles();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(selectedRoles, 10));
        Iterator<T> it = selectedRoles.iterator();
        while (it.hasNext()) {
            arrayList.add(((UserStruct) it.next()).getUid());
        }
        Boolean boolValueOf = Boolean.valueOf(CollectionsKt___CollectionsKt.contains(arrayList, user.getUid()));
        User user2 = (User) obj;
        Set<UserStruct> selectedRoles2 = ((ProfileNaviMultipleRolesState) aComparatorS802S0100000_19.l0).getSelectedRoles();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(selectedRoles2, 10));
        Iterator<T> it2 = selectedRoles2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((UserStruct) it2.next()).getUid());
        }
        return ComparisonsKt__ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(CollectionsKt___CollectionsKt.contains(arrayList2, user2.getUid())));
    }

    public static final int compare$9(AComparatorS802S0100000_19 aComparatorS802S0100000_19, Object obj, Object obj2) {
        Long lValueOf;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        ((MixedLoader) aComparatorS802S0100000_19.l0).getClass();
        Conversation conversationLJII = c20433414qfLIZ.LJII(MixedLoader.LJIIIZ(obj));
        C20433414qf c20433414qfLIZ2 = C1723450uqC.LIZ();
        ((MixedLoader) aComparatorS802S0100000_19.l0).getClass();
        Conversation conversationLJII2 = c20433414qfLIZ2.LJII(MixedLoader.LJIIIZ(obj2));
        Long lValueOf2 = null;
        if (conversationLJII != null) {
            lValueOf = Long.valueOf(conversationLJII.getSortOrder());
        } else {
            lValueOf = null;
        }
        if (conversationLJII2 != null) {
            lValueOf2 = Long.valueOf(conversationLJII2.getSortOrder());
        }
        int i = -ComparisonsKt__ComparisonsKt.compareValues(lValueOf, lValueOf2);
        if (i == 0) {
            return -ComparisonsKt__ComparisonsKt.compareValues(conversationLJII, conversationLJII2);
        }
        return i;
    }
}
